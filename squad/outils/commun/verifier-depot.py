"""Garde-fous du depot, lances par la CI et avant un push.

Usage : python squad/outils/commun/verifier-depot.py [plage de commits]
Sans plage, tous les commits de HEAD sont verifies.
"""
import re
import subprocess
import sys
from pathlib import Path

TAGS = "CAM|SOF|THEO|MARC|LEA|YAN|INES|REL|NAD"
CHEMIN = re.compile(r"(?<![0-9A-Za-z/])(?:[A-Za-z]:[\\/]\w|/(?:home|Users)/\w|/[a-z]/\w+/)")
JETON = re.compile(r"github_pat_\w{20}|gh[pousr]_\w{30}")
OUTILS = "squad/outils/"
COMMENTAIRE = re.compile(r"/\*.*?\*/|//[^\n]*", re.DOTALL)
CONTENU = "adapters/adapter-content/src/main/resources/contenu/"


def verifier_commits(commits):
    """commits : (sha, adresse auteur, adresse committer, sujet, est une fusion)."""
    for sha, auteur, committer, sujet, fusion in commits:
        if not fusion and not re.match(rf"\[({TAGS})\] \S", sujet):
            yield f"{sha} : prefixe d'agent absent : {sujet}"
        if not sujet.isascii():
            yield f"{sha} : sujet non ASCII"
        for adresse in {auteur, committer} - {"noreply@github.com"}:
            if not adresse.endswith("@users.noreply.github.com"):
                yield f"{sha} : adresse autre que noreply GitHub"


def verifier_textes(textes):
    for nom, texte in textes.items():
        for numero, ligne in enumerate(texte.splitlines(), 1):
            if CHEMIN.search(ligne):
                yield f"{nom}:{numero} : chemin de poste de travail"
            if JETON.search(ligne):
                yield f"{nom}:{numero} : jeton GitHub"
        if nom.startswith("squad/decisions/") and re.search(r"(?im)^\W*amendement\b", texte):
            yield f"{nom} : une decision se remplace, elle ne s'amende pas"


def verifier_index(noms, index):
    for nom in noms:
        if nom.startswith(OUTILS) and Path(nom).suffix in {".py", ".sh", ".js", ".java", ".ps1"}:
            if "-test." not in nom and f"`{nom[len(OUTILS):]}`" not in index:
                yield f"{nom} : outil absent de {OUTILS}README.md"


def verifier_tests(textes):
    """Un test qui nomme un paquet reel lui est dedie : il doit parcourir les paquets ou en fabriquer un."""
    paquets = [Path(nom).stem for nom in textes if nom.startswith(CONTENU) and nom.endswith(".yaml")]
    if not paquets:
        return
    nomme = re.compile(rf"(?<![\w-])({'|'.join(map(re.escape, paquets))})(?![\w-])")
    for nom, texte in textes.items():
        if "/src/test/" in nom:
            for paquet in sorted(set(nomme.findall(COMMENTAIRE.sub("", texte)))):
                yield f"{nom} : test dedie au paquet {paquet}"


def verifier_revues(textes):
    """Revue des sessions aux sprints 6, 9, 12 ; effet des corrections aux sprints 4, 7, 10."""
    for nom, texte in textes.items():
        sprint = re.fullmatch(r"squad/sprints/s(\d+)\.md", nom)
        if not sprint or not re.search(r"(?m)^- \*\*Statut\*\* : clos\b", texte):
            continue
        numero = int(sprint[1])
        for attendu, titre in ((numero >= 6 and numero % 3 == 0, "Revue des sessions"),
                               (numero >= 4 and numero % 3 == 1, "Effet des corrections")):
            if attendu and not re.search(rf"(?m)^## {titre}\b", texte):
                yield f"{nom} : sprint clos sans section « {titre} »"


def git(*arguments):
    return subprocess.run(["git", *arguments], check=True, capture_output=True).stdout.decode("utf-8")


def principal(plage):
    commits = []
    for ligne in git("log", "--format=%h%x09%ae%x09%ce%x09%P%x09%s", plage).split("\n"):
        if ligne:
            sha, auteur, committer, parents, sujet = ligne.split("\t", 4)
            commits.append((sha, auteur, committer, sujet, " " in parents))
    textes = {}
    noms = [nom for nom in git("ls-files", "-z").split("\0") if nom and Path(nom).is_file()]
    for nom in noms:
        octets = Path(nom).read_bytes()
        if b"\0" not in octets and nom != f"{OUTILS}commun/verifier-depot-test.py":
            textes[nom] = octets.decode("utf-8", "replace")
    erreurs = [*verifier_commits(commits), *verifier_textes(textes),
               *verifier_tests(textes), *verifier_revues(textes),
               *verifier_index(noms, textes.get(f"{OUTILS}README.md", ""))]
    for erreur in erreurs:
        print(f"::error::{erreur}")
    print(f"{len(commits)} commits et {len(noms)} fichiers lus, {len(erreurs)} erreur(s).")
    return 1 if erreurs or not commits or not noms else 0


if __name__ == "__main__":
    sys.exit(principal(sys.argv[1] if len(sys.argv) > 1 else "HEAD"))
