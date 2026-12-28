package com.recreo.adapters.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/** Chaque faute remplace un morceau d'un contenu juste, et le message doit la nommer. */
class CatalogueYamlTest {

    static final String CATALOGUE = """
            schema: 1
            jeux:
              - id: jeu
                titre: "Un titre"
                consigne: "Une consigne"
                mecanique: choix
                paquet: fictif
                nombreDeManches: 10
            """;

    static final String PAQUET = """
            schema: 1
            id: fictif
            type: question
            descripteur: { matiere: "Une matière", niveau: "CP", domaine: "Un domaine", competence: "Une compétence" }
            lignesDeReferentiel: ["XXX-CP-01"]
            items:
              - enonce: "Un énoncé"
                bonneReponse: "a"
                distracteurs: ["b", "c"]
                indice: "Un indice"
            """;

    @Test
    void leContenuDeDepartEstJuste() {
        assertEquals(1, lire(CATALOGUE, PAQUET).jeux().size());
    }

    @ParameterizedTest
    @CsvSource(quoteCharacter = '`', delimiter = '|', value = {
        "schema: 1           | schema: 2          | schéma inconnu",
        "id: fictif          | id: autre          | porte l'identifiant autre",
        "type: question      | type: inconnu      | type de paquet inconnu : inconnu",
        "\"CP\"              | \"CE9\"            | CE9",
        "indice:             | indise:            | clé inconnue 'indise'",
        "items:              | parametres:        | clé inconnue 'parametres'",
        "bonneReponse: \"a\" | bonneReponse: 010  | items[0].bonneReponse",
        "bonneReponse: \"a\" | explication: \"a\" | 'bonneReponse' est absent",
        "[\"b\", \"c\"]      | [\"b\", \"a\"]     | toutes différentes",
        "[\"b\", \"c\"]      | []                 | items[0].distracteurs",
        "indice:             | illustration:      | 'illustrationTexteAlternatif' est absent",
        "indice:             | enonce:            | duplicate key",
    })
    void unPaquetFautifEstRefuse(String juste, String fautif, String message) {
        refuse(CATALOGUE, remplacer(PAQUET, juste, fautif), message);
    }

    @ParameterizedTest
    @CsvSource(quoteCharacter = '`', delimiter = '|', value = {
        "mecanique: choix    | mecanique: inconnue     | mécanique inconnue : inconnue",
        "titre:              | tittre:                 | clé inconnue 'tittre'",
        "nombreDeManches: 10 | nombreDeManches: \"10\" | 'nombreDeManches' est absent",
    })
    void unCatalogueFautifEstRefuse(String juste, String fautif, String message) {
        refuse(remplacer(CATALOGUE, juste, fautif), PAQUET, message);
    }

    @Test
    void deuxJeuxDeMemeIdentifiantSontRefuses() {
        String entree = CATALOGUE.substring(CATALOGUE.indexOf("  - id"));
        refuse(CATALOGUE + entree, PAQUET, "deux jeux portent l'identifiant jeu");
    }

    @Test
    void unFichierAbsentEstNomme() {
        var erreur = assertThrows(IllegalArgumentException.class, () -> new CatalogueYaml("/absent"));
        assertTrue(erreur.getMessage().contains("/absent/catalogue.yaml"), erreur::getMessage);
    }

    private static String remplacer(String texte, String juste, String fautif) {
        assertTrue(texte.contains(juste), juste);
        return texte.replace(juste, fautif);
    }

    private static void refuse(String catalogue, String paquet, String message) {
        var erreur = assertThrows(IllegalArgumentException.class, () -> lire(catalogue, paquet));
        assertTrue(erreur.getMessage().contains(message), erreur::getMessage);
    }

    private static CatalogueYaml lire(String catalogue, String paquet) {
        return new CatalogueYaml(Map.of("catalogue.yaml", catalogue, "contenu/fictif.yaml", paquet)::get);
    }
}
