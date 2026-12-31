import importlib.util
import json
import unittest
from pathlib import Path

spec = importlib.util.spec_from_file_location("sessions", Path(__file__).with_name("analyser-sessions.py"))
sessions = importlib.util.module_from_spec(spec)
spec.loader.exec_module(sessions)

REFUS = "it is too long to hand to the shell"


def appel(identifiant, sortie, erreur=False, outil="Bash", heure="2026-01-02T10:00:00.000Z"):
    blocs = [{"type": "tool_use", "id": identifiant, "name": outil},
             {"type": "tool_result", "tool_use_id": identifiant, "is_error": erreur, "content": sortie}]
    return [json.dumps({"timestamp": heure, "message": {"content": [bloc]}}) for bloc in blocs]


class Totaux(unittest.TestCase):
    def total(self, *lignes):
        return sessions.totaliser([("a", list(lignes))], "2026-01-02", "2026-01-03")

    def test_appels_et_erreurs_par_outil_et_cause(self):
        totaux, erreurs, _ = self.total(*appel("1", "ok"), *appel("2", REFUS, True),
                                        *appel("3", "x", True, "PowerShell"), *appel("4", "absent", True, "Read"))
        self.assertEqual({("a", "Bash"): 2, ("a", "PowerShell"): 1, ("a", "Read"): 1}, totaux)
        self.assertEqual({("a", "Bash", sessions.TROP_LONGUE): 1, ("a", "PowerShell", sessions.SANS_MESSAGE): 1,
                          ("a", "Read", sessions.AUTRE_OUTIL): 1}, erreurs)

    def test_une_seule_cause_par_erreur(self):
        sortie = "Traceback\nModuleNotFoundError: No module named 'yaml'"
        _, erreurs, _ = self.total(*appel("1", sortie, True))
        self.assertEqual({("a", "Bash", "module Python introuvable"): 1}, erreurs)

    def test_cause_dans_une_sortie_sans_erreur(self):
        _, erreurs, sorties = self.total(*appel("1", "ModuleNotFoundError: No module named 'yaml'"))
        self.assertEqual(({}, {"module Python introuvable": 1}), (erreurs, sorties))

    def test_refus_cite_non_compte(self):
        self.assertEqual({}, self.total(*appel("1", REFUS))[2])

    def test_ignores(self):
        hors = appel("1", "x", heure="2026-01-05T10:00:00.000Z")
        self.assertEqual({}, self.total(*hors, '{"type": "mode"}')[0])

    def test_appel_repris_compte_une_fois(self):
        lignes = appel("1", "ok")
        self.assertEqual({("a", "Bash"): 1}, self.total(*lignes, *lignes)[0])


if __name__ == "__main__":
    unittest.main()
