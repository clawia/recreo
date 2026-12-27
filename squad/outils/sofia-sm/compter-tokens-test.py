import importlib.util
import json
import unittest
from pathlib import Path

spec = importlib.util.spec_from_file_location("tokens", Path(__file__).with_name("compter-tokens.py"))
tokens = importlib.util.module_from_spec(spec)
spec.loader.exec_module(tokens)


def ligne(identifiant, generes, heure="2026-01-02T10:00:00Z", modele="m"):
    return json.dumps({"type": "assistant", "timestamp": heure, "message": {
        "id": identifiant, "model": modele, "usage": {"output_tokens": generes, "input_tokens": 1}}})


class Totaux(unittest.TestCase):
    def total(self, *lignes):
        return tokens.totaliser([("a", lignes)], "2026-01-02", "2026-01-03")

    def test_message_compte_une_fois(self):
        self.assertEqual({("a", "m"): [7, 1, 0, 0]}, self.total(ligne("1", 5), ligne("1", 7)))

    def test_somme_et_bornes(self):
        hors = ligne("3", 100, "2026-01-01T10:00:00Z")
        self.assertEqual({("a", "m"): [12, 2, 0, 0]}, self.total(ligne("1", 5), ligne("2", 7), hors))

    def test_lignes_ignorees(self):
        self.assertEqual({}, self.total('{"type": "user"}', ligne("1", 5, modele="<synthetic>")))


if __name__ == "__main__":
    unittest.main()
