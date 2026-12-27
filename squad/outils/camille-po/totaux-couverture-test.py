import importlib.util
import tempfile
import unittest
from pathlib import Path

spec = importlib.util.spec_from_file_location("totaux", Path(__file__).with_name("totaux-couverture.py"))
totaux = importlib.util.module_from_spec(spec)
spec.loader.exec_module(totaux)

REFERENTIEL = "- [MAT-CP-01] a\n- [MAT-CP-02] b\n- [MAT-CM1-01] c\n"
MATRICE = """| MAT-CP-01 | a | validé | cp-a | non couverte |
| MAT-CP-02 | b | non couvert | - | non couverte |
| MAT-CM1-01 | c | non couvrable | - | non couverte |
| MAT-CP-02 | à écrire |
"""
PAQUETS = "| cp-a | MAT-CP-01 | validé | fiche.md:1 | oui |\n"


class Totaux(unittest.TestCase):
    def analyser(self, matrice=MATRICE, paquets=PAQUETS):
        with tempfile.TemporaryDirectory() as dossier:
            racine = Path(dossier)
            (racine / "mathematiques").mkdir()
            (racine / "mathematiques" / "competences-cp.md").write_text(REFERENTIEL, encoding="utf-8")
            (racine / "matrice.md").write_text(matrice, encoding="utf-8")
            (racine / "paquets.md").write_text(paquets, encoding="utf-8")
            return totaux.analyser(racine)

    def test_totaux(self):
        matrice, paquets, erreurs = self.analyser()
        self.assertEqual(erreurs, [])
        sortie = "\n".join(totaux.rapport(matrice, paquets))
        self.assertIn("CP : 2 lignes, 2 atteignables", sortie)
        self.assertIn("validées / atteignables : 1/2", sortie)
        self.assertIn("restantes (1) : MAT-CP-02", sortie)
        self.assertIn("CM1 : 1 lignes, 0 atteignables", sortie)
        self.assertIn("paquets CP+CM1 : 1 ; validé 1, validé sous réserve 0, non validé 0", sortie)

    def test_contradictions(self):
        cas = [
            {"matrice": MATRICE.replace("| MAT-CM1-01 | c | non couvrable | - | non couverte |\n", "")},
            {"matrice": MATRICE + "| MAT-CP-01 | a | validé | cp-a | non couverte |\n"},
            {"matrice": MATRICE.replace("| MAT-CP-02 | à écrire |\n", "")},
            {"matrice": MATRICE.replace("| cp-a |", "| - |")},
            {"paquets": PAQUETS.replace("| validé |", "| à voir |")},
        ]
        for modification in cas:
            with self.subTest(modification=modification):
                self.assertTrue(self.analyser(**modification)[2])


if __name__ == "__main__":
    unittest.main()
