"""Totaux de la couverture CP, CM1 et CM2, et coherence matrice / referentiels / paquets.

Usage : python squad/outils/camille-po/totaux-couverture.py [dossier squad/programme]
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


def lignes_de_table(fichier, motif):
    for ligne in fichier.read_text(encoding="utf-8").splitlines():
        cellules = [c.strip() for c in re.split(r"(?<!\\)\|", ligne)[1:-1]]
        if cellules and re.fullmatch(motif, cellules[0]):
            yield cellules


def niveau(code):
    return code.split("-")[1]


def analyser(dossier):
    referentiel = []
    for fichier in sorted(dossier.glob("*/competences-c[pm]*.md")):
        referentiel += re.findall(rf"(?m)^- \[({CODE})\]", fichier.read_text(encoding="utf-8"))
    matrice, restantes, erreurs = {}, set(), []
    for cellules in lignes_de_table(dossier / "matrice.md", CODE):
        if len(cellules) == 5:
            if cellules[0] in matrice:
                erreurs.append(f"{cellules[0]} : deux lignes dans la matrice")
            matrice[cellules[0]] = cellules
        elif len(cellules) == 2:
            restantes.add(cellules[0])
    paquets = {c[0]: c for c in lignes_de_table(dossier / "paquets.md", r"c(?:p|m1|m2)-[a-z0-9-]+")}

    if not referentiel or not paquets:
        erreurs.append("referentiel ou liste des paquets vide")
    for code, nombre in Counter(referentiel).items():
        if nombre > 1:
            erreurs.append(f"{code} : deux fois dans les referentiels")
    for code in sorted(set(referentiel) ^ set(matrice)):
        erreurs.append(f"{code} : absent de la matrice ou des referentiels")
    for code, (_, _, deux, sources, trois) in matrice.items():
        if deux not in ROUND_TWO or trois not in ROUND_THREE:
            erreurs.append(f"{code} : statut inconnu")
        attendus = {nom for nom, p in paquets.items() if code in p[1].split(", ")}
        if attendus != (set() if sources == "-" else set(sources.split(", "))):
            erreurs.append(f"{code} : paquets sources differents de paquets.md")
    for nom, (_, codes, verdict, _, catalogue) in paquets.items():
        if verdict not in VERDICTS or catalogue not in ("oui", "non"):
            erreurs.append(f"{nom} : verdict ou catalogue inconnu")
        for code in codes.split(", "):
            if code not in matrice:
                erreurs.append(f"{nom} : ligne inconnue {code}")
    a_couvrir = {code for code, c in matrice.items() if niveau(code) != "CM2" and c[2] in ("en cours", "non couvert")}
    for code in sorted(a_couvrir ^ restantes):
        erreurs.append(f"{code} : la table des lignes restantes ne suit pas la matrice")
    return matrice, paquets, erreurs


def rapport(matrice, paquets):
    for nom_niveau in ("CP", "CM1"):
        lignes = {code: c for code, c in matrice.items() if niveau(code) == nom_niveau}
        deux = Counter(c[2] for c in lignes.values())
        trois = Counter(c[4] for c in lignes.values())
        atteignables = len(lignes) - deux["non couvrable"]
        valides = deux["validé"] + deux["validé sous réserve"]
        yield f"{nom_niveau} : {len(lignes)} lignes, {atteignables} atteignables"
        yield "  round-two : " + ", ".join(f"{s} {deux[s]}" for s in ROUND_TWO)
        yield f"  round-two, validées / atteignables : {valides}/{atteignables}"
        yield "  round-three : " + ", ".join(f"{s} {trois[s]}" for s in ROUND_THREE)
        restantes = [code for code, c in lignes.items() if c[2] in ("en cours", "non couvert")]
        yield f"  restantes ({len(restantes)}) : " + ", ".join(sorted(restantes))
    lignes = [c for code, c in matrice.items() if niveau(code) == "CM2"]
    initial = Counter(c[2] for c in lignes)
    trois = Counter(c[4] for c in lignes)
    yield f"CM2 : {len(lignes)} lignes, {len(lignes) - initial['non couvrable']} atteignables"
    yield "  round-three : " + ", ".join(f"{s} {trois[s]}" for s in ROUND_THREE)
    for nom_niveau, prefixe in (("CP", "cp-"), ("CM1", "cm1-"), ("CP+CM1", ("cp-", "cm1-")), ("CM2", "cm2-")):
        lot = [p for nom, p in paquets.items() if nom.startswith(prefixe)]
        compte = Counter(p[2] for p in lot)
        absents = sum(p[4] == "non" for p in lot)
        yield (f"paquets {nom_niveau} : {len(lot)} ; " + ", ".join(f"{v} {compte[v]}" for v in VERDICTS)
               + f" ; absents du catalogue {absents}")


def principal(dossier):
    matrice, paquets, erreurs = analyser(dossier)
    for ligne in rapport(matrice, paquets):
        print(ligne)
    for erreur in erreurs:
        print(f"ERREUR : {erreur}")
    return 1 if erreurs else 0


if __name__ == "__main__":
    sys.stdout.reconfigure(encoding="utf-8")
    defaut = Path(__file__).resolve().parents[2] / "programme"
    sys.exit(principal(Path(sys.argv[1]) if len(sys.argv) > 1 else defaut))
