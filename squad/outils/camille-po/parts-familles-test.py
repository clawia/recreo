import contextlib
import importlib.util
import io
import tempfile
import unittest
from pathlib import Path

spec = importlib.util.spec_from_file_location("parts", Path(__file__).with_name("parts-familles.py"))
parts = importlib.util.module_from_spec(spec)
spec.loader.exec_module(parts)


class Parts(unittest.TestCase):
    def setUp(self):
        dossier = tempfile.TemporaryDirectory()
        self.addCleanup(dossier.cleanup)
        self.racine = Path(dossier.name)
        (self.racine / "contenu").mkdir()
        for paquet in ("a", "b", "c"):
            (self.racine / "contenu" / f"{paquet}.yaml").write_text("descripteur: {niveau: CP}\n", encoding="utf-8")
        # "a" est servi deux fois en « choisir » et une fois en « classer » : 2 jeux, pas 3.
        jeux = [("choix", "a"), ("texte-a-trou", "a"), ("associer", "a"), ("denombrer", "b"), ("choix", "c")]
        (self.racine / "catalogue.yaml").write_text(
            "jeux:\n" + "".join(f"- {{mecanique: {m}, paquet: {p}}}\n" for m, p in jeux), encoding="utf-8")

    def lancer(self, plafond, etat="non couverte"):
        matrice = self.racine / "matrice.md"
        matrice.write_text(f"| MAT-CM2-01 | a | non couvert | - | {etat} |\n"
                           "| MAT-CM2-02 | b | non couvrable | - | non couverte |\n", encoding="utf-8")
        with contextlib.redirect_stdout(io.StringIO()) as sortie:
            code = parts.principal(self.racine, plafond, matrice)
        return code, sortie.getvalue()

    def test_parts_par_niveau(self):
        self.assertEqual(parts.mesurer(self.racine), {"CP": {"choisir": 3, "classer": 1}})

    def test_plafond(self):
        self.assertEqual(self.lancer(75)[0], 0)
        code, sortie = self.lancer(70)
        self.assertEqual(code, 1)
        self.assertIn("ERREUR : CP : « choisir » au-dessus de 70 %", sortie)

    def test_cm2(self):
        (self.racine / "contenu" / "d.yaml").write_text("descripteur: {niveau: CM2}\n", encoding="utf-8")
        with (self.racine / "catalogue.yaml").open("a", encoding="utf-8") as catalogue:
            catalogue.write("- {mecanique: choix, paquet: d}\n")
        code, sortie = self.lancer(75)
        self.assertEqual(code, 0)
        self.assertIn("CM2 : 1 jeux ; choisir 1 (100.0 %)", sortie)
        self.assertIn("CM2 : pas de plafond", sortie)
        code, sortie = self.lancer(75, "couverte")
        self.assertEqual(code, 1)
        self.assertIn("ERREUR : CM2 : « choisir » au-dessus de 40 %", sortie)


if __name__ == "__main__":
    unittest.main()
