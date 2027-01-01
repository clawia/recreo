"""Durees d'un sprint, lues dans les journaux locaux des sessions Claude Code et dans la liste des runs CI.

Usage : python squad/outils/sofia-sm/mesurer-temps.py <dossier des sessions> <debut ISO UTC> <fin ISO UTC> [runs.json]
La sortie ne contient que des durees et des compteurs.
"""
import json
import re
import statistics
import sys
from datetime import datetime
from pathlib import Path

# Une attente plus longue est un arret (veille, nuit), pas du travail.
ARRET = 3600
# Le fil principal attend un agent ou l'utilisatrice : ce temps n'est pas une activite de plus.
ATTENTES = ("Agent", "AskUserQuestion")
VERIFY = re.compile(r"(?<![\w-])mvnd?(?:\.cmd)?\s[^\n;&|]*?(?<![\w.-])verify(?![\w.-])[^\n;&|]*")


def instant(texte):
    return datetime.fromisoformat(texte[:19] + "+00:00").timestamp()


def lire(lignes, debut, fin):
    """Rend les intervalles d'activite d'un journal et ses commandes, entre debut et fin."""
    intervalles, commandes, outils, precedent = [], {}, {}, None
    for ligne in lignes:
        entree = json.loads(ligne)
        if entree.get("type") not in ("user", "assistant") or "timestamp" not in entree:
            continue
        t = instant(entree["timestamp"])
        contenu = entree.get("message", {}).get("content")
        dedans = debut <= t <= fin
        if entree["type"] == "assistant" and precedent is not None and dedans:
            intervalles.append((max(precedent, debut), t))
        for bloc in contenu if isinstance(contenu, list) else []:
            if bloc.get("type") == "tool_use":
                outils[bloc["id"]] = (bloc["name"], t)
                if dedans and bloc["name"] in ("Bash", "PowerShell"):
                    commandes[bloc["id"]] = bloc.get("input", {}).get("command", "")
            elif bloc.get("type") == "tool_result" and bloc.get("tool_use_id") in outils:
                nom, depart = outils.pop(bloc["tool_use_id"])
                if nom not in ATTENTES and dedans and depart >= debut:
                    intervalles.append((depart, t))
        precedent = t
    return [(a, b) for a, b in intervalles if 0 <= b - a < ARRET], commandes


def duree(intervalles):
    total, bout = 0, 0
    for a, b in sorted(intervalles):
        total += max(0, b - max(a, bout))
        bout = max(bout, b)
    return total


def verifies(commandes):
    """Rend les verify complets et cibles (-pl ou -Dtest)."""
    trouves = [m[0] for commande in commandes for m in VERIFY.finditer(commande)]
    cibles = sum(bool(re.search(r"\s\"?-(pl\b|Dtest=)", commande)) for commande in trouves)
    return len(trouves) - cibles, cibles


def durees_ci(runs, debut, fin):
    """Durees en minutes des runs verts crees entre debut et fin."""
    return [(instant(r["updatedAt"]) - instant(r["createdAt"])) / 60
            for r in runs if r["conclusion"] == "success" and debut <= instant(r["createdAt"]) <= fin]


def principal(dossier, debut, fin, runs=None):
    debut, fin = instant(debut), instant(fin)
    intervalles, commandes = [], {}
    for journal in sorted(Path(dossier).rglob("*.jsonl")):
        lus, vues = lire(journal.read_text(encoding="utf-8").splitlines(), debut, fin)
        intervalles += lus
        commandes.update(vues)
    if not intervalles:
        print("Aucune activité entre ces deux dates.")
        return 1
    complets, cibles = verifies(commandes.values())
    total = max(b for _, b in intervalles) - min(a for a, _ in intervalles)
    print("| Mesure | Valeur |\n|---|---|")
    print(f"| Durée totale | {total / 3600:.1f} h |")
    print(f"| Durée active | {duree(intervalles) / 3600:.1f} h |")
    print(f"| `verify` locaux complets | {complets} |")
    print(f"| `verify` locaux ciblés | {cibles} |")
    if runs:
        ci = durees_ci(json.loads(Path(runs).read_text(encoding="utf-8")), debut, fin)
        texte = f"{len(ci)}, médiane {statistics.median(ci):.1f} min, maximum {max(ci):.1f} min" if ci else "aucun"
        print(f"| Runs CI verts | {texte} |")
    return 0


if __name__ == "__main__":
    sys.stdout.reconfigure(encoding="utf-8")
    sys.exit(principal(*sys.argv[1:5]))
