import importlib.util
import unittest
from pathlib import Path

spec = importlib.util.spec_from_file_location("depot", Path(__file__).with_name("verifier-depot.py"))
depot = importlib.util.module_from_spec(spec)
spec.loader.exec_module(depot)

PERSO = "1+compte@users.noreply.github.com"


class Commits(unittest.TestCase):
    def erreurs(self, auteur=PERSO, committer=PERSO, sujet="[NAD] s00: criteres", fusion=False):
        return list(depot.verifier_commits([("abc", auteur, committer, sujet, fusion)]))

    def test_conforme(self):
        self.assertEqual([], self.erreurs())
        self.assertEqual([], self.erreurs(committer="noreply@github.com"))
        self.assertEqual([], self.erreurs(sujet="Merge branch s01", fusion=True))

    def test_fautif(self):
        self.assertEqual(1, len(self.erreurs(sujet="s00: criteres")))
        self.assertEqual(1, len(self.erreurs(sujet="[BOB] criteres")))
        self.assertEqual(1, len(self.erreurs(sujet="[NAD] critères")))
        self.assertEqual(1, len(self.erreurs(auteur="nom@entreprise.example")))
        self.assertEqual(1, len(self.erreurs(committer="nom@entreprise.example")))


class Textes(unittest.TestCase):
    def erreurs(self, texte, nom="a.md"):
        return list(depot.verifier_textes({nom: texte}))

    def test_chemins(self):
        for fautif in ("C:/perso/x", r"D:\outils\jdk", "voir /home/lea/x", "/Users/lea", "/c/perso/x"):
            self.assertEqual(1, len(self.erreurs(fautif)), fautif)
        for correct in ("~/.m2/toolchains.xml", "$HOME/x", "https://example.org/a/bc/", "a/b/c/d"):
            self.assertEqual([], self.erreurs(correct), correct)

    def test_jeton(self):
        self.assertEqual(1, len(self.erreurs("github_pat_" + "a" * 30)))

    def test_amendement(self):
        nom = "squad/decisions/produit/DEC-0002-x.md"
        self.assertEqual(1, len(self.erreurs("## Amendement du 2 mars", nom)))
        self.assertEqual([], self.erreurs("Remplacée par DEC-0003", nom))


class Index(unittest.TestCase):
    def test_index(self):
        noms = ["squad/outils/commun/a.py", "squad/outils/commun/a-test.py", "squad/outils/README.md"]
        self.assertEqual([], list(depot.verifier_index(noms, "| `commun/a.py` |")))
        self.assertEqual(1, len(list(depot.verifier_index(noms, ""))))


class Tests(unittest.TestCase):
    def erreurs(self, test, paquet=depot.CONTENU + "cm1-homophones.yaml"):
        return list(depot.verifier_tests({paquet: "", "bootstrap/src/test/java/XTest.java": test}))

    def test_paquet_nomme(self):
        self.assertEqual(1, len(self.erreurs('charger("cm1-homophones")')))
        self.assertEqual(1, len(self.erreurs('lire("contenu/cm1-homophones.yaml")')))

    def test_conforme(self):
        self.assertEqual([], self.erreurs('charger("exemple")'))
        self.assertEqual([], self.erreurs('/* vu sur cm1-homophones */ charger("exemple") // cm1-homophones'))
        self.assertEqual([], self.erreurs('charger("cm1-homophones-fictifs")'))
        self.assertEqual([], self.erreurs('charger("cm1-homophones")', paquet="README.md"))


class Revues(unittest.TestCase):
    def erreurs(self, numero, suite="", statut="clos le 2027-01-02"):
        texte = f"# Sprint\n\n- **Statut** : {statut}\n{suite}"
        return list(depot.verifier_revues({f"squad/sprints/s{numero:02}.md": texte}))

    def test_fautif(self):
        for numero in (4, 6, 7, 9):
            self.assertEqual(1, len(self.erreurs(numero)), numero)
        self.assertEqual(1, len(self.erreurs(6, "## Effet des corrections\n")))

    def test_conforme(self):
        self.assertEqual([], self.erreurs(6, "## Revue des sessions\n"))
        self.assertEqual([], self.erreurs(7, "## Effet des corrections\n"))
        self.assertEqual([], self.erreurs(6, statut="ouvert"))
        for numero in (1, 3, 5, 8):
            self.assertEqual([], self.erreurs(numero), numero)


if __name__ == "__main__":
    unittest.main()
