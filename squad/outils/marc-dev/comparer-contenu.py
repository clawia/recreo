"""Comparaison R1 : le contenu servi contre round-two a 69d13a14.

Usage : python squad/outils/marc-dev/comparer-contenu.py
Les seuls ecarts admis sont les tableaux "Textes corriges avant de servir (R6)" de la section 6 de
squad/conformite/criteres-prealables.md, le retrait d'indicesNommentLaReponse (P0003) et la valeur
"choix" de la mecanique au catalogue. Il faut PyYAML et un clone qui porte le commit de reference.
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
CONJUGAISON = "cm1-conjugaison-present"
CLE_RETIREE = "indicesNommentLaReponse"
TYPES_A_CHOIX = {"question", "additions-bornees"}


def paquets_valides(texte):
    """paquets.md : nom du paquet -> vrai s'il est valide, avec ou sans reserve."""
    verdicts = {}
    for ligne in texte.splitlines():
        cellules = [c.strip() for c in ligne.split("|")[1:-1]]
        if len(cellules) == 5 and re.fullmatch(r"c(?:p|m1)-[a-z0-9-]+", cellules[0]):
            verdicts[cellules[0]] = cellules[2] in ("validé", "validé sous réserve")
    return verdicts


def corrections(texte):
    """Section 6 : liste de (paquet, rang de l'item a partir de 1, champ, valeur)."""
    debut = texte.index("**Textes corrigés avant de servir (R6)**")
    section = texte[debut:texte.index("\n## ", debut)]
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
        raise ValueError("aucune correction lue dans la section 6")
    return lues


def attendu(nom, reference, admises):
    """Le paquet de reference avec les seuls ecarts admis."""
    paquet = copy.deepcopy(reference)
    for cible, rang, champ, valeur in admises:
        if cible == nom:
            paquet["items"][rang - 1][champ] = valeur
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


def ecarts_catalogue(reference, lu, a_choix, valides):
    """reference et lu : listes d'entrees. a_choix : les paquets a choix a servir."""
    voulues = [{**jeu, "mecanique": "choix"} for jeu in reference if jeu["paquet"] in a_choix]
    lues = [jeu for jeu in lu if jeu["paquet"] in a_choix]
    yield from differences("catalogue.jeux", voulues, lues)
    for nom in sorted(a_choix - {jeu["paquet"] for jeu in lu}):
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
    admises = corrections(Path(CRITERES).read_text(encoding="utf-8"))

    a_choix, references = set(), {}
    for nom, valide in valides.items():
        if valide:
            references[nom] = yaml.safe_load(git_show(f"{RESSOURCES}contenu/{nom}.yaml"))
            if references[nom]["type"] in TYPES_A_CHOIX:
                a_choix.add(nom)
    erreurs = [f"correction d'un paquet a choix inconnu : {nom}"
               for nom in sorted({c[0] for c in admises} - a_choix)]

    servis = {f.stem: f for f in Path(RESSOURCES, "contenu").glob("*.yaml")}
    erreurs += [f"{nom} : paquet valide absent" for nom in sorted(a_choix - servis.keys())]
    for nom, fichier in sorted(servis.items()):
        if nom not in references:
            erreurs.append(f"{nom} : paquet sans validation")
            continue
        lu = yaml.safe_load(fichier.read_bytes())
        erreurs += differences(nom, attendu(nom, references[nom], admises), lu)

    catalogue = f"{RESSOURCES}catalogue.yaml"
    erreurs += ecarts_catalogue(yaml.safe_load(git_show(catalogue))["jeux"],
                                yaml.safe_load(Path(catalogue).read_bytes())["jeux"], a_choix, valides)

    images = [f for dossier in DOSSIERS_D_IMAGES for f in sorted(Path(STATIQUE, dossier).glob("*"))]
    erreurs += [f"{f.as_posix()} : differe de {REFERENCE}" for f in images
                if f.read_bytes() != git_show(f.as_posix())]

    for erreur in erreurs:
        print(f"::error::{erreur}")
    print(f"{len(servis)} paquets, {len(images)} images et {len(admises)} corrections admises compares "
          f"a {REFERENCE}, {len(erreurs)} ecart(s).")
    return 1 if erreurs else 0


if __name__ == "__main__":
    sys.exit(principal())
