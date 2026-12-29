package com.recreo.adapters.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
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

    static final String CATEGORIES = """
            schema: 1
            id: fictif
            type: categories
            descripteur: { matiere: "Une matière", niveau: "CP", domaine: "Un domaine", competence: "Une compétence" }
            lignesDeReferentiel: ["XXX-CP-01"]
            plateaux:
              - indice: "Un indice"
                explication: "Une explication"
                categories:
                  - nom: "Un"
                    elements: ["a", "b"]
                  - nom: "Deux"
                    elements: ["c", "d"]
              - indice: "Un indice"
                explication: "Une explication"
                categories:
                  - nom: "Un"
                    elements: ["e", "f"]
                  - nom: "Deux"
                    elements: ["g", "h"]
              - indice: "Un indice"
                explication: "Une explication"
                categories:
                  - nom: "Un"
                    elements: ["i", "j"]
                  - nom: "Deux"
                    elements: ["k", "l"]
            """;

    static final String CATALOGUE_ASSOCIER = CATALOGUE.replace("mecanique: choix", "mecanique: associer")
            .replace("nombreDeManches: 10", "nombreDeManches: 3");

    static final String CATALOGUE_MEMORY = CATALOGUE.replace("mecanique: choix", "mecanique: memory")
            .replace("nombreDeManches: 10", "nombreDeManches: 1");

    static final String SAISIE = """
            schema: 1
            id: fictif
            type: saisie
            descripteur: { matiere: "Une matière", niveau: "CP", domaine: "Un domaine", competence: "Une compétence" }
            lignesDeReferentiel: ["XXX-CP-01"]
            exigenceDeForme: libre
            items:
              - enonce: "Un énoncé"
                formeDeReference: "a"
                formesAcceptees: []
            """;

    /** P0402 : la même saisie se charge avec « libre » et avec elle seule. */
    @Test
    void uneExigenceDeFormeInconnueEstRefusee() {
        var catalogue = CATALOGUE.replace("mecanique: choix", "mecanique: saisie");
        lire(catalogue, SAISIE);
        refuse(catalogue, remplacer(SAISIE, "exigenceDeForme: libre", "exigenceDeForme: stricte"),
                "exigence de forme inconnue : stricte");
    }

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

    @ParameterizedTest
    @CsvSource(quoteCharacter = '`', delimiter = '|', value = {
        "type: categories        | type: paires                    | clé inconnue 'categories'",
        "indice: \"Un indice\"   | indise: \"Un indice\"           | clé inconnue 'indise'",
        "indice: \"Un indice\"   | support: [\"x\"]                 | 'indice' est absent",
        "explication: \"Une explication\" | support: [\"x\"]           | 'explication' est absent",
        "explication:            | illustration:                   | 'illustrationTexteAlternatif' est absent",
        "nom: \"Un\"             | nom: \"Deux\"                     | deux cibles sont identiques",
        "[\"a\", \"b\"]            | [\"a\", \"a\"]                    | deux éléments sont identiques",
        "[\"a\", \"b\"]            | []                              | une liste non vide est attendue",
        "[\"a\", \"b\"]            | [\"a\", 2]                       | elements[1]",
        "[\"a\", \"b\"]            | [{image: \"x\"}]                 | 'texteAlternatif' est absent",
    })
    void unPlateauAClasserFautifEstRefuse(String juste, String fautif, String message) {
        refuse(CATALOGUE_ASSOCIER, CATEGORIES.replaceFirst(Pattern.quote(juste), Matcher.quoteReplacement(fautif)),
                message);
    }

    @ParameterizedTest
    @CsvSource({
        "CP, 2, 4", "CP, 3, 6", "CM1, 2, 6", "CM1, 4, 8",
    })
    void lesBornesDUnPlateauAClasserSontAcceptees(String niveau, int categories, int elements) {
        lire(CATALOGUE_ASSOCIER, classer(niveau, categories, elements));
    }

    /** M2a. */
    @ParameterizedTest
    @CsvSource({
        "CP, 1, 4, catégories", "CP, 4, 4, catégories", "CP, 2, 3, éléments à classer",
        "CP, 2, 7, éléments à classer", "CM1, 1, 6, catégories", "CM1, 5, 6, catégories",
        "CM1, 2, 5, éléments à classer", "CM1, 2, 9, éléments à classer",
    })
    void unPlateauAClasserHorsBornesEstRefuse(String niveau, int categories, int elements, String message) {
        refuse(CATALOGUE_ASSOCIER, classer(niveau, categories, elements), message);
    }

    /** M2b. */
    @ParameterizedTest
    @CsvSource({"CP, 2, true", "CP, 4, true", "CP, 1, false", "CP, 5, false", "CM1, 6, true", "CM1, 7, false"})
    void lesPairesARelierSontBornees(String niveau, int paires, boolean acceptees) {
        juger(CATALOGUE_ASSOCIER, relier(niveau, paires), acceptees, "paires à relier");
    }

    @Test
    void unPlateauARelierSansCibleEnTropOuARepetitionEstRefuse() {
        var juste = relier("CP", 2);
        refuse(CATALOGUE_ASSOCIER, juste.replaceFirst("cibleEnTrop: \"z\"", ""), "'cibleEnTrop' est absent");
        refuse(CATALOGUE_ASSOCIER, juste.replaceFirst("cibleEnTrop: \"z\"", "cibleEnTrop: \"c0\""),
                "deux cibles sont identiques");
    }

    /** M3a. */
    @ParameterizedTest
    @CsvSource({"CP, 4, true", "CP, 6, true", "CP, 3, false", "CP, 7, false", "CM1, 6, true", "CM1, 8, true",
        "CM1, 5, false", "CM1, 9, false"})
    void lesPairesDUnMemorySontBornees(String niveau, int paires, boolean acceptees) {
        juger(CATALOGUE_MEMORY, memory(niveau, paires), acceptees, "paires d'un memory");
    }

    @ParameterizedTest
    @CsvSource(quoteCharacter = '`', delimiter = '|', value = {
        "[\"a0\", \"b0\"] | [\"a0\"]          | une paire a deux cartes",
        "[\"a0\", \"b0\"] | [\"a0\", \"a0\"]    | identiques",
        "lecture:         | texte:            | clé inconnue 'texte'",
    })
    void unMemoryFautifEstRefuse(String juste, String fautif, String message) {
        refuse(CATALOGUE_MEMORY, memory("CP", 4).replaceFirst(Pattern.quote(juste),
                Matcher.quoteReplacement(fautif)), message);
    }

    /** E9. */
    @ParameterizedTest
    @CsvSource({"associer, 2", "associer, 4", "associer, 6", "memory, 2"})
    void leNombreDePlateauxDUnePartieEstBorne(String mecanique, int manches) {
        var catalogue = CATALOGUE.replace("mecanique: choix", "mecanique: " + mecanique)
                .replace("nombreDeManches: 10", "nombreDeManches: " + manches);
        refuse(catalogue, mecanique.equals("memory") ? memory("CP", 4) : CATEGORIES, "plateau");
    }

    @Test
    void unPaquetNeSertPasAUneMecaniqueQuiNeSaitPasLeJouer() {
        refuse(CATALOGUE_MEMORY, CATEGORIES, "ne sait pas jouer");
        refuse(CATALOGUE_ASSOCIER, memory("CP", 4), "ne sait pas jouer");
    }

    private static String entete(String type, String niveau) {
        return """
                schema: 1
                id: fictif
                type: %s
                descripteur: { matiere: "m", niveau: "%s", domaine: "d", competence: "c" }
                lignesDeReferentiel: ["XXX-01"]
                plateaux:
                """.formatted(type, niveau);
    }

    /** Trois plateaux identiques, les éléments répartis à tour de rôle entre les catégories. */
    private static String classer(String niveau, int categories, int elements) {
        var plateau = new StringBuilder("  - indice: \"i\"\n    explication: \"e\"\n    categories:\n");
        for (int c = 0; c < categories; c++) {
            int rang = c;
            plateau.append("      - nom: \"c").append(c).append("\"\n        elements: [")
                    .append(IntStream.range(0, elements).filter(e -> e % categories == rang)
                            .mapToObj(e -> "\"e" + e + "\"").collect(Collectors.joining(", ")))
                    .append("]\n");
        }
        return entete("categories", niveau) + plateau.toString().repeat(3);
    }

    private static String relier(String niveau, int paires) {
        var plateau = new StringBuilder("  - indice: \"i\"\n    explication: \"e\"\n    paires:\n");
        for (int p = 0; p < paires; p++) {
            plateau.append("      - element: \"e").append(p).append("\"\n        cible: \"c").append(p)
                    .append("\"\n");
        }
        plateau.append("    cibleEnTrop: \"z\"\n");
        return entete("paires", niveau) + plateau.toString().repeat(3);
    }

    private static String memory(String niveau, int paires) {
        var plateau = new StringBuilder("  - paires:\n");
        for (int p = 0; p < paires; p++) {
            plateau.append("      - cartes: [\"a").append(p).append("\", \"b").append(p)
                    .append("\"]\n        lecture: \"l\"\n");
        }
        return entete("memory", niveau) + plateau;
    }

    private static void juger(String catalogue, String paquet, boolean accepte, String message) {
        if (accepte) {
            lire(catalogue, paquet);
        } else {
            refuse(catalogue, paquet, message);
        }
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
