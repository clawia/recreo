"""Totaux de la couverture CP, CM1 et CM2, et coherence matrice / referentiels / paquets.

Usage : python squad/outils/camille-po/totaux-couverture.py [dossier squad/programme]
Lit aussi la table sous « ## Codes retirés » de matrice.md et celle sous « ## À revoir » de jeux-a-revoir.md.
Sort en erreur si les trois sources se contredisent.
"""
import re
import sys
from collections import Counter
from pathlib import Path

ROUND_TWO = ["validé", "validé sous réserve", "en cours", "non couvert", "non couvrable"]
ROUND_THREE = ["non couverte", "en cours", "couverte"]
VERDICTS = ["validé", "validé sous réserve", "non validé"]
CODE = r"[A-Z]+-(?:CP|CM1|CM2)-\d+"
PAQUET = r"c(?:p|m1|m2)-[a-z0-9-]+"


def lignes_de_table(fichier, motif):
    """(titre de la section de niveau 2, cellules) des rangs dont la premiere cellule suit le motif."""
    if not fichier.is_file():
        return
    section = ""
    for ligne in fichier.read_text(encoding="utf-8").splitlines():
        if ligne.startswith("## "):
            section = ligne[3:].strip()
        cellules = [c.strip() for c in re.split(r"(?<!\\)\|", ligne)[1:-1]]
        if cellules and re.fullmatch(motif, cellules[0]):
            yield section, cellules


def niveau(code):
    return code.split("-")[1]


def normaliser(texte):
    return " ".join(texte.replace("\\|", "|").split())


def lire_referentiel(dossier):
    """(code, intitule, a une source, rubrique d'atteinte ou None) de chaque ligne de referentiel."""
    for fichier in sorted(dossier.glob("*/competences-c[pm]*.md")):
        texte = fichier.read_text(encoding="utf-8")
        for code, bloc in re.findall(rf"(?ms)^- \[({CODE})\](.*?)(?=^- |^#|\Z)", texte):
            intitule = re.split(r"(?m)^\s*$|^\s*- ", bloc)[0]
            rubrique = re.search(r"(?m)^\s+- (Atteignable|Non couvrable)\b", bloc)
            yield (code, normaliser(intitule), bool(re.search(r"(?m)^\s+- Source :", bloc)),
                   rubrique and rubrique[1])


def codes_manquants(codes):
    series = {}
    for code in codes:
        serie, numero = code.rsplit("-", 1)
        series.setdefault(serie, set()).add(int(numero))
    for serie, numeros in sorted(series.items()):
        for numero in sorted(set(range(1, max(numeros) + 1)) - numeros):
            yield f"{serie}-{numero:02d}"


def analyser(dossier):
    referentiel = list(lire_referentiel(dossier))
    lignes = {code: (intitule, rubrique) for code, intitule, _, rubrique in referentiel}
    matrice, retires, erreurs = {}, [], []
    for section, cellules in lignes_de_table(dossier / "matrice.md", CODE):
        if section.startswith("Codes retirés"):
            retires.append(cellules[0])
        elif len(cellules) == 5:
            if cellules[0] in matrice:
                erreurs.append(f"{cellules[0]} : deux lignes dans la matrice")
            matrice[cellules[0]] = cellules
    paquets = {c[0]: c for _, c in lignes_de_table(dossier / "paquets.md", PAQUET)}
    a_revoir = {c[0] for section, c in lignes_de_table(dossier / "jeux-a-revoir.md", PAQUET)
                if section.startswith("À revoir")}

    if not lignes or not paquets:
        erreurs.append("referentiel ou liste des paquets vide")
    if re.search(r"(?m)^## Lignes restantes", (dossier / "matrice.md").read_text(encoding="utf-8")):
        erreurs.append("matrice.md : les lignes restantes sont calculees, leur table se supprime")
    for code, nombre in Counter(code for code, *_ in referentiel).items():
        if nombre > 1:
            erreurs.append(f"{code} : deux fois dans les referentiels")
    for code, _, source, rubrique in referentiel:
        if not source:
            erreurs.append(f"{code} : ligne de referentiel sans source")
        if not rubrique:
            erreurs.append(f"{code} : ni atteignable ni non couvrable au referentiel")
    for code, nombre in Counter(retires).items():
        if nombre > 1:
            erreurs.append(f"{code} : deux fois dans les codes retires")
        if code in lignes:
            erreurs.append(f"{code} : code retire encore au referentiel")
        if code in matrice:
            erreurs.append(f"{code} : code retire dans la matrice")
    for code in codes_manquants(set(lignes) | set(retires)):
        erreurs.append(f"{code} : trou de numerotation, ni au referentiel ni dans les codes retires")
    for code in sorted((set(lignes) ^ set(matrice)) - set(retires)):
        erreurs.append(f"{code} : absent de la matrice ou des referentiels")
    for code, (_, intitule, deux, sources, trois) in matrice.items():
        if deux not in ROUND_TWO or trois not in ROUND_THREE:
            erreurs.append(f"{code} : statut inconnu")
        attendus = {nom for nom, p in paquets.items() if code in p[1].split(", ")}
        if attendus != (set() if sources == "-" else set(sources.split(", "))):
            erreurs.append(f"{code} : paquets sources differents de paquets.md")
        if code not in lignes:
            continue
        reference, rubrique = lignes[code]
        if normaliser(intitule) != reference:
            erreurs.append(f"{code} : intitule different du referentiel")
        bloquee = rubrique == "Non couvrable"
        # En CP et CM1, la troisieme colonne garde le statut de round-two, que le referentiel neuf peut dementir.
        if (bloquee and trois != "non couverte") or (
                niveau(code) == "CM2" and rubrique and bloquee != (deux == "non couvrable")):
            erreurs.append(f"{code} : statut contraire au referentiel")
    for nom, (_, codes, verdict, _, catalogue) in paquets.items():
        if verdict not in VERDICTS or catalogue not in ("oui", "non"):
            erreurs.append(f"{nom} : verdict ou catalogue inconnu")
        for code in codes.split(", "):
            if code not in matrice and code not in retires:
                erreurs.append(f"{nom} : ligne inconnue {code}")
                continue
            if niveau(code) != nom.split("-")[0].upper():
                erreurs.append(f"{nom} : niveau different de celui de {code}")
            if code in retires and catalogue == "oui" and nom not in a_revoir:
                erreurs.append(f"{nom} : servi sur le code retire {code}, absent de jeux-a-revoir.md")
    for nom in sorted(a_revoir - set(paquets)):
        erreurs.append(f"jeux-a-revoir.md : paquet inconnu {nom}")
    atteignables = {code for code in matrice if code in lignes and lignes[code][1] != "Non couvrable"}
    return matrice, paquets, atteignables, erreurs


def rapport(matrice, paquets, atteignables):
    for nom_niveau in ("CP", "CM1"):
        lignes = {code: c for code, c in matrice.items() if niveau(code) == nom_niveau}
        ouvertes = atteignables & set(lignes)
        deux = Counter(c[2] for c in lignes.values())
        trois = Counter(c[4] for c in lignes.values())
        valides = sum(lignes[code][2] in ("validé", "validé sous réserve") for code in ouvertes)
        yield f"{nom_niveau} : {len(lignes)} lignes, {len(ouvertes)} atteignables"
        yield "  round-two : " + ", ".join(f"{s} {deux[s]}" for s in ROUND_TWO)
        yield f"  round-two, validées / atteignables : {valides}/{len(ouvertes)}"
        yield "  round-three : " + ", ".join(f"{s} {trois[s]}" for s in ROUND_THREE)
        restantes = sorted(code for code in ouvertes if lignes[code][4] != "couverte")
        yield f"  restantes ({len(restantes)}) : " + ", ".join(restantes)
    lignes = {code: c for code, c in matrice.items() if niveau(code) == "CM2"}
    trois = Counter(c[4] for c in lignes.values())
    yield f"CM2 : {len(lignes)} lignes, {len(atteignables & set(lignes))} atteignables"
    yield "  round-three : " + ", ".join(f"{s} {trois[s]}" for s in ROUND_THREE)
    for nom_niveau, prefixe in (("CP", "cp-"), ("CM1", "cm1-"), ("CP+CM1", ("cp-", "cm1-")), ("CM2", "cm2-")):
        lot = [p for nom, p in paquets.items() if nom.startswith(prefixe)]
        compte = Counter(p[2] for p in lot)
        absents = sum(p[4] == "non" for p in lot)
        yield (f"paquets {nom_niveau} : {len(lot)} ; " + ", ".join(f"{v} {compte[v]}" for v in VERDICTS)
               + f" ; absents du catalogue {absents}")


def principal(dossier):
    matrice, paquets, atteignables, erreurs = analyser(dossier)
    for ligne in rapport(matrice, paquets, atteignables):
        print(ligne)
    for erreur in erreurs:
        print(f"ERREUR : {erreur}")
    return 1 if erreurs else 0


if __name__ == "__main__":
    sys.stdout.reconfigure(encoding="utf-8")
    defaut = Path(__file__).resolve().parents[2] / "programme"
    sys.exit(principal(Path(sys.argv[1]) if len(sys.argv) > 1 else defaut))
