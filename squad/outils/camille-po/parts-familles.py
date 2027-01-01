"""Part de chaque famille de jeux (DEC-0002) par niveau, au catalogue, et plafond de DEC-0003.

Le CM2 n'a pas de plafond tant que ses lignes atteignables ne sont pas toutes couvertes, puis 40 % (DEC-0006).

Usage : python squad/outils/camille-po/parts-familles.py [plafond en %, 70 par defaut] [dossier des ressources] [matrice]
Sort en erreur si une famille depasse le plafond. Il faut PyYAML.
"""
import re
import sys
from collections import Counter
from pathlib import Path

import yaml

# Table de DEC-0002 ; denombrer : ADR-0014.
FAMILLES = {"choix": "choisir", "texte-a-trou": "choisir", "quiz": "choisir", "denombrer": "choisir",
            "associer": "classer", "puzzle": "composer", "glisser-deposer": "ordonner", "memory": "mémoriser",
            "droite-graduee": "situer", "saisie": "écrire", "designation": "désigner"}


def lire(fichier):
    return yaml.safe_load(fichier.read_text(encoding="utf-8"))


def mesurer(ressources):
    """Par niveau, le nombre de jeux de chaque famille ; un paquet compte une fois par famille."""
    jeux = set()
    for jeu in lire(ressources / "catalogue.yaml")["jeux"]:
        paquet = jeu["paquet"]
        niveau = lire(ressources / "contenu" / f"{paquet}.yaml")["descripteur"]["niveau"]
        jeux.add((niveau, FAMILLES[jeu["mecanique"]], paquet))
    mesure = {}
    for niveau, famille, _ in jeux:
        mesure.setdefault(niveau, Counter())[famille] += 1
    return mesure


def cm2_couvert(matrice):
    lignes = [[c.strip() for c in re.split(r"(?<!\\)\|", ligne)[1:-1]]
              for ligne in matrice.read_text(encoding="utf-8").splitlines()
              if re.match(r"\| [A-Z]+-CM2-\d+ \|", ligne)]
    atteignables = [c for c in lignes if c[2] != "non couvrable"]
    return bool(atteignables) and all(c[4] == "couverte" for c in atteignables)


def principal(ressources, plafond, matrice):
    depassement = False
    mesure = mesurer(ressources)
    for niveau, familles in sorted(mesure.items()):
        total = sum(familles.values())
        parts = ", ".join(f"{f} {n} ({100 * n / total:.1f} %)" for f, n in familles.most_common())
        print(f"{niveau} : {total} jeux ; {parts}")
        limite = plafond
        if niveau == "CM2":
            if not cm2_couvert(matrice):
                print("CM2 : pas de plafond (DEC-0006)")
                continue
            limite = 40
        for famille, nombre in familles.items():
            if 100 * nombre > limite * total:
                print(f"ERREUR : {niveau} : « {famille} » au-dessus de {limite:g} %")
                depassement = True
    return 1 if depassement or not mesure else 0


if __name__ == "__main__":
    sys.stdout.reconfigure(encoding="utf-8")
    plafond = float(sys.argv[1]) if len(sys.argv) > 1 else 70
    defaut = Path(__file__).resolve().parents[3] / "adapters/adapter-content/src/main/resources"
    matrice = Path(__file__).resolve().parents[2] / "programme/matrice.md"
    sys.exit(principal(Path(sys.argv[2]) if len(sys.argv) > 2 else defaut, plafond,
                       Path(sys.argv[3]) if len(sys.argv) > 3 else matrice))
