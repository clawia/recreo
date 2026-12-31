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

    def test_les_collections_se_comptent_avec_leurs_objets(self):
        def collection(nombre):
            return {"nombre": nombre, "distracteurs": ["1", "2"], "indice": "Par dix."}

        jeux = [{"mecanique": "denombrer", "paquet": "c", "consigneAdulte": "a"}]
        paquets = {"c": {"type": "collections", "collections": [collection("24"), collection("79"), collection("61")]}}
        self.assertEqual({("denombrer", "collections + lecture par l'adulte", "-"): (3, 91, "c", "collection-1")},
                         outil.couples(jeux, paquets))

    def test_chaque_couple_garde_son_item_le_plus_long(self):
        jeux = [{"mecanique": "choix", "paquet": "p"}]
        paquets = {"p": {"type": "question", "items": [item(), item(enonce="plus long"), item()]}}
        self.assertEqual({("choix", "element court", "cote a cote"): (3, 11, "p", "item-1")}, outil.couples(jeux, paquets))

    def test_un_couple_par_disposition_avec_son_item_le_plus_long(self):
        jeux = [{"mecanique": "choix", "paquet": nom} for nom in ("ligne", "colonne", "carte")]
        paquets = {nom: {"type": "question", "items": [item(distracteurs=["x" * taille]), item()]}
                   for nom, taille in [("ligne", 4), ("colonne", 5), ("carte", 13)]}
        trouves = outil.couples(jeux, paquets)
        self.assertEqual({("choix", "element court", "cote a cote"): "ligne",
                          ("choix", "element court", "en colonne"): "colonne",
                          ("choix", "element court", "carte"): "carte",
                          ("choix", "phrase", "carte"): "carte"},
                         {cle: valeur[2] for cle, valeur in trouves.items()})

    def test_cote_a_cote_jusqu_a_six_quand_l_adulte_lit_tous_les_items(self):
        lu = item(distracteurs=["x" * 6], texteAVoixHaute="m")
        self.assertEqual("cote a cote", outil.disposition({"type": "question", "items": [lu]}))
        self.assertEqual("en colonne", outil.disposition({"type": "question", "items": [lu, item()]}))

    def test_les_additions_sont_toutes_comptees(self):
        paquet = {"type": "additions-bornees", "parametres": {"sommeMaximale": 10, "indice": "i"}}
        self.assertEqual(65, len(outil.items(paquet)))

    def test_les_plateaux_se_comptent_par_type(self):
        classer = {"support": ["ab"], "indice": "i", "explication": "e",
                   "categories": [{"nom": "Un", "elements": ["x"]}, {"nom": "Deux", "elements": ["y"]}]}
        relier = {"indice": "i", "explication": "e", "cibleEnTrop": "z",
                  "paires": [{"element": {"image": "d", "texteAlternatif": "Un dessin."}, "cible": "4"}]}
        memory = {"paires": [{"cartes": ["1", "2"], "lecture": "1 2"}]}
        jeux = [{"mecanique": "associer", "paquet": "c"}, {"mecanique": "associer", "paquet": "r"},
                {"mecanique": "memory", "paquet": "m"}]
        paquets = {"c": {"type": "categories", "plateaux": [classer]},
                   "r": {"type": "paires", "plateaux": [relier]},
                   "m": {"type": "memory", "plateaux": [memory]}}
        self.assertEqual({("associer", "catégories + texte support", "-"): (1, 12, "c", "plateau-0"),
                          ("associer", "paires + image", "-"): (1, 4, "r", "plateau-0"),
                          ("memory", "paires", "-"): (1, 5, "m", "plateau-0")}, outil.couples(jeux, paquets))

    def test_les_ordres_et_les_tuiles(self):
        rangement = {"debut": "a", "fin": "b", "elements": ["1", "22"], "indice": "i"}
        phrase = {"elements": ["Le", "chat"], "enTrop": ["le"], "indice": "i", "explication": "e"}
        tuiles = {"illustration": "d", "texteAVoixHaute": "m", "tuiles": ["ch", "a"], "indice": "i"}
        jeux = [{"mecanique": "glisser-deposer", "paquet": "r"}, {"mecanique": "glisser-deposer", "paquet": "p"},
                {"mecanique": "puzzle", "paquet": "t"}]
        paquets = {"r": {"type": "rangement", "plateaux": [rangement]},
                   "p": {"type": "phrase", "plateaux": [phrase, {**phrase, "indice": "iiii"}]},
                   "t": {"type": "tuiles", "plateaux": [tuiles]}}
        self.assertEqual({("glisser-deposer", "ordre", "-"): (3, 13, "p", "plateau-1"),
                          ("puzzle", "tuiles + image + lecture par l'adulte", "-"): (1, 5, "t", "plateau-0")},
                         outil.couples(jeux, paquets))

    def test_les_droites_se_comptent_par_nombre_a_placer(self):
        courte = {"reperes": ["0", "10"], "pas": "1", "nombres": [{"nombre": "5"}]}
        longue = {"reperes": ["0", "100"], "pas": "10", "nombres": [{"nombre": "30", "explication": "abc"}]}
        jeux = [{"mecanique": "droite-graduee", "paquet": "d"}]
        paquets = {"d": {"type": "droite", "droites": [courte, longue]}}
        self.assertEqual({("droite-graduee", "droite", "-"): (2, 9, "d", "item-1")}, outil.couples(jeux, paquets))

    def test_les_images_au_choix_d_un_paquet_mot_image(self):
        mot = {"mot": "salade", "image": "i1", "texteAlternatif": "t", "indice": "in", "explication": "ex",
               "distracteurs": [{"nom": "sapin", "image": "i2", "texteAlternatif": "t"}]}
        jeux = [{"mecanique": "choix", "paquet": "m"}]
        paquets = {"m": {"type": "mot-image", "items": [mot]}}
        self.assertEqual({("choix", "images au choix", "carte"): (1, 10, "m", "item-0")}, outil.couples(jeux, paquets))


if __name__ == "__main__":
    unittest.main()
