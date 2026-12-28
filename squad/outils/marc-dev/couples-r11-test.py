"""Tests de couples-r11.py, sur des donnees fabriquees."""
import importlib.util
import unittest
from pathlib import Path

spec = importlib.util.spec_from_file_location("outil", Path(__file__).with_name("couples-r11.py"))
outil = importlib.util.module_from_spec(spec)
spec.loader.exec_module(outil)


def item(**champs):
    return {"enonce": "e", "bonneReponse": "a", "distracteurs": ["b"], **champs}


class Couples(unittest.TestCase):

    def test_les_types_se_combinent(self):
        self.assertEqual("element court", outil.type_d_item(item(), False))
        self.assertEqual("phrase + image + lecture par l'adulte",
                         outil.type_d_item(item(distracteurs=["x" * 13], illustration="i"), True))
        self.assertEqual("oeuvres au choix",
                         outil.type_d_item(item(bonneReponse="oeuvre-1", distracteurs=["oeuvre-2"]), False))
        self.assertEqual("image", outil.type_d_item({"enonce": "e", "illustration": "i", "zones": []}, False))

    def test_chaque_couple_garde_son_item_le_plus_long(self):
        jeux = [{"mecanique": "choix", "paquet": "p"}]
        paquets = {"p": {"type": "question", "items": [item(), item(enonce="plus long"), item()]}}
        self.assertEqual({("choix", "element court"): (3, 11, "p", "item-1")}, outil.couples(jeux, paquets))

    def test_les_additions_sont_toutes_comptees(self):
        paquet = {"type": "additions-bornees", "parametres": {"sommeMaximale": 10, "indice": "i"}}
        self.assertEqual(65, len(outil.items(paquet)))


if __name__ == "__main__":
    unittest.main()
