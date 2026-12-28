"""R11 et R12 : les couples mecanique et type d'item des jeux servis, avec l'item le plus long de chacun.

Usage : python squad/outils/marc-dev/couples-r11.py
L'item est nomme comme dans le controle d'ecran. Sa longueur compte tous les caracteres qu'il peut afficher.
Il faut PyYAML.
"""
import sys
from pathlib import Path

import yaml

RESSOURCES = "adapters/adapter-content/src/main/resources/"
# M1a : au-dela, une proposition n'est plus un element court.
ELEMENT_COURT_AU_PLUS = 12
TEXTES = ("enonce", "bonneReponse", "indice", "explication", "texteSupport", "texteAVoixHaute")


def items(paquet):
    """(nom, item). Les additions sont ecrites par leurs parametres : la plus longue suffit a les decrire."""
    if paquet["type"] != "additions-bornees":
        return [(f"item-{rang}", item) for rang, item in enumerate(paquet["items"])]
    somme = paquet["parametres"]["sommeMaximale"]
    toutes = [(a, b) for a in range(somme + 1) for b in range(somme + 1 - a) if a + b]
    return [(f"addition-{a}-{b}", {"enonce": f"{a} + {b}", "bonneReponse": str(a + b),
                                   "indice": paquet["parametres"]["indice"]}) for a, b in toutes]


def propositions(item):
    return [item["bonneReponse"], *item["distracteurs"]] if "distracteurs" in item else []


def type_d_item(item, adulte):
    """Les types de R11 que l'item combine."""
    offertes = propositions(item)
    oeuvres = bool(offertes) and all(p.startswith("oeuvre-") for p in offertes)
    types = []
    if offertes and not oeuvres:
        types.append("phrase" if max(map(len, offertes)) > ELEMENT_COURT_AU_PLUS else "element court")
    for present, nom in ((oeuvres, "oeuvres au choix"), ("illustration" in item, "image"),
                         ("texteSupport" in item, "texte support"), ("tableauSupport" in item, "tableau"),
                         (adulte or "texteAVoixHaute" in item, "lecture par l'adulte")):
        if present:
            types.append(nom)
    return " + ".join(types) or "element court"


def longueur(item):
    textes = [str(item[cle]) for cle in TEXTES if cle in item and cle != "bonneReponse"]
    textes += propositions(item) or [str(item.get("bonneReponse", ""))]
    tableau = item.get("tableauSupport", {})
    textes += [cellule for ligne in [tableau.get("enTete", []), *tableau.get("lignes", [])] for cellule in ligne]
    return sum(map(len, textes))


def couples(jeux, paquets):
    """(mecanique, type) -> (nombre d'items, longueur, paquet, item le plus long)."""
    trouves = {}
    for jeu in jeux:
        for nom, item in items(paquets[jeu["paquet"]]):
            cle = (jeu["mecanique"], type_d_item(item, "consigneAdulte" in jeu))
            nombre, plus_long, paquet, lequel = trouves.get(cle, (0, -1, None, None))
            if longueur(item) > plus_long:
                plus_long, paquet, lequel = longueur(item), jeu["paquet"], nom
            trouves[cle] = (nombre + 1, plus_long, paquet, lequel)
    return trouves


def principal():
    def lire(chemin):
        return yaml.safe_load(Path(RESSOURCES, chemin).read_bytes())

    jeux = lire("catalogue.yaml")["jeux"]
    paquets = {jeu["paquet"]: lire(f"contenu/{jeu['paquet']}.yaml") for jeu in jeux}
    print("| Mecanique | Type d'item | Items | Item le plus long | Caracteres |")
    print("|---|---|---|---|---|")
    for (mecanique, type_), (nombre, taille, paquet, item) in sorted(couples(jeux, paquets).items()):
        print(f"| {mecanique} | {type_} | {nombre} | {paquet} {item} | {taille} |")
    return 0


if __name__ == "__main__":
    sys.exit(principal())
