"""Tests de comparer-contenu.py, sur des donnees fabriquees : ils ne demandent pas l'historique."""
import copy
import importlib.util
import unittest
from pathlib import Path

spec = importlib.util.spec_from_file_location("outil", Path(__file__).with_name("comparer-contenu.py"))
outil = importlib.util.module_from_spec(spec)
spec.loader.exec_module(outil)

CRITERES = """
**Textes corrigés avant de servir (R6)**

| Réserve | R6 | Motif |
|---|---|---|
| `X-1` | **oui** | "cite" |

| Paquet | Réserve | Item | Champ | Texte accepté |
|---|---|---|---|---|
| `cp-fictif` | `X-1` | 1, 2 | `indice` | "Neuf." |
| `cp-fictif` | `X-2` | 2 | `distracteurs` | "c", "d" |

| Item | Champ | Texte accepté |
|---|---|---|
| 1 | `indice` | "Avec 'tu'." |

## 7. Suite
"""

REFERENCE = {"id": "cp-fictif", "items": [{"indice": "a", "bonneReponse": "b"},
                                          {"indice": "a", "distracteurs": ["x", "y"]}]}


class Lecture(unittest.TestCase):

    def test_les_deux_tableaux_de_la_section_6(self):
        self.assertEqual([("cp-fictif", 1, "indice", "Neuf."), ("cp-fictif", 2, "indice", "Neuf."),
                          ("cp-fictif", 2, "distracteurs", ["c", "d"]),
                          (outil.CONJUGAISON, 1, "indice", "Avec 'tu'.")], outil.corrections(CRITERES))

    def test_deux_textes_pour_un_indice_sont_refuses(self):
        with self.assertRaises(ValueError):
            outil.corrections(CRITERES.replace('"Neuf."', '"Neuf.", "Autre."'))

    def test_les_verdicts(self):
        lignes = "\n".join(f"| cp-{nom} | X | {verdict} | p | oui |" for nom, verdict in
                           [("a", "validé"), ("b", "validé sous réserve"), ("c", "non validé")])
        self.assertEqual({"cp-a": True, "cp-b": True, "cp-c": False}, outil.paquets_valides(lignes))


class Comparaison(unittest.TestCase):

    def ecarts(self, lu):
        voulu = outil.attendu("cp-fictif", REFERENCE, outil.corrections(CRITERES))
        return list(outil.differences("cp-fictif", voulu, lu))

    def corrige(self):
        return {"id": "cp-fictif", "items": [{"indice": "Neuf.", "bonneReponse": "b"},
                                             {"indice": "Neuf.", "distracteurs": ["c", "d"]}]}

    def test_les_corrections_appliquees_ne_sont_pas_des_ecarts(self):
        self.assertEqual([], self.ecarts(self.corrige()))

    def test_une_correction_oubliee_est_un_ecart(self):
        self.assertEqual(4, len(self.ecarts(REFERENCE)))

    def test_un_autre_changement_est_un_ecart(self):
        for champ, valeur in [("bonneReponse", "B"), ("enonce", "ajoute")]:
            lu = self.corrige()
            lu["items"][0][champ] = valeur
            self.assertEqual(1, len(self.ecarts(lu)), champ)
        lu = self.corrige()
        lu["items"].pop()
        self.assertEqual(1, len(self.ecarts(lu)))

    def test_la_cle_d_indices_caches_n_est_retiree_que_de_la_conjugaison(self):
        paquet = {outil.CLE_RETIREE: True, "items": []}
        self.assertNotIn(outil.CLE_RETIREE, outil.attendu(outil.CONJUGAISON, paquet, []))
        self.assertIn(outil.CLE_RETIREE, outil.attendu("cp-fictif", paquet, []))


class EcartsDeS71(unittest.TestCase):

    CRITERES = """
## 14. S7-1

| Item | Proposition comptée fausse | Constat | Page |
|---|---|---|---|
| 1 | « x » | vraie | p |

**Textes acceptés d'avance.** Mot pour mot.

| Paquet | Réserve | Item | Champ | Texte accepté |
|---|---|---|---|---|
| `cm1-fictif` | `P1220` | 1 | `distracteurs` | "c", "d" |

| N° | Critère | Vérification |
|---|---|---|
| CA1 | texte | diff |
"""
    REFERENCE = {"items": [{"bonneReponse": "a", "distracteurs": ["x", "y"]},
                           {"bonneReponse": "b", "distracteurs": ["x", "y"]}]}

    def ecarts(self, distracteurs_1, distracteurs_2):
        admises = outil.corrections(self.CRITERES, outil.TABLEAU_DE_S7_1)
        lu = copy.deepcopy(self.REFERENCE)
        lu["items"][0]["distracteurs"], lu["items"][1]["distracteurs"] = distracteurs_1, distracteurs_2
        return list(outil.differences("cm1-fictif", outil.attendu("cm1-fictif", self.REFERENCE, admises), lu))

    def test_la_section_14_en_fin_de_fichier_est_lue(self):
        self.assertEqual([("cm1-fictif", 1, "distracteurs", ["c", "d"])],
                         outil.corrections(self.CRITERES, outil.TABLEAU_DE_S7_1))

    def test_l_ecart_admis_passe(self):
        self.assertEqual([], self.ecarts(["c", "d"], ["x", "y"]))

    def test_un_autre_texte_ou_un_autre_item_est_un_ecart(self):
        self.assertEqual(["cm1-fictif.items[1].distracteurs[2] : 'e' au lieu de 'd'"],
                         self.ecarts(["c", "e"], ["x", "y"]))
        self.assertEqual(["cm1-fictif.items[2].distracteurs[1] : 'c' au lieu de 'x'",
                          "cm1-fictif.items[2].distracteurs[2] : 'd' au lieu de 'y'"],
                         self.ecarts(["c", "d"], ["c", "d"]))


class EcartsDeS78(unittest.TestCase):

    CRITERES = EcartsDeS71.CRITERES + """
## 15. S7

**Textes acceptés d'avance, S7-8** : ces lignes l'emportent.

| Paquet | Réserve | Item | Champ | Texte accepté |
|---|---|---|---|---|
| `cm1-fictif` | `P1500` | 1 | `distracteurs` | "e", "f" |
| `cm1-fictif` | `P1500` | 2 | `enonce` | "Neuf\u00a0: 1\u00a0000." |

| Paquet | Ce qui change | Valeur acceptée |
|---|---|---|
| `cm1-neuf` | plateau 4 | "z" |
"""

    def attendu(self):
        admises = (outil.corrections(self.CRITERES, outil.TABLEAU_DE_S7_1)
                   + outil.corrections(self.CRITERES, outil.TABLEAU_DE_S7_8))
        return outil.attendu("cm1-fictif", EcartsDeS71.REFERENCE, admises)

    def test_la_section_15_l_emporte_sur_la_section_14(self):
        self.assertEqual(["e", "f"], self.attendu()["items"][0]["distracteurs"])

    def test_une_espace_secable_ou_le_texte_de_la_section_14_est_un_ecart(self):
        lu = self.attendu()
        lu["items"][0]["distracteurs"] = ["c", "d"]
        lu["items"][1]["enonce"] = "Neuf : 1 000."
        self.assertEqual(3, len(list(outil.differences("cm1-fictif", self.attendu(), lu))))

    def test_seule_la_competence_des_paquets_nommes_change_et_avec_ce_texte(self):
        nom, competence = next(iter(outil.COMPETENCES_ADMISES.items()))
        reference = {"descripteur": {"niveau": "CM1", "competence": "ancienne"}, "items": []}

        def ecarts(paquet, lue):
            lu = {"descripteur": {"niveau": "CM1", "competence": lue}, "items": []}
            return len(list(outil.differences("p", outil.attendu(paquet, reference, []), lu)))

        self.assertEqual(0, ecarts(nom, competence))
        self.assertEqual(1, ecarts(nom, "ancienne"))
        self.assertEqual(1, ecarts(nom, "autre"))
        self.assertEqual(1, ecarts("cm1-fictif", competence))
        self.assertEqual("ancienne", reference["descripteur"]["competence"])


class Designation(unittest.TestCase):

    SECTION = """
**Textes de la désignation.** Deux reserves.

| Paquet, champ | Texte accepté | Réserve | Exigé avant de servir |
|---|---|---|---|
| plan, indice du tableau | "Neuf." | `X` | **oui** |
| frise, texte alternatif du soir (1 items) | "Alt." | `Y` | **oui** |

## 6. Suite
"""
    REFERENCES = {
        "cp-plan-de-la-classe": {"items": [{"bonneZone": "bureau"}, {"bonneZone": "tableau"}]},
        "cp-frise-de-la-journee": {"items": [{"illustration": "frise-soir-routine"}]},
    }

    def test_la_section_5_designe_les_items(self):
        self.assertEqual([("cp-plan-de-la-classe", 2, "indice", "Neuf."),
                          ("cp-frise-de-la-journee", 1, "illustrationTexteAlternatif", "Alt.")],
                         outil.corrections_de_designation(self.SECTION, self.REFERENCES))

    def test_le_texte_alternatif_du_plan_vise_les_items_du_plan(self):
        section = self.SECTION.replace("| plan, indice du tableau |", "| plan, texte alternatif du plan (2 items) |")
        references = {**self.REFERENCES, "cp-plan-de-la-classe": {"items": [{"illustration": "plan-classe"}] * 2}}
        self.assertEqual([("cp-plan-de-la-classe", 1, "illustrationTexteAlternatif", "Neuf."),
                          ("cp-plan-de-la-classe", 2, "illustrationTexteAlternatif", "Neuf.")],
                         outil.corrections_de_designation(section, references)[:2])

    def test_un_nombre_d_items_qui_ne_correspond_pas_est_refuse(self):
        with self.assertRaises(ValueError):
            outil.corrections_de_designation(self.SECTION.replace("(1 items)", "(4 items)"), self.REFERENCES)

    def test_seuls_les_cadres_sont_ignores(self):
        def paquet(x, libelle):
            return {"items": [{"zones": [{"libelle": libelle, "cadre": {"x": x}}]}]}

        def ecarts(lu):
            return list(outil.differences("p", outil.sans_cadres(paquet(1, "a")), outil.sans_cadres(lu)))

        self.assertEqual([], ecarts(paquet(2.5, "a")))
        self.assertEqual(1, len(ecarts(paquet(1, "b"))))


class Catalogue(unittest.TestCase):

    REFERENCE = [{"id": "j", "mecanique": "bandit-manchot", "paquet": "cp-a"},
                 {"id": "k", "mecanique": "bandit-manchot", "paquet": "cp-c"}]
    VALIDES = {"cp-a": True, "cp-c": False}

    def ecarts(self, lu):
        return list(outil.ecarts_catalogue(self.REFERENCE, lu, {"cp-a"}, self.VALIDES))

    def test_le_catalogue_attendu(self):
        self.assertEqual([], self.ecarts([{"id": "j", "mecanique": "choix", "paquet": "cp-a"}]))

    def test_les_sept_paquets_et_eux_seuls_passent_au_texte_a_trou(self):
        noms = [*sorted(outil.A_TROU), "cm1-synonymes"]
        self.assertEqual(8, len(noms))
        valides = dict.fromkeys(noms, True)
        reference = [{"id": nom, "mecanique": "bandit-manchot", "paquet": nom} for nom in noms]
        lu = [{**jeu, "mecanique": "texte-a-trou" if jeu["paquet"] in outil.A_TROU else "choix"} for jeu in reference]

        def ecarts(servi):
            return list(outil.ecarts_catalogue(reference, servi, set(noms), valides))

        self.assertEqual([], ecarts(lu))
        for rang, mecanique in [(7, "texte-a-trou"), (0, "choix")]:
            faux = [dict(jeu) for jeu in lu]
            faux[rang]["mecanique"] = mecanique
            self.assertEqual(1, len(ecarts(faux)), noms[rang])

    def test_une_autre_mecanique_reste_celle_de_la_reference(self):
        reference = [{"id": "d", "mecanique": "designation", "paquet": "cp-a"}]
        self.assertEqual([], list(outil.ecarts_catalogue(reference, reference, set(), self.VALIDES, {"cp-a"})))

    def test_l_ordre_n_est_pas_compare_mais_un_id_en_double_est_un_ecart(self):
        reference = [{"id": i, "mecanique": "saisie", "paquet": "cp-a"} for i in ("x", "y")]

        def ecarts(lu):
            return list(outil.ecarts_catalogue(reference, lu, set(), self.VALIDES, {"cp-a"}))

        self.assertEqual([], ecarts(reference[::-1]))
        self.assertEqual(["catalogue : id en double x"], ecarts(reference + reference[:1]))

    def test_la_consigne_a_l_adulte_d_un_jeu_de_saisie_est_comparee(self):
        a_choix, autres = outil.classer({"cp-a": {"type": "question"}, "cp-s": {"type": "saisie"}})
        self.assertEqual(({"cp-a"}, {"cp-s"}), (a_choix, autres))
        reference = [{"id": "s", "mecanique": "saisie", "paquet": "cp-s", "consigneAdulte": "Dites."}]
        lu = [{**reference[0], "consigneAdulte": "Lisez."}]
        ecarts = list(outil.ecarts_catalogue(reference, lu, set(), {"cp-s": True}, autres))
        self.assertEqual(1, len(ecarts))
        self.assertIn("consigneAdulte", ecarts[0])

    def test_seuls_les_jeux_de_p0411_changent_de_consigne(self):
        jeu_id, consigne = next(iter(outil.CONSIGNES_ADMISES.items()))
        for ident, attendus in [(jeu_id, 0), ("autre", 1)]:
            reference = [{"id": ident, "mecanique": "bandit-manchot", "paquet": "cp-a", "consigne": "Ecris."}]
            lu = [{**reference[0], "mecanique": "choix", "consigne": consigne}]
            ecarts = list(outil.ecarts_catalogue(reference, lu, {"cp-a"}, self.VALIDES))
            self.assertEqual(attendus, len(ecarts), ident)

    def test_seuls_les_jeux_de_p1163_changent_de_titre(self):
        jeu_id, titre = next(iter(outil.TITRES_ADMIS.items()))
        for ident, attendus in [(jeu_id, 0), ("autre", 1)]:
            reference = [{"id": ident, "mecanique": "bandit-manchot", "paquet": "cp-a", "titre": "Ancien"}]
            lu = [{**reference[0], "mecanique": "choix", "titre": titre}]
            ecarts = list(outil.ecarts_catalogue(reference, lu, {"cp-a"}, self.VALIDES))
            self.assertEqual(attendus, len(ecarts), ident)

    def test_chaque_titre_admis_est_celui_du_catalogue(self):
        catalogue = Path(__file__).parents[3] / outil.RESSOURCES / "catalogue.yaml"
        servis = {jeu["id"]: jeu["titre"] for jeu in outil.yaml.safe_load(catalogue.read_bytes())["jeux"]}
        self.assertEqual(outil.TITRES_ADMIS, {ident: servis.get(ident) for ident in outil.TITRES_ADMIS})

    def test_un_jeu_absent_ou_non_valide_est_un_ecart(self):
        self.assertTrue(any("aucun jeu pour cp-a" in e for e in self.ecarts([])))
        lu = [{"id": "j", "mecanique": "choix", "paquet": "cp-a"},
              {"id": "k", "mecanique": "choix", "paquet": "cp-c"}]
        self.assertEqual(["catalogue : cp-c n'est pas un paquet valide"], self.ecarts(lu))


class IndicesDuPlan(unittest.TestCase):

    REFERENCE = {"items": [{"indice": "ancien", "bonneZone": "z"} for _ in range(6)]}

    def test_seuls_les_indices_ecrits_dans_l_outil_sont_admis(self):
        admises = [("cp-plan-de-la-classe", 1, "indice", "section 5"), *outil.INDICES_DU_PLAN]
        voulu = outil.attendu("cp-plan-de-la-classe", self.REFERENCE, admises)
        self.assertEqual([texte for *_, texte in outil.INDICES_DU_PLAN], [i["indice"] for i in voulu["items"]])
        lu = copy.deepcopy(voulu)
        lu["items"][0]["indice"] = "autre"
        self.assertEqual(1, len(list(outil.differences("p", voulu, lu))))


class PaquetsNeufs(unittest.TestCase):

    VERDICTS = """
| cp-repris | X | validé | p | oui |
| cp-neuf-associer | X | validé sous réserve | p | oui |
| cp-refuse-associer | X | non validé | p | non |
"""
    REPRIS = {"type": "question", "items": [{"enonce": "a"}]}
    NEUF = {"type": "paires", "plateaux": [{"illustration": "oeuvre-neuve",
                                            "paires": [{"element": {"image": "collection-a"}, "cible": "texte"}]}]}

    def ecarts(self, servis):
        return outil.ecarts_paquets(outil.paquets_valides(self.VERDICTS), {"cp-repris": self.REPRIS}, servis, [])

    def test_un_paquet_neuf_valide_est_admis(self):
        self.assertEqual([], self.ecarts({"cp-repris": self.REPRIS, "cp-neuf-associer": self.NEUF}))

    def test_un_paquet_neuf_de_collections_ne_nomme_aucune_image(self):
        collections = {"type": "collections",
                       "collections": [{"nombre": "24", "distracteurs": ["42", "25"], "indice": "Par dix."}]}
        self.assertEqual([], self.ecarts({"cp-repris": self.REPRIS, "cp-neuf-associer": collections}))
        self.assertEqual(set(), outil.images_nommees(collections))

    def test_une_ligne_cm2_de_paquets_md_est_lue(self):
        lignes = "| cm2-a | X | validé | p | oui |\n| cm2-b | X | non validé | p | non |"
        self.assertEqual({"cm2-a": True, "cm2-b": False}, outil.paquets_valides(lignes))

    def test_un_paquet_sans_verdict_est_refuse(self):
        for nom in ("cp-inconnu-associer", "cp-refuse-associer"):
            servis = {"cp-repris": self.REPRIS, "cp-neuf-associer": self.NEUF, nom: self.NEUF}
            self.assertEqual([f"{nom} : paquet sans validation"], self.ecarts(servis))

    def test_un_paquet_repris_reste_compare(self):
        ecarts = self.ecarts({"cp-repris": {"type": "question", "items": [{"enonce": "b"}]},
                              "cp-neuf-associer": self.NEUF})
        self.assertEqual(["cp-repris.items[1].enonce : 'b' au lieu de 'a'"], ecarts)

    def test_un_paquet_valide_absent_est_un_ecart(self):
        self.assertEqual(["cp-neuf-associer : paquet valide absent"], self.ecarts({"cp-repris": self.REPRIS}))

    def test_seule_une_image_nommee_par_un_paquet_neuf_est_admise(self):
        references = {"s/reprise.svg": b"r"}
        images = {"s/reprise.svg": b"r", "s/collection-a.svg": b"n", "s/oeuvre-neuve.jpg": b"n",
                  "s/texte.svg": b"n"}
        ecarts = list(outil.ecarts_images(images, references.get, [self.NEUF]))
        self.assertEqual(["s/texte.svg : image neuve qu'aucun paquet neuf valide ne nomme"], ecarts)
        ecarts = list(outil.ecarts_images({"s/reprise.svg": b"autre"}, references.get, [self.NEUF]))
        self.assertEqual([f"s/reprise.svg : differe de {outil.REFERENCE}"], ecarts)

    def test_une_image_du_registre_des_droits_est_admise_dans_oeuvres_seulement(self):
        images = {"s/oeuvres/oeuvre-01.jpg": b"n", "s/illustrations/oeuvre-01.jpg": b"n"}
        ecarts = list(outil.ecarts_images(images, {}.get, [], {"oeuvre-01"}))
        self.assertEqual(["s/illustrations/oeuvre-01.jpg : image neuve qu'aucun paquet neuf valide ne nomme"], ecarts)

    def test_une_image_renommee_se_compare_sous_son_ancien_nom(self):
        references = {"s/oeuvres/oeuvre-hippopotame.jpg": b"r"}
        self.assertEqual([], list(outil.ecarts_images({"s/oeuvres/oeuvre-07.jpg": b"r"}, references.get, [])))
        self.assertEqual([f"s/oeuvres/oeuvre-07.jpg : differe de {outil.REFERENCE}"],
                         list(outil.ecarts_images({"s/oeuvres/oeuvre-07.jpg": b"autre"}, references.get, [])))
        self.assertEqual({"items": [{"illustration": "oeuvre-07", "distracteurs": ["oeuvre-chambre"]}]},
                         outil.attendu("cp-fictif", {"items": [{"illustration": "oeuvre-hippopotame",
                                                                "distracteurs": ["oeuvre-chambre"]}]}, []))

    def test_les_dessins_des_paquets_du_sprint_4_sont_admis(self):
        mot_image = {"type": "mot-image", "items": [{"mot": "a", "image": "dessin-a",
                                                     "distracteurs": [{"nom": "b", "image": "dessin-b"}]}]}
        scene = {"type": "categories", "plateaux": [{"illustration": "scene-a"}]}
        images = {f"s/illustrations/{nom}.svg": b"n" for nom in ("dessin-a", "dessin-b", "scene-a")}
        self.assertEqual([], list(outil.ecarts_images(images, {}.get, [mot_image, scene])))

    def test_seul_le_dessin_de_fri_r3_peut_differer_de_la_reference(self):
        dossier = f"{outil.STATIQUE}illustrations/"
        chemins = [f"{dossier}frise-soir-routine.svg", f"{dossier}frise-journee-ecole.svg"]
        ecarts = list(outil.ecarts_images(dict.fromkeys(chemins, b"neuf"), dict.fromkeys(chemins, b"r").get, []))
        self.assertEqual([f"{chemins[1]} : differe de {outil.REFERENCE}"], ecarts)

    def test_le_jeu_d_un_paquet_neuf_est_admis_et_exige(self):
        valides = {"cp-neuf-associer": True}
        neufs = frozenset(valides)
        jeu = {"id": "n", "mecanique": "associer", "paquet": "cp-neuf-associer"}
        self.assertEqual([], list(outil.ecarts_catalogue([], [jeu], set(), valides, neufs=neufs)))
        self.assertEqual(["catalogue : aucun jeu pour cp-neuf-associer"],
                         list(outil.ecarts_catalogue([], [], set(), valides, neufs=neufs)))


if __name__ == "__main__":
    unittest.main()
