"""Tokens d'un sprint par agent, lus dans le journal local d'une session Claude Code.

Usage : python squad/outils/sofia-sm/compter-tokens.py <session.jsonl> <debut ISO UTC> [fin ISO UTC]
Les agents sont lus dans le dossier <session>/subagents. Un sprint sur plusieurs sessions demande un
appel par session.
"""
import json
import sys
from collections import defaultdict
from pathlib import Path

PLAFOND = 2_000_000
COMPTEURS = ("output_tokens", "input_tokens", "cache_creation_input_tokens", "cache_read_input_tokens")


def lire(lignes, debut, fin):
    """Un message occupe plusieurs lignes du journal : seule la derniere est comptee."""
    messages = {}
    for ligne in lignes:
        entree = json.loads(ligne)
        if entree.get("type") == "assistant" and debut <= entree["timestamp"] <= fin:
            message = entree["message"]
            if message["model"] != "<synthetic>":
                messages[message["id"]] = (message["model"], message["usage"])
    return messages.values()


def totaliser(sources, debut, fin):
    totaux = defaultdict(lambda: [0] * len(COMPTEURS))
    for agent, lignes in sources:
        for modele, usage in lire(lignes, debut, fin):
            for rang, compteur in enumerate(COMPTEURS):
                totaux[agent, modele][rang] += usage.get(compteur) or 0
    return dict(totaux)


def sources_de(session):
    yield "fil principal", session.read_text(encoding="utf-8").splitlines()
    for journal in sorted(session.with_suffix("").glob("subagents/**/*.jsonl")):
        fiche = journal.with_suffix(".meta.json")
        nom = json.loads(fiche.read_text(encoding="utf-8"))["agentType"] if fiche.is_file() else journal.stem
        yield nom, journal.read_text(encoding="utf-8").splitlines()


def principal(session, debut, fin="9999"):
    totaux = totaliser(sources_de(Path(session)), debut, fin)
    print("| Agent | Modèle | Générés | Entrée | Cache créé | Cache lu |\n|---|---|---:|---:|---:|---:|")
    for (agent, modele), valeurs in sorted(totaux.items(), key=lambda t: -t[1][0]):
        print(f"| {agent} | {modele} | " + " | ".join(f"{v:_}".replace("_", " ") for v in valeurs) + " |")
    generes = sum(valeurs[0] for valeurs in totaux.values())
    print(f"\nTotal généré : {generes:_} sur {PLAFOND:_}".replace("_", " "))
    return 0 if 0 < generes < PLAFOND else 1


if __name__ == "__main__":
    sys.stdout.reconfigure(encoding="utf-8")
    sys.exit(principal(*sys.argv[1:4]))
