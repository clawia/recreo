import importlib.util
import tempfile
import unittest
from pathlib import Path

spec = importlib.util.spec_from_file_location("totaux", Path(__file__).with_name("totaux-couverture.py"))
totaux = importlib.util.module_from_spec(spec)
spec.loader.exec_module(totaux)

def ligne(code, intitule, rubrique="Atteignable"):
    return f"- [{code}] {intitule}\n  - Source : p. 1.\n  - {rubrique} : choix.\n"


REFERENTIEL = ligne("MAT-CP-01", "a") + ligne("MAT-CP-02", "b") + ligne("MAT-CM1-01", "c", "Non couvrable")
MATRICE = """| MAT-CP-01 | a | validé | cp-a | non couverte |
| MAT-CP-02 | b | non couvert | - | non couverte |
| MAT-CM1-01 | c | non couvrable | - | non couverte |
"""
PAQUETS = "| cp-a | MAT-CP-01 | validé | fiche.md:1 | oui |\n"


class Totaux(unittest.TestCase):
    def analyser(self, matrice=MATRICE, paquets=PAQUETS, reference=REFERENTIEL, revoir=None):
        with tempfile.TemporaryDirectory() as dossier:
            racine = Path(dossier)
            (racine / "mathematiques").mkdir()
            (racine / "mathematiques" / "competences-cp.md").write_text(reference, encoding="utf-8")
            (racine / "matrice.md").write_text(matrice, encoding="utf-8")
            (racine / "paquets.md").write_text(paquets, encoding="utf-8")
            if revoir is not None:
                (racine / "jeux-a-revoir.md").write_text(revoir, encoding="utf-8")
            return totaux.analyser(racine)

    def refuse(self, message, **modification):
        erreurs = self.analyser(**modification)[3]
        self.assertTrue(any(message in e for e in erreurs), f"{message!r} absent de {erreurs}")

    def test_totaux(self):
        matrice, paquets, atteignables, erreurs = self.analyser()
        self.assertEqual(erreurs, [])
        sortie = "\n".join(totaux.rapport(matrice, paquets, atteignables))
        self.assertIn("CP : 2 lignes, 2 atteignables", sortie)
        self.assertIn("validées / atteignables : 1/2", sortie)
        self.assertIn("restantes (2) : MAT-CP-01, MAT-CP-02", sortie)
        self.assertIn("CM1 : 1 lignes, 0 atteignables", sortie)
        self.assertIn("paquets CP+CM1 : 1 ; validé 1, validé sous réserve 0, non validé 0", sortie)

    def test_cm2(self):
        reference = REFERENTIEL + ligne("MAT-CM2-01", "d") + ligne("MAT-CM2-02", "e", "Non couvrable")
        matrice = MATRICE + ("| MAT-CM2-01 | d | non couvert | cm2-d | non couverte |\n"
                             "| MAT-CM2-02 | e | non couvrable | - | non couverte |\n")
        paquets = PAQUETS + "| cm2-d | MAT-CM2-01 | validé | fiche.md:2 | oui |\n"
        lues, lus, atteignables, erreurs = self.analyser(matrice, paquets, reference)
        self.assertEqual(erreurs, [])
        sortie = "\n".join(totaux.rapport(lues, lus, atteignables))
        self.assertIn("CP : 2 lignes, 2 atteignables", sortie)
        self.assertIn("CM2 : 2 lignes, 1 atteignables", sortie)
        self.assertIn("paquets CP+CM1 : 1 ;", sortie)
        self.assertIn("paquets CM2 : 1 ;", sortie)
        # Une ligne CM2 presente d'un seul cote est une erreur.
        self.assertIn("MAT-CM2-01 : absent de la matrice ou des referentiels",
                      self.analyser(reference=reference)[3])
        self.assertTrue(self.analyser(matrice, paquets)[3])

    def test_contradictions(self):
        double = "| MAT-CP-01 | a | validé | cp-a | non couverte |\n"
        cas = {
            "MAT-CM1-01 : absent de la matrice": {
                "matrice": MATRICE.replace("| MAT-CM1-01 | c | non couvrable | - | non couverte |\n", "")},
            "MAT-CP-01 : deux lignes dans la matrice": {"matrice": MATRICE + double},
            "MAT-CP-02 : deux fois dans les referentiels": {"reference": REFERENTIEL + ligne("MAT-CP-02", "b")},
            "cp-a : ligne inconnue MAT-CP-99": {
                "paquets": PAQUETS.replace("| MAT-CP-01 |", "| MAT-CP-01, MAT-CP-99 |")},
            "MAT-CP-01 : paquets sources differents": {"matrice": MATRICE.replace("| cp-a |", "| - |")},
            "MAT-CP-02 : statut inconnu": {"matrice": MATRICE.replace("| non couvert |", "| à voir |")},
            "cp-a : verdict ou catalogue inconnu": {"paquets": PAQUETS.replace("| validé |", "| à voir |")},
            "referentiel ou liste des paquets vide": {"paquets": ""},
        }
        for message, modification in cas.items():
            with self.subTest(message):
                self.refuse(message, **modification)

    def test_codes_retires(self):
        retire = MATRICE + "\n## Codes retirés\n\n| MAT-CP-03 | vieux | absente | - | BO |\n"
        paquets = PAQUETS + "| cp-vieux | MAT-CP-03 | validé | fiche.md:3 | oui |\n"
        revoir = "## À revoir\n\n| cp-vieux | MAT-CP-03 | retirée |\n"
        self.assertEqual(self.analyser(retire, paquets, revoir=revoir)[3], [])
        self.refuse("absent de jeux-a-revoir.md", matrice=retire, paquets=paquets)
        self.refuse("absent de jeux-a-revoir.md", matrice=retire, paquets=paquets,
                    revoir=revoir.replace("À revoir", "À rattacher"))
        self.refuse("paquet inconnu cp-rien", revoir="## À revoir\n\n| cp-rien | x |\n")
        dans_la_matrice = "\n## Mathématiques CP\n\n| MAT-CP-03 | vieux | validé | cp-vieux | non couverte |\n"
        self.refuse("MAT-CP-03 : code retire dans la matrice", matrice=retire + dans_la_matrice,
                    paquets=paquets, revoir=revoir)
        self.refuse("MAT-CP-03 : code retire encore au referentiel", matrice=retire,
                    reference=REFERENTIEL + ligne("MAT-CP-03", "vieux"))
        self.refuse("MAT-CP-03 : deux fois dans les codes retires", matrice=retire + "| MAT-CP-03 | x |\n")

    def test_trou_de_numerotation(self):
        self.refuse("MAT-CP-03 : trou de numerotation",
                    reference=REFERENTIEL + ligne("MAT-CP-04", "d"),
                    matrice=MATRICE + "| MAT-CP-04 | d | non couvert | - | non couverte |\n")

    def test_referentiel(self):
        self.refuse("MAT-CP-01 : ligne de referentiel sans source",
                    reference=REFERENTIEL.replace("  - Source : p. 1.\n", "", 1))
        self.refuse("MAT-CP-01 : ni atteignable ni non couvrable",
                    reference=REFERENTIEL.replace("  - Atteignable : choix.\n", "", 1))
        self.refuse("MAT-CP-02 : intitule different", matrice=MATRICE.replace("| b |", "| autre |"))
        self.refuse("MAT-CM1-01 : statut contraire", matrice=MATRICE.replace(
            "| c | non couvrable | - | non couverte |", "| c | non couvrable | - | couverte |"))
        self.refuse("MAT-CM2-01 : statut contraire", reference=REFERENTIEL + ligne("MAT-CM2-01", "d"),
                    matrice=MATRICE + "| MAT-CM2-01 | d | non couvrable | - | non couverte |\n")
        # Un intitule sur deux lignes au referentiel tient sur une ligne dans la matrice.
        coupe = REFERENTIEL.replace("[MAT-CP-02] b", "[MAT-CP-02] b\n  suite")
        self.assertEqual(self.analyser(MATRICE.replace("| b |", "| b suite |"), reference=coupe)[3], [])

    def test_niveau_du_paquet(self):
        self.refuse("cp-a : niveau different de celui de MAT-CM1-01",
                    paquets=PAQUETS.replace("| MAT-CP-01 |", "| MAT-CP-01, MAT-CM1-01 |"))

    def test_lignes_restantes(self):
        # Calculees sur le referentiel et la colonne round-three, quel que soit le statut de round-two.
        matrice, paquets, atteignables, _ = self.analyser(
            MATRICE.replace("| cp-a | non couverte |", "| cp-a | couverte |"))
        self.assertIn("restantes (1) : MAT-CP-02", "\n".join(totaux.rapport(matrice, paquets, atteignables)))
        self.refuse("les lignes restantes sont calculees",
                    matrice=MATRICE + "\n## Lignes restantes après round-two\n")


if __name__ == "__main__":
    unittest.main()
