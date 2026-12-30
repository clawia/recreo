package com.recreo.adapters.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;
import org.yaml.snakeyaml.Yaml;

/**
 * Un signe double ou un guillemet ne doit pas se retrouver seul en bout de ligne (P0613, P0644) : l'espace qui le
 * joint a son mot est insecable. La regle porte sur les jeux a associer, de memory et a ordonner. Les textes repris
 * de round-two pour les autres mecaniques sont compares mot pour mot a leur source.
 */
class PonctuationTest {

    private static final Set<String> MECANIQUES = Set.of("associer", "memory", "glisser-deposer");
    private static final Pattern ESPACE_SECABLE = Pattern.compile(" [:;!?»]|« ");

    @Test
    void lesConsignesEtLesPlateauxNOntQueDesEspacesInsecables() throws IOException {
        var defauts = new ArrayList<String>();
        List<Map<String, Object>> jeux = cast(lire("/catalogue.yaml").get("jeux"));
        var controles = jeux.stream().filter(jeu -> MECANIQUES.contains(String.valueOf(jeu.get("mecanique")))).toList();
        assertFalse(controles.isEmpty());
        for (var jeu : controles) {
            relever(jeu.get("id") + ".titre", jeu.get("titre"), defauts);
            relever(jeu.get("id") + ".consigne", jeu.get("consigne"), defauts);
            var paquet = String.valueOf(jeu.get("paquet"));
            var contenu = lire("/contenu/" + paquet + ".yaml");
            contenu.remove("descripteur");
            relever(paquet, contenu, defauts);
        }
        assertEquals(List.of(), defauts);
    }

    @Test
    void uneEspaceSecableEstRelevee() {
        var defauts = new ArrayList<String>();
        relever("texte", Map.of("a", List.of("Un mot : un autre", "Vrai ?", "le « mot", "mot »")), defauts);
        relever("juste", "Un mot\u00a0: «\u00a0oui\u00a0»\u00a0?", defauts);
        assertEquals(4, defauts.size(), defauts::toString);
    }

    private static void relever(String chemin, Object valeur, List<String> defauts) {
        switch (valeur) {
            case Map<?, ?> table -> table.forEach((cle, v) -> relever(chemin + "." + cle, v, defauts));
            case List<?> liste -> liste.forEach(v -> relever(chemin, v, defauts));
            case String texte when ESPACE_SECABLE.matcher(texte).find() -> defauts.add(chemin + " : " + texte);
            case null, default -> { }
        }
    }

    private static Map<String, Object> lire(String ressource) throws IOException {
        try (var flux = PonctuationTest.class.getResourceAsStream(ressource)) {
            return new Yaml().load(flux);
        }
    }

    @SuppressWarnings("unchecked")
    private static List<Map<String, Object>> cast(Object liste) {
        return (List<Map<String, Object>>) liste;
    }
}
