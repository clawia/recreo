"""Appels d'outil en erreur des agents, lues dans les journaux locaux des sessions Claude Code.

Usage : python squad/outils/sofia-sm/analyser-sessions.py <dossier des sessions> <debut ISO UTC> [fin ISO UTC]
La sortie ne contient que des compteurs : ni commande, ni sortie, ni chemin.
"""
import json
import re
import sys
from collections import Counter
from pathlib import Path

TROP_LONGUE = "commande trop longue"
SHELL = ("Bash", "PowerShell")
# L'ordre compte : une erreur shell recoit la premiere cause reconnue.
CAUSES = {
    TROP_LONGUE: r"too long to hand to the shell",
    "module Python introuvable": r"^ModuleNotFoundError",
    "encodage cp1252": r"^UnicodeEncodeError",
    "find a travers RTK": r"find: paths must precede expression",
    "commande absente": r"command not found",
    "playwright.__version__": r"module 'playwright' has no attribute '__version__'",
    "navigateur Playwright absent": r"Executable doesn't exist at",
    "autre exception Python": r"^Traceback",
    "chemin absent": r"No such file|introuvable|cannot access|syntaxe du nom",
}
SANS_MESSAGE = "code retour sans message reconnu"
AUTRE_OUTIL = "erreur d'un autre outil"
# Ces deux motifs sont trop larges pour etre cherches dans une sortie reussie.
HORS_SORTIES = ("autre exception Python", "chemin absent")


def texte(contenu):
    if isinstance(contenu, str):
        return contenu
    return "\n".join(bloc.get("text", "") for bloc in contenu or [] if isinstance(bloc, dict))


def appels(sources, debut, fin):
    """sources : (agent, lignes). Rend (agent, outil, en erreur, sortie), une fois par appel."""
    vus = set()
    for agent, lignes in sources:
        outils = {}
        for ligne in lignes:
            entree = json.loads(ligne)
            message = entree.get("message")
            contenu = message.get("content") if isinstance(message, dict) else None
            for bloc in contenu if isinstance(contenu, list) else []:
                if bloc.get("type") == "tool_use":
                    outils[bloc["id"]] = bloc.get("name")
                elif bloc.get("type") == "tool_result":
                    identifiant = bloc.get("tool_use_id")
                    if identifiant in outils and identifiant not in vus:
                        if debut <= entree.get("timestamp", "")[:19] <= fin:
                            vus.add(identifiant)
                            sortie = texte(bloc.get("content"))
                            yield agent, outils[identifiant], bool(bloc.get("is_error")), sortie


def motif_present(cause, sortie):
    return re.search(CAUSES[cause], sortie, re.MULTILINE)


def cause_de(outil, sortie):
    if outil not in SHELL:
        return AUTRE_OUTIL
    return next((cause for cause in CAUSES if motif_present(cause, sortie)), SANS_MESSAGE)


def totaliser(sources, debut, fin):
    """Rend les appels par (agent, outil), les erreurs par (agent, outil, cause) et les sorties par cause."""
    totaux, erreurs, sorties = Counter(), Counter(), Counter()
    for agent, outil, erreur, sortie in appels(sources, debut, fin):
        totaux[agent, outil] += 1
        if erreur:
            erreurs[agent, outil, cause_de(outil, sortie)] += 1
        if outil in SHELL:
            for cause in CAUSES:
                # Le refus du shell est toujours une erreur ; ailleurs, le texte n'est que cite.
                cite = cause == TROP_LONGUE and not erreur
                if cause not in HORS_SORTIES and not cite and motif_present(cause, sortie):
                    sorties[cause] += 1
    return totaux, erreurs, sorties


def sources_de(dossier):
    for journal in sorted(dossier.rglob("*.jsonl")):
        fiche = journal.with_suffix(".meta.json")
        nom = json.loads(fiche.read_text(encoding="utf-8"))["agentType"] if fiche.is_file() else "fil principal"
        yield nom, journal.read_text(encoding="utf-8").splitlines()


def cumuler(compteur, rang):
    cumul = Counter()
    for cle, nombre in compteur.items():
        cumul[cle[rang]] += nombre
    return cumul


def tableau(titres, lignes):
    print("\n| " + " | ".join(titres) + " |\n|" + "---|" * len(titres))
    for ligne in lignes:
        print("| " + " | ".join(map(str, ligne)) + " |")


def principal(dossier, debut, fin="9999"):
    totaux, erreurs, sorties = totaliser(sources_de(Path(dossier)), debut, fin)
    for titre, rang in (("Outil", 1), ("Agent", 0)):
        en_erreur = cumuler(erreurs, rang)
        tableau((titre, "Appels", "En erreur"),
                [(nom, total, en_erreur[nom]) for nom, total in cumuler(totaux, rang).most_common()])
    tableau(("Cause", "Erreurs"), cumuler(erreurs, 2).most_common())
    tableau(("Agent", "Outil", "Cause", "Erreurs"), [(*cle, n) for cle, n in sorted(erreurs.items())])
    tableau(("Cause connue", "Sorties shell, en erreur ou non"),
            [(cause, sorties[cause]) for cause in CAUSES if cause not in HORS_SORTIES])
    print(f"\nTotal : {sum(erreurs.values())} erreurs sur {sum(totaux.values())} appels")
    return 0 if totaux else 1


if __name__ == "__main__":
    sys.stdout.reconfigure(encoding="utf-8")
    sys.exit(principal(*sys.argv[1:4]))
