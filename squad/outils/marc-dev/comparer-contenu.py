"""Comparaison R1 : le contenu servi contre round-two a 69d13a14.

Usage : python squad/outils/marc-dev/comparer-contenu.py
Les seuls ecarts admis sont les tableaux "Textes corriges avant de servir (R6)" de la section 6 de
squad/conformite/criteres-prealables.md, les "Textes acceptes d'avance" de sa section 14 (P1220) puis ceux de S7-8 en
section 15, qui l'emportent, la competence de COMPETENCES_ADMISES, le retrait d'indicesNommentLaReponse (P0003), la valeur
"choix" de la mecanique au catalogue ("texte-a-trou" pour A_TROU) et, pour la designation (P0201), le tableau "Textes de la
designation" de la section 5 et les cadres des zones, sur lesquels R1 ne porte pas (M10c). S'y ajoutent les consignes de P0411 et les titres de P1163.
Un paquet neuf, absent de round-two, est admis avec ses jeux et les images qu'il nomme quand paquets.md le dit valide
(ligne a 5 colonnes comme les autres). Il n'est compare a rien. Un paquet sans verdict est refuse.
Une image neuve de oeuvres/ inscrite au registre des droits est admise avant le paquet qui la nommera.
S4-6 admet en plus les dessins de DESSINS_CORRIGES (FRI-R3) et les textes de TEXTES_CORRIGES (PCL-R1).
Les reproductions de RENOMMEES sont comparees, contenu et fichier, sous leur ancien nom.
Il faut PyYAML et un clone qui porte le commit de reference.
"""
import copy
import re
import subprocess
import sys
from pathlib import Path

import yaml

REFERENCE = "69d13a14"
RESSOURCES = "adapters/adapter-content/src/main/resources/"
STATIQUE = "adapters/adapter-web/src/main/resources/static/"
DOSSIERS_D_IMAGES = ("illustrations", "oeuvres")
CRITERES = "squad/conformite/criteres-prealables.md"
PAQUETS = "squad/programme/paquets.md"
REGISTRE = "squad/corpus/oeuvres-domaine-public.yaml"
CONJUGAISON = "cm1-conjugaison-present"
TABLEAU_DE_R6 = "**Textes corrigés avant de servir (R6)**"
TABLEAU_DE_S7_1 = "**Textes acceptés d'avance.**"
TABLEAU_DE_S7_8 = "**Textes acceptés d'avance, S7-8**"
# S7-8 : le million sort du CM1. Les deux autres paquets du million, neufs, ne sont pas compares.
COMPETENCES_ADMISES = {
    "cm1-grands-nombres": "Lire, écrire, décomposer et comparer les nombres entiers jusqu'à 999\u00a0999"}
CLE_RETIREE = "indicesNommentLaReponse"
# P0750 : reproductions de round-two servies sous un nom neutre (H5), ancien identifiant -> nouveau.
RENOMMEES = {
    "oeuvre-hippopotame": "oeuvre-07",
    "oeuvre-grande-vague": "oeuvre-08",
    "oeuvre-autoportrait-leyster": "oeuvre-09",
    "oeuvre-averse-sur-le-pont": "oeuvre-10",
    "oeuvre-jeune-femme-aiguiere": "oeuvre-11",
    "oeuvre-rue-sous-la-pluie": "oeuvre-12",
}
TYPES_A_CHOIX = {"question", "additions-bornees"}
# S3-3 : ces paquets, et eux seuls, passent du choix au texte a trou sans changer un mot (R4, ADR-0011).
A_TROU = frozenset({"cp-mot-manquant", "cp-pluriel", "cm1-accord-sujet-verbe", "cm1-accords-groupe-nominal",
                    CONJUGAISON, "cm1-homophones", "cm1-mots-de-liaison"})
PAQUETS_DE_DESIGNATION = {"plan": "cp-plan-de-la-classe", "frise": "cp-frise-de-la-journee"}
# "texte alternatif du ..." : le dessin dont les items changent.
DESSINS = {"soir": "frise-soir-routine", "plan": "plan-classe"}
# S4-6, PCL-R1 : indices du plan, par rang d'item. Ils remplacent ceux de la section 5.
INDICES_DU_PLAN = [("cp-plan-de-la-classe", rang, "indice", texte) for rang, texte in enumerate((
    "Cherche contre un mur, à un endroit que toute la classe peut lire.",
    "Cherche près du tableau la table du maître ou de la maîtresse, avec sa chaise.",
    "Cherche dans un mur, en face de l'armoire, une ouverture pour voir dehors.",
    "Cherche contre un mur, en face de la fenêtre, un meuble à deux portes.",
    "Cherche loin du tableau un tapis avec des livres.",
    "Cherche dans le mur en face du tableau, là où un trait fait une courbe."), 1)]
# S4-6, FRI-R3 (P1010) : les seuls dessins de round-two qui peuvent differer.
DESSINS_CORRIGES = frozenset({f"{STATIQUE}illustrations/frise-soir-routine.svg"})
# P0411 : consignes du catalogue remplacees, par id de jeu.
CONSIGNES_ADMISES = dict.fromkeys(
    ("bandit-manchot-nombres-jusqu-a-100-cp", "bandit-manchot-grands-nombres-cm1"),
    "Lis bien, puis choisis la bonne réponse.")
# P1163 (AC9) et P1170 : titres changes pour distinguer deux cartes d'une meme classe, par id de jeu.
TITRES_ADMIS = {
    "associer-qlm-vivant-cp": "Range\u00a0: vivant, objet ou matière",
    "associer-syllabes-cp": "Range les mots par syllabes",
    "glisser-ranger-nombres-cp": "Range les nombres",
    "bandit-manchot-ranger-nombres-cp": "Trouve la bonne liste",
    "memory-pluriel-cp": "Le memory du pluriel",
    "glisser-qlm-saisons-cp": "Range les mois et les saisons",
    "associer-nature-mot-cp": "Range les noms et les verbes",
    "associer-pluriel-cp": "Range\u00a0: un ou plusieurs",
    "associer-synonymes-cm1": "Relie les synonymes",
    "associer-mesures-cm1": "Relie les mesures",
    "associer-emc-fait-opinion-cm1": "Range les faits et les opinions",
}


def paquets_valides(texte):
    """paquets.md : nom du paquet -> vrai s'il est valide, avec ou sans reserve."""
    verdicts = {}
    for ligne in texte.splitlines():
        cellules = [c.strip() for c in ligne.split("|")[1:-1]]
        if len(cellules) == 5 and re.fullmatch(r"c(?:p|m1|m2)-[a-z0-9-]+", cellules[0]):
            verdicts[cellules[0]] = cellules[2] in ("validé", "validé sous réserve")
    return verdicts


def corrections(texte, tableau=TABLEAU_DE_R6):
    """Section 6, 14 ou 15 : liste de (paquet, rang de l'item a partir de 1, champ, valeur)."""
    debut = texte.index(tableau)
    fin = texte.find("\n## ", debut)
    section = texte[debut:] if fin < 0 else texte[debut:fin]
    lues = []
    for ligne in section.splitlines():
        cellules = [c.strip() for c in ligne.split("|")[1:-1]]
        if len(cellules) == 5 and re.fullmatch(r"`c(?:p|m1)-[a-z0-9-]+`", cellules[0]):
            paquet, _, rangs, champ, valeur = cellules
        elif len(cellules) == 3 and re.fullmatch(r"\d+(, \d+)*", cellules[0]):
            paquet, (rangs, champ, valeur) = CONJUGAISON, cellules
        else:
            continue
        champ = champ.strip("`")
        textes = re.findall(r'"([^"]*)"', valeur)
        if not textes or (champ != "distracteurs" and len(textes) != 1):
            raise ValueError(f"correction illisible : {ligne}")
        for rang in rangs.split(","):
            lues.append((paquet.strip("`"), int(rang), champ, textes if champ == "distracteurs" else textes[0]))
    if not lues:
        raise ValueError(f"aucune correction lue sous {tableau}")
    return lues


def corrections_de_designation(texte, references):
    """Section 5 : memes quadruplets que la section 6, le rang trouve dans la reference."""
    debut = texte.index("**Textes de la désignation.**")
    section = texte[debut:texte.index("\n## ", debut)]
    lues = []
    for ligne in section.splitlines():
        cellules = [c.strip() for c in ligne.split("|")[1:-1]]
        if len(cellules) != 4 or not cellules[0].startswith(("plan, ", "frise, ")):
            continue
        ou, quoi = cellules[0].split(", ", 1)
        nom, valeur = PAQUETS_DE_DESIGNATION[ou], cellules[1].strip('"')
        items = list(enumerate(references[nom]["items"], 1))
        if indice := re.fullmatch(r"indice (?:du |de la |de l')(.+)", quoi):
            zone = indice[1].replace(" ", "-")
            champ, rangs = "indice", [rang for rang, item in items if item["bonneZone"] == zone]
            annonces = 1
        elif alt := re.fullmatch(r"texte alternatif du (soir|plan) \((\d+) items\)", quoi):
            champ = "illustrationTexteAlternatif"
            rangs = [rang for rang, item in items if item["illustration"] == DESSINS[alt[1]]]
            annonces = int(alt[2])
        else:
            raise ValueError(f"correction illisible : {ligne}")
        if len(rangs) != annonces:
            raise ValueError(f"{len(rangs)} items au lieu de {annonces} : {ligne}")
        lues += [(nom, rang, champ, valeur) for rang in rangs]
    if not lues:
        raise ValueError("aucune correction lue dans la section 5")
    return lues


def sans_cadres(paquet):
    """R1 ne porte pas sur les cadres des zones (M10c)."""
    paquet = copy.deepcopy(paquet)
    for item in paquet.get("items", []):
        for zone in item.get("zones", []):
            zone.pop("cadre", None)
    return paquet


def classer(references):
    """Les paquets a choix, puis tous les autres, servis avec la mecanique de la reference."""
    a_choix = {nom for nom, paquet in references.items() if paquet["type"] in TYPES_A_CHOIX}
    return a_choix, references.keys() - a_choix


def renommer(contenu):
    """Le contenu de reference avec les identifiants de P0750."""
    if isinstance(contenu, dict):
        return {cle: renommer(valeur) for cle, valeur in contenu.items()}
    if isinstance(contenu, list):
        return [renommer(valeur) for valeur in contenu]
    return RENOMMEES.get(contenu, contenu) if isinstance(contenu, str) else contenu


def chemin_de_reference(chemin):
    """Le chemin de l'image dans round-two : une image renommee y porte son ancien nom."""
    fichier = Path(chemin)
    anciens = {neuf: ancien for ancien, neuf in RENOMMEES.items()}
    return fichier.with_stem(anciens.get(fichier.stem, fichier.stem)).as_posix()


def attendu(nom, reference, admises):
    """Le paquet de reference avec les seuls ecarts admis."""
    paquet = renommer(reference)
    for cible, rang, champ, valeur in admises:
        if cible == nom:
            paquet["items"][rang - 1][champ] = valeur
    if nom in COMPETENCES_ADMISES:
        paquet["descripteur"]["competence"] = COMPETENCES_ADMISES[nom]
    if nom == CONJUGAISON:
        paquet.pop(CLE_RETIREE, None)
    return paquet


def differences(chemin, voulu, lu):
    if type(voulu) is not type(lu):
        yield f"{chemin} : {lu!r} au lieu de {voulu!r}"
    elif isinstance(voulu, dict):
        for cle in sorted(voulu.keys() | lu.keys(), key=str):
            if cle not in lu:
                yield f"{chemin}.{cle} : absent"
            elif cle not in voulu:
                yield f"{chemin}.{cle} : en trop"
            else:
                yield from differences(f"{chemin}.{cle}", voulu[cle], lu[cle])
    elif isinstance(voulu, list):
        if len(voulu) != len(lu):
            yield f"{chemin} : {len(lu)} elements au lieu de {len(voulu)}"
        for rang, (a, b) in enumerate(zip(voulu, lu), 1):
            yield from differences(f"{chemin}[{rang}]", a, b)
    elif voulu != lu:
        yield f"{chemin} : {lu!r} au lieu de {voulu!r}"


def ecarts_paquets(valides, references, servis, admises):
    """servis : nom -> contenu lu. references : les paquets valides presents dans round-two. Les autres paquets
    valides sont neufs : admis sans comparaison."""
    erreurs = [f"{nom} : paquet valide absent"
               for nom in sorted({n for n, valide in valides.items() if valide} - servis.keys())]
    for nom, lu in sorted(servis.items()):
        if not valides.get(nom):
            erreurs.append(f"{nom} : paquet sans validation")
        elif nom in references:
            voulu = attendu(nom, references[nom], admises)
            if references[nom]["type"] == "designation":
                voulu, lu = sans_cadres(voulu), sans_cadres(lu)
            erreurs += differences(nom, voulu, lu)
    return erreurs


def images_nommees(contenu, cle=None):
    """Les images d'un paquet : cles illustration et image, et identifiants "oeuvre-" (propositions)."""
    if isinstance(contenu, dict):
        return {i for c, valeur in contenu.items() for i in images_nommees(valeur, c)}
    if isinstance(contenu, list):
        return {i for valeur in contenu for i in images_nommees(valeur, cle)}
    if isinstance(contenu, str) and (cle in ("illustration", "image") or contenu.startswith("oeuvre-")):
        return {contenu}
    return set()


def ecarts_images(images, lire_reference, neufs, au_registre=frozenset()):
    """images : chemin -> octets. lire_reference rend None pour une image absente de round-two.
    neufs : les contenus des paquets neufs valides. au_registre : les identifiants du registre des droits,
    qui ne valent que pour le dossier oeuvres."""
    admises = {i for contenu in neufs for i in images_nommees(contenu)}
    for chemin, octets in sorted(images.items()):
        reference = lire_reference(chemin_de_reference(chemin))
        if reference is None:
            inscrite = Path(chemin).parent.name == "oeuvres" and Path(chemin).stem in au_registre
            if Path(chemin).stem not in admises and not inscrite:
                yield f"{chemin} : image neuve qu'aucun paquet neuf valide ne nomme"
        elif octets != reference and chemin not in DESSINS_CORRIGES:
            yield f"{chemin} : differe de {REFERENCE}"


def ecarts_catalogue(reference, lu, a_choix, valides, autres=frozenset(), neufs=frozenset()):
    """reference et lu : listes d'entrees, appariees par id (R1 ne porte pas sur leur ordre).
    a_choix et autres : les paquets de round-two a servir. neufs : les paquets neufs, hors comparaison."""
    servables = a_choix | autres
    voulues = {jeu["id"]: {**jeu, "mecanique": "texte-a-trou" if jeu["paquet"] in A_TROU else "choix"}
               if jeu["paquet"] in a_choix else jeu
               for jeu in reference if jeu["paquet"] in servables}
    for jeu_id in voulues.keys() & CONSIGNES_ADMISES.keys():
        voulues[jeu_id]["consigne"] = CONSIGNES_ADMISES[jeu_id]
    for jeu_id in voulues.keys() & TITRES_ADMIS.keys():
        voulues[jeu_id]["titre"] = TITRES_ADMIS[jeu_id]
    lues = {jeu["id"]: jeu for jeu in lu if jeu["paquet"] in servables}
    yield from differences("catalogue.jeux", voulues, lues)
    ids = [jeu["id"] for jeu in lu]
    for double in sorted({i for i in ids if ids.count(i) > 1}):
        yield f"catalogue : id en double {double}"
    for nom in sorted((servables | neufs) - {jeu["paquet"] for jeu in lu}):
        yield f"catalogue : aucun jeu pour {nom}"
    for jeu in lu:
        if not valides.get(jeu["paquet"]):
            yield f"catalogue : {jeu['paquet']} n'est pas un paquet valide"


def git_show(chemin):
    resultat = subprocess.run(["git", "show", f"{REFERENCE}:{chemin}"], capture_output=True)
    return resultat.stdout if resultat.returncode == 0 else None


def principal():
    if subprocess.run(["git", "cat-file", "-e", f"{REFERENCE}^{{commit}}"], capture_output=True).returncode:
        print(f"::error::commit {REFERENCE} absent du clone (fetch-depth: 0 en CI)")
        return 1
    valides = paquets_valides(Path(PAQUETS).read_text(encoding="utf-8"))
    criteres = Path(CRITERES).read_text(encoding="utf-8")
    admises = [c for tableau in (TABLEAU_DE_R6, TABLEAU_DE_S7_1, TABLEAU_DE_S7_8)
               for c in corrections(criteres, tableau)]

    octets = {nom: git_show(f"{RESSOURCES}contenu/{nom}.yaml") for nom, valide in valides.items() if valide}
    references = {nom: yaml.safe_load(texte) for nom, texte in octets.items() if texte is not None}
    neufs = frozenset(octets.keys() - references.keys())
    a_choix, autres = classer(references)
    designation = corrections_de_designation(criteres, references)
    erreurs = [f"correction d'un paquet a choix inconnu : {nom}"
               for nom in sorted({c[0] for c in admises} - a_choix)]

    servis = {f.stem: yaml.safe_load(f.read_bytes()) for f in Path(RESSOURCES, "contenu").glob("*.yaml")}
    erreurs += ecarts_paquets(valides, references, servis, admises + designation + INDICES_DU_PLAN)

    catalogue = f"{RESSOURCES}catalogue.yaml"
    erreurs += ecarts_catalogue(yaml.safe_load(git_show(catalogue))["jeux"],
                                yaml.safe_load(Path(catalogue).read_bytes())["jeux"], a_choix, valides, autres, neufs)

    images = {f.as_posix(): f.read_bytes()
              for dossier in DOSSIERS_D_IMAGES for f in Path(STATIQUE, dossier).glob("*")}
    registre = yaml.safe_load(Path(REGISTRE).read_bytes())["oeuvres"]
    erreurs += ecarts_images(images, git_show, [servis[nom] for nom in neufs & servis.keys()],
                             {oeuvre["identifiant"] for oeuvre in registre})

    for erreur in erreurs:
        print(f"::error::{erreur}")
    print(f"{len(references)} paquets compares a {REFERENCE} avec "
          f"{len(admises) + len(designation) + len(INDICES_DU_PLAN)} corrections admises, "
          f"{len(neufs)} paquet(s) neuf(s), {len(images)} images, {len(erreurs)} ecart(s).")
    return 1 if erreurs else 0


if __name__ == "__main__":
    sys.exit(principal())
