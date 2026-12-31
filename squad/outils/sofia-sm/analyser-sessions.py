"""Erreurs shell des agents, lues dans les journaux locaux des sessions Claude Code.

Usage : python squad/outils/sofia-sm/analyser-sessions.py <dossier des sessions> <debut ISO UTC> [fin ISO UTC]
La sortie ne contient que des compteurs : ni commande, ni sortie, ni chemin.
"""
import json
import re
import sys
from collections import Counter
from pathlib import Path

TROP_LONGUE = "commande trop longue"
CAUSES = {
    TROP_LONGUE: r"too long to hand to the shell",
    "module Python introuvable": r"^ModuleNotFoundError",
    "encodage cp1252": r"^UnicodeEncodeError",
    "find a travers RTK": r"find: paths must precede expression",
    "commande absente": r"command not found",
    "playwright.__version__": r"module 'playwright' has no attribute '__version__'",
    "navigateur Playwright absent": r"Executable doesn't exist at",
}


def texte(contenu):
    if isinstance(contenu, str):
        return contenu
    return "\n".join(bloc.get("text", "") for bloc in contenu or [] if isinstance(bloc, dict))


def appels(sources, debut, fin):
    """sources : (agent, lignes). Rend (agent, en erreur, sortie), une fois par appel."""
    vus = set()
    for agent, lignes in sources:
        shell = set()
        for ligne in lignes:
            entree = json.loads(ligne)
            message = entree.get("message")
            contenu = message.get("content") if isinstance(message, dict) else None
            for bloc in contenu if isinstance(contenu, list) else []:
                if bloc.get("type") == "tool_use" and bloc.get("name") in ("Bash", "PowerShell"):
                    shell.add(bloc["id"])
                elif bloc.get("type") == "tool_result" and bloc.get("tool_use_id") in shell - vus:
                    if debut <= entree.get("timestamp", "")[:19] <= fin:
                        vus.add(bloc["tool_use_id"])
                        yield agent, bool(bloc.get("is_error")), texte(bloc.get("content"))


def totaliser(sources, debut, fin):
    agents, causes = {}, Counter()
    for agent, erreur, sortie in appels(sources, debut, fin):
        compteurs = agents.setdefault(agent, [0, 0])
        compteurs[0] += 1
        compteurs[1] += erreur
        for cause, motif in CAUSES.items():
            # Le refus du shell est toujours une erreur ; ailleurs, le texte n'est que cite.
            if (erreur or cause != TROP_LONGUE) and re.search(motif, sortie, re.MULTILINE):
                causes[cause] += 1
    return agents, causes


def sources_de(dossier):
    for journal in sorted(dossier.rglob("*.jsonl")):
        fiche = journal.with_suffix(".meta.json")
        nom = json.loads(fiche.read_text(encoding="utf-8"))["agentType"] if fiche.is_file() else "fil principal"
        yield nom, journal.read_text(encoding="utf-8").splitlines()


def principal(dossier, debut, fin="9999"):
    agents, causes = totaliser(sources_de(Path(dossier)), debut, fin)
    print("| Agent | Appels | En erreur |\n|---|---:|---:|")
    for agent, (total, erreurs) in sorted(agents.items(), key=lambda a: -a[1][0]):
        print(f"| {agent} | {total} | {erreurs} |")
    total = sum(a[0] for a in agents.values())
    print(f"| Total | {total} | {sum(a[1] for a in agents.values())} |\n")
    print("| Cause connue | Sorties |\n|---|---:|")
    for cause in CAUSES:
        print(f"| {cause} | {causes[cause]} |")
    return 0 if total else 1


if __name__ == "__main__":
    sys.stdout.reconfigure(encoding="utf-8")
    sys.exit(principal(*sys.argv[1:4]))
