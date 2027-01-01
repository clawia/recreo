import importlib.util
import json
import unittest
from pathlib import Path

spec = importlib.util.spec_from_file_location("temps", Path(__file__).with_name("mesurer-temps.py"))
temps = importlib.util.module_from_spec(spec)
spec.loader.exec_module(temps)

DEBUT, FIN = temps.instant("2026-01-02T00:00:00"), temps.instant("2026-01-03T00:00:00")


def entree(genre, heure, *blocs):
    return json.dumps({"type": genre, "timestamp": f"2026-01-02T{heure}.000Z", "message": {"content": list(blocs)}})


def appel(identifiant, depart, retour, nom="Bash", commande="ls"):
    return [entree("assistant", depart, {"type": "tool_use", "id": identifiant, "name": nom,
                                         "input": {"command": commande}}),
            entree("user", retour, {"type": "tool_result", "tool_use_id": identifiant})]


class Durees(unittest.TestCase):
    def active(self, *lignes):
        return temps.duree(temps.lire(lignes, DEBUT, FIN)[0])

    def test_union_sans_double_compte(self):
        self.assertEqual(15, temps.duree([(0, 10), (5, 15)]))

    def test_outil_et_reponse_comptes(self):
        self.assertEqual(90, self.active(*appel("1", "10:00:00", "10:01:00"), entree("assistant", "10:01:30")))

    def test_arret_et_attente_d_un_agent_ignores(self):
        self.assertEqual(0, self.active(*appel("1", "10:00:00", "12:00:00")))
        self.assertEqual(0, self.active(*appel("2", "10:00:00", "10:30:00", "Agent")))

    def test_verify_complets_et_cibles(self):
        commandes = ["mvn -B verify", "cd x && JAVA_HOME=y mvnd.cmd -B clean verify > v.log",
                     'mvn -B verify -pl bootstrap -am', 'mvn -B verify "-Dtest=A"',
                     "mvn -B test", "grep verify v.log", "python verifier-depot.py"]
        self.assertEqual((2, 2), temps.verifies(commandes))

    def test_runs_verts_de_la_periode(self):
        def run(jour, conclusion):
            return {"createdAt": f"2026-01-{jour}T10:00:00Z", "updatedAt": f"2026-01-{jour}T10:20:00Z",
                    "conclusion": conclusion}

        runs = [run("02", "success"), run("02", "failure"), run("05", "success")]
        self.assertEqual([20], temps.durees_ci(runs, DEBUT, FIN))


if __name__ == "__main__":
    unittest.main()
