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

    def lancer(self, plafond):
        with contextlib.redirect_stdout(io.StringIO()) as sortie:
            code = parts.principal(self.racine, plafond)
        return code, sortie.getvalue()

    def test_parts_par_niveau(self):
        self.assertEqual(parts.mesurer(self.racine), {"CP": {"choisir": 3, "classer": 1}})

    def test_plafond(self):
        self.assertEqual(self.lancer(75)[0], 0)
        code, sortie = self.lancer(70)
        self.assertEqual(code, 1)
        self.assertIn("ERREUR : CP : « choisir » au-dessus de 70 %", sortie)


if __name__ == "__main__":
    unittest.main()
