package com.recreo.adapters.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.recreo.domain.mechanic.Illustration;
import com.recreo.domain.mechanic.QuestionAChoix;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;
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

    /** P0884 : un signe double ne passe pas seul à la ligne, et les mots ne changent pas. */
    @Test
    void lesSignesDoublesSontTenusParUneEspaceInsecable() {
        var paquet = PAQUET.replace("Un énoncé", "Le mot « chat » : lequel ?").replace("Un indice", "Pense : oui !");
        var question = (QuestionAChoix) lire(CATALOGUE, paquet).jeux().getFirst().paquet().source()
                .questions(new Random(1)).getFirst();

        assertEquals("Le mot «\u00a0chat\u00a0»\u00a0: lequel\u00a0?", question.enonce());
        assertEquals(Optional.of("Pense\u00a0: oui\u00a0!"), question.indice());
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
        "CP, 2, 4", "CP, 3, 6", "CM1, 2, 6", "CM1, 4, 8", "CM2, 2, 6", "CM2, 4, 8",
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
        "CM2, 1, 6, catégories", "CM2, 5, 6, catégories", "CM2, 2, 5, éléments à classer",
        "CM2, 2, 9, éléments à classer",
    })
    void unPlateauAClasserHorsBornesEstRefuse(String niveau, int categories, int elements, String message) {
        refuse(CATALOGUE_ASSOCIER, classer(niveau, categories, elements), message);
    }

    /** M2b. */
    @ParameterizedTest
    @CsvSource({"CP, 2, true", "CP, 4, true", "CP, 1, false", "CP, 5, false", "CM1, 6, true", "CM1, 7, false",
        "CM2, 6, true", "CM2, 7, false"})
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
        "CM1, 5, false", "CM1, 9, false", "CM2, 6, true", "CM2, 8, true", "CM2, 5, false", "CM2, 9, false"})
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

    /** M5a, l'élément en trop d'une phrase compris. */
    @ParameterizedTest
    @CsvSource({
        "rangement, CP, 3, 0, true", "rangement, CP, 5, 0, true", "rangement, CP, 2, 0, false",
        "rangement, CP, 6, 0, false", "rangement, CM1, 4, 0, true", "rangement, CM1, 6, 0, true",
        "rangement, CM1, 3, 0, false", "rangement, CM1, 7, 0, false", "phrase, CP, 3, 0, true",
        "phrase, CP, 5, 1, true", "phrase, CP, 2, 0, false", "phrase, CP, 6, 1, false", "phrase, CM1, 4, 0, true",
        "phrase, CM1, 6, 1, true", "phrase, CM1, 3, 0, false", "phrase, CM1, 7, 1, false",
        "rangement, CM2, 4, 0, true", "rangement, CM2, 6, 0, true", "rangement, CM2, 3, 0, false",
        "rangement, CM2, 7, 0, false", "phrase, CM2, 4, 0, true", "phrase, CM2, 6, 1, true",
        "phrase, CM2, 3, 0, false", "phrase, CM2, 7, 1, false",
    })
    void lesElementsDUneSuiteSontBornes(String type, String niveau, int aPlacer, int enTrop, boolean acceptes) {
        juger(catalogueDe("glisser-deposer"), suites(type, niveau, aPlacer, enTrop), acceptes,
                type.equals("phrase") ? "éléments d'une phrase" : "éléments à ranger");
    }

    /** M4a et M4e. */
    @ParameterizedTest
    @CsvSource({
        "CP, 2, 0, true, ''", "CP, 5, 0, true, ''", "CP, 4, 1, true, ''",
        "CP, 1, 0, false, toutes les tuiles sont identiques", "CP, 1, 1, false, tuiles à placer",
        "CP, 6, 0, false, tuiles du mot", "CP, 5, 1, false, tuiles du mot", "CP, 3, 2, false, tuiles en trop",
        "CM1, 3, 1, true, ''", "CM1, 8, 2, true, ''", "CM1, 2, 1, false, tuiles du mot",
        "CM1, 9, 1, false, tuiles du mot", "CM1, 4, 0, false, tuiles en trop", "CM1, 4, 3, false, tuiles en trop",
        "CM2, 3, 1, true, ''", "CM2, 8, 2, true, ''", "CM2, 2, 1, false, tuiles du mot",
        "CM2, 9, 1, false, tuiles du mot", "CM2, 4, 0, false, tuiles en trop", "CM2, 4, 3, false, tuiles en trop",
    })
    void lesTuilesDUnPuzzleSontBornees(String niveau, int aPlacer, int enTrop, boolean acceptees, String message) {
        juger(catalogueDe("puzzle"), suites("tuiles", niveau, aPlacer, enTrop), acceptees, message);
    }

    /** M5a : 3 éléments ou 6 à une phrase de CP, l'élément en trop est le seul. */
    @Test
    void unePhraseADeuxElementsEnTropEstRefusee() {
        refuse(catalogueDe("glisser-deposer"), suites("phrase", "CP", 3, 2), "élément en trop");
        refuse(catalogueDe("glisser-deposer"), suites("phrase", "CM2", 4, 2), "élément en trop");
    }

    @ParameterizedTest
    @CsvSource(quoteCharacter = '`', delimiter = '|', value = {
        "debut: \"d\"     | detail: \"d\"   | clé inconnue 'detail'",
        "debut: \"d\"     | indice: \"x\"   | duplicate key",
        "fin: \"f\"       | sens: \"f\"      | clé inconnue 'sens'",
        "indice: \"i\"    | explication: \"i\" | 'indice' est absent",
        "[\"a\", \"b\",   | [\"a\", \"a\",    | deux éléments sont identiques",
    })
    void unRangementFautifEstRefuse(String juste, String fautif, String message) {
        var paquet = suites("rangement", "CP", 3, 0).replace("    explication: \"e\"\n", "");
        refuse(catalogueDe("glisser-deposer"),
                paquet.replaceFirst(Pattern.quote(juste), Matcher.quoteReplacement(fautif)), message);
    }

    @Test
    void unRangementSansSesDeuxBoutsEstRefuse() {
        var juste = suites("rangement", "CP", 3, 0);
        refuse(catalogueDe("glisser-deposer"), remplacer(juste, "    fin: \"f\"\n", ""), "'fin' est absent");
        refuse(catalogueDe("glisser-deposer"), remplacer(juste, "  - debut: \"d\"\n    fin", "  - fin"),
                "'debut' est absent");
    }

    /** M5d, M5j et la tuile en trop qui ne serait pas fausse. */
    @Test
    void uneSuiteImpossibleAJugerEstRefusee() {
        var phrase = suites("phrase", "CP", 3, 1);
        var catalogue = catalogueDe("glisser-deposer");
        refuse(catalogue, remplacer(phrase, "[\"a\", \"b\", \"c\"]", "[\"a\", \"a\", \"a\"]"), "identiques");
        refuse(catalogue, remplacer(phrase, "[\"z0\"]", "[\"a\"]"), "une tuile en trop a le texte");
        lire(catalogue, remplacer(phrase, "[\"z0\"]", "[\"A\"]"));
        lire(catalogue, remplacer(phrase, "\"a\"", "\"" + "m".repeat(60) + "\""));
        refuse(catalogue, remplacer(phrase, "\"a\"", "\"" + "m".repeat(61) + "\""), "dépasse 60 caractères");
    }

    /** M4a, M4b et M4d. */
    @Test
    void unPuzzleQuiNeDonnePasLeMotOuLEcritEstRefuse() {
        var cp = suites("tuiles", "CP", 3, 0);
        var cm1 = suites("tuiles", "CM1", 3, 1);
        var catalogue = catalogueDe("puzzle");
        refuse(catalogue, remplacer(cp, "- texteAVoixHaute: \"v\"\n    ", "- "), "texteAVoixHaute");
        refuse(catalogue, remplacer(cm1, "enonce: \"Le mot.\"", "texteAVoixHaute: \"v\""), "par un énoncé");
        refuse(catalogue, remplacer(cm1, "Le mot.", "Un ÁBC ici."), "le mot abc est écrit");
        refuse(catalogue, remplacer(cm1, "indice: \"i\"", "indice: \"C'est abc.\""), "le mot abc est écrit");
        refuse(catalogue, remplacer(cm1, "indice: \"i\"",
                "illustration: \"x\"\n    illustrationTexteAlternatif: \"Un abc.\"\n    indice: \"i\""),
                "le mot abc est écrit");
        refuse(catalogue, remplacer(cm1, "indice: \"i\"", "indice: \"Le mot.\""), "l'indice répète l'énoncé");
        refuse(catalogue, remplacer(cp, "[\"a\", \"b\", \"c\"]", "[\"a\", \"a\", \"a\"]"),
                "toutes les tuiles sont identiques");
        refuse(catalogue, remplacer(suites("tuiles", "CM2", 3, 1), "enonce: \"Le mot.\"", "texteAVoixHaute: \"v\""),
                "par un énoncé");
        // Le mot entier : "abcd" n'écrit pas "abc".
        lire(catalogue, remplacer(cm1, "Le mot.", "Un abcd ici."));
    }

    /** E9. */
    @ParameterizedTest
    @CsvSource({"glisser-deposer, rangement", "puzzle, tuiles"})
    void leNombreDePlateauxDUneSuiteEstBorne(String mecanique, String type) {
        var paquet = suites(type, "CP", 3, 0);
        for (int manches : new int[] {2, 4}) {
            refuse(catalogueDe(mecanique).replace("nombreDeManches: 3", "nombreDeManches: " + manches), paquet,
                    "plateaux");
        }
    }

    /** M6a. */
    @ParameterizedTest
    @CsvSource(quoteCharacter = '`', delimiter = '|', value = {
        "Un énoncé", "Un __ énoncé", "Un ____ énoncé", "Un ___ énoncé ___", "Un ___ énoncé _",
    })
    void unTexteATrouSansSonTrouUniqueEstRefuse(String enonce) {
        var catalogue = CATALOGUE.replace("mecanique: choix", "mecanique: texte-a-trou");
        lire(catalogue, remplacer(PAQUET, "Un énoncé", "Un ___ énoncé"));
        refuse(catalogue, remplacer(PAQUET, "Un énoncé", enonce), "un seul trou");
    }

    @Test
    void unTexteATrouNAPasDePropositionsEnImages() {
        var images = remplacer(remplacer(PAQUET, "Un énoncé", "Un ___ énoncé"), "bonneReponse: \"a\"",
                "bonneReponse: \"oeuvre-a\"").replace("[\"b\", \"c\"]", "[\"oeuvre-b\", \"oeuvre-c\"]");
        refuse(CATALOGUE.replace("mecanique: choix", "mecanique: texte-a-trou"), images, "un seul trou");
    }

    private static String catalogueDe(String mecanique) {
        return CATALOGUE.replace("mecanique: choix", "mecanique: " + mecanique)
                .replace("nombreDeManches: 10", "nombreDeManches: 3");
    }

    /** Trois plateaux identiques. Le mot d'un puzzle à 3 tuiles est "abc". */
    private static String suites(String type, String niveau, int aPlacer, int enTrop) {
        var elements = liste(IntStream.range(0, aPlacer).mapToObj(i -> String.valueOf((char) ('a' + i))));
        var cles = switch (type) {
            case "rangement" -> "  - debut: \"d\"\n    fin: \"f\"\n    elements: " + elements;
            case "phrase" -> "  - elements: " + elements;
            default -> (niveau.equals("CP") ? "  - texteAVoixHaute: \"v\"" : "  - enonce: \"Le mot.\"")
                    + "\n    tuiles: " + elements;
        };
        var trop = enTrop == 0 ? "" : "    enTrop: " + liste(IntStream.range(0, enTrop).mapToObj(i -> "z" + i)) + "\n";
        var plateau = cles + "\n" + trop + "    indice: \"i\"\n    explication: \"e\"\n";
        return entete(type, niveau) + plateau.repeat(3);
    }

    private static String liste(Stream<String> textes) {
        return textes.map(texte -> "\"" + texte + "\"").collect(Collectors.joining(", ", "[", "]"));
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

    /** Des collections {@code nombre:distracteur:distracteur}, au paquet fictif. */
    private static String collections(String niveau, String... collections) {
        var lues = new StringBuilder("collections:\n");
        for (var collection : collections) {
            var parts = collection.split(":");
            lues.append("  - nombre: \"").append(parts[0]).append("\"\n    distracteurs: [\"").append(parts[1])
                    .append("\", \"").append(parts[2]).append("\"]\n    indice: \"Par dix.\"\n");
        }
        var entete = "schema: 1\nid: fictif\ntype: collections\ndescripteur: { matiere: \"m\", niveau: \"" + niveau
                + "\", domaine: \"d\", competence: \"c\" }\nlignesDeReferentiel: [\"XXX-CP-01\"]\n";
        return entete + lues;
    }

    private static String catalogueDeCollections(int manches) {
        return CATALOGUE.replace("mecanique: choix", "mecanique: denombrer")
                .replace("nombreDeManches: 10", "nombreDeManches: " + manches);
    }

    /** M11a et M11h, à la valeur limite acceptée et à la suivante refusée. */
    @ParameterizedTest
    @CsvSource(delimiter = '|', value = {
        "CP  | 61:62:51 21:22:12 23:22:13                   | true  | ''",
        "CP  | 79:78:69 61:62:16 37:36:27 23:32:13          | true  | ''",
        "CP  | 61:62:51 21:22:12 20:21:10                   | false | 21 à 79",
        "CP  | 80:81:70 21:22:12 23:22:13                   | false | 21 à 79",
        "CP  | 61:62:60 21:22:12 23:22:13                   | false | même erreur",
        "CP  | 61:62:51 21:22:12 23:25:13                   | false | aucune erreur",
        "CP  | 61:62:51 30:31:3 23:32:13                    | false | aucune erreur",
        "CP  | 61:62:51 33:23:43 23:32:13                   | false | aucune erreur",
        "CP  | 61:62:51 21:22:12                            | false | collections : 2",
        "CP  | 61:62:51 21:22:12 23:22:13 24:25:14 25:26:15 | false | collections : 5",
        "CP  | 60:61:50 21:22:12 23:22:13                   | false | au-delà de 60",
        "CP  | 61:62:51 62:63:26 21:22:12                   | true  | ''",
        "CP  | 61:62:51 62:63:26 63:64:36                   | false | au-delà de 60",
        "CP  | 79:78:69 70:71:60 30:31:20 21:22:12          | true  | ''",
        "CP  | 79:78:69 70:71:60 30:31:20 22:23:12          | false | objets en tout",
        "CP  | 61:62:51 21:22:11 23:22:13                   | false | au moins une fois",
        "CM1 | 61:62:51 21:22:12 23:22:13                   | false | qu'au CP",
        "CM2 | 61:62:51 21:22:12 23:22:13                   | false | qu'au CP",
    })
    void lesCollectionsSontBornees(String niveau, String lues, boolean acceptees, String message) {
        var collections = lues.trim().split(" ");
        juger(catalogueDeCollections(collections.length), collections(niveau, collections), acceptees, message);
    }

    @Test
    void uneCollectionFautiveEstRefusee() {
        var juste = collections("CP", "61:62:51", "21:22:12", "23:22:13");
        var catalogue = catalogueDeCollections(3);
        refuse(catalogue, remplacer(juste, "\"Par dix.\"", "\"Compte par 10.\""), "aucun chiffre");
        refuse(catalogue, remplacer(juste, "    indice: \"Par dix.\"\n", ""), "'indice' est absent");
        refuse(catalogue, remplacer(juste, "indice:", "explication:"), "clé inconnue 'explication'");
        refuse(catalogue, remplacer(juste, "\"61\"", "\"61 objets\""), "un nombre est attendu");
        refuse(catalogue, remplacer(juste, "[\"62\", \"51\"]", "[\"62\"]"), "deux distracteurs");
        refuse(catalogueDeCollections(2), juste, "toutes les collections");
        refuse(catalogueDeCollections(4), juste, "toutes les collections");
    }

    static final String CATALOGUE_DROITE = CATALOGUE.replace("mecanique: choix", "mecanique: droite-graduee")
            .replace("nombreDeManches: 10", "nombreDeManches: 7");

    /** Des droites écrites « repère repère|pas|nombre nombre », « _ » pour l'espace des milliers. */
    private static String droites(String niveau, String... droites) {
        var paquet = new StringBuilder("""
                schema: 1
                id: fictif
                type: droite
                descripteur: { matiere: "Une matière", niveau: "%s", domaine: "Un domaine", competence: "Une compétence" }
                lignesDeReferentiel: ["XXX-CP-01"]
                droites:
                """.formatted(niveau));
        for (var droite : droites) {
            var parties = droite.split("\\|");
            paquet.append("  - reperes: ").append(liste(parties[0])).append("\n")
                    .append("    pas: \"").append(parties[1]).append("\"\n    nombres:\n");
            for (var nombre : parties[2].split(" ")) {
                paquet.append("      - nombre: \"").append(nombre.replace('_', ' ')).append("\"\n");
            }
        }
        return paquet.toString();
    }

    private static String liste(String nombres) {
        return Stream.of(nombres.split(" ")).map(nombre -> "\"" + nombre.replace('_', ' ') + "\"")
                .collect(Collectors.joining(", ", "[", "]"));
    }

    @ParameterizedTest
    @CsvSource(delimiter = ';', value = {
        "CP  ; 0 10|1|1 2 3 4 5 6 7                               ; ''",
        "CP  ; 10 15 20|1|11 12 13 14 16 17 18                    ; ''",
        "CP  ; 0 100|10|10 20 30 40 50 60 70                      ; ''",
        "CP  ; 0 10|1|1 2 3 4 5 6                                 ; il en faut 7",
        "CP  ; 0 10|2|2 4 6 8+10 20|1|11 12 13                    ; au CP, la droite",
        "CP  ; 0 5|1|1 2 3 4+10 20|1|11 12 13                     ; au CP, la droite",
        "CM1 ; 100 200|10|110 120 130 140 150 160 170             ; ''",
        "CM1 ; 1_000_000 2_000_000|100000|1_100_000 1_200_000 1_300_000 1_400_000 1_500_000 1_600_000 1_700_000 ; ''",
        "CM1 ; 0 1|0,1|0,1 0,2 0,3 0,4 0,5 0,6 0,7                ; ''",
        "CM1 ; 0 1|0,2|0,2 0,4+100 200|10|110 120 130 140 150     ; au CM1, le pas",
        "CM1 ; 0 0,1|0,01|0,01 0,02 0,03 0,04 0,05 0,06 0,07      ; au CM1, le pas",
        "CM1 ; 0 11|1|1 2 3 4 5 6 7                               ; plus de 11 graduations",
        "CM1 ; 0|1|1                                              ; deux ou trois repères",
        "CM1 ; 0 2 4 10|1|1                                       ; deux ou trois repères",
        "CM1 ; 10 0|1|1                                           ; doivent croître",
        "CM1 ; 0 2,5 10|1|1                                       ; un repère n'est pas",
        "CM1 ; 0 10|0|1                                           ; le pas est nul",
        "CM1 ; 0 10|un|1                                          ; n'est pas un nombre",
        "CM1 ; 0 10|1|1,5                                         ; n'est pas sur une graduation",
        "CM1 ; 0 10|1|11                                          ; n'est pas sur une graduation",
        "CM1 ; 0 5 10|1|5                                         ; c'est un repère",
        "CM1 ; 0 10|1|1 2 3 4 5 6 7 7                             ; même valeur sur une même droite",
        "CM1 ; 0 10|1|1 2 3 4+0 10|1|4 5 6 7                      ; même valeur sur une même droite",
        "CM1 ; 0 1|1/4|1/4 1/2 3/4+0 1|1/10|1/5 3/5 4/5 9/10      ; ''",
        "CM1 ; 0 1|1/4|1/4 1/2 3/4+0 1|1/2|2/4+0 1|1/10|1/10 3/10 7/10 1/5 ; ''",
        "CM1 ; 0 1|1/4|1/4 1/2 3/4+0 1|1/2|2/4+0 1|1/10|1/5 3/5  ; il en faut 7",
        "CM1 ; 0 1|1/10|1/10 3/10 7/10 9/10 1/5 2/5 3/5           ; au moins 3 dénominateurs",
        "CM1 ; 0 1|1/10|1/10 3/10 7/10 9/10 6/10 1/5 1/2          ; un tiers",
        "CM1 ; 0 2|1/4|1/4 1/2 3/4+0 1|1/10|1/5 3/5 4/5 9/10      ; va de 0 à 1",
        "CM1 ; 0 1|1/4|1/4 1/2 3/4+0 1|0,1|0,1 1/5 3/5 4/5        ; que des fractions",
        "CM2 ; 0 10|1|1 2 3 4 5 6 7                                 ; ''",
        "CM2 ; 0 10|1|1 2 3 4 5 6                                   ; il en faut 7",
        "CM2 ; 0 1|0,1|0,1 0,2 0,3 0,4 0,5 0,6 0,7                  ; ''",
        "CM2 ; 0 1|0,2|0,2 0,4+100 200|10|110 120 130 140 150       ; au CM2, le pas",
        "CM2 ; 0 11|1|1 2 3 4 5 6 7                                 ; plus de 11 graduations",
        "CM2 ; 0|1|1                                                ; deux ou trois repères",
        "CM2 ; 0 1|1/4|1/4 1/2 3/4+0 1|1/10|1/5 3/5 4/5 9/10        ; un nombre supérieur à 1",
        "CM2 ; 0 1|1/10|1/10 3/10 7/10 9/10 1/5 2/5 3/5             ; au moins 3 dénominateurs",
        "CM2 ; 0 1|1/10|1/10 3/10 7/10 9/10 6/10 1/5 1/2            ; un tiers",
        "CM2 ; 0 2|1/4|1/4 1/2 3/4+0 1|1/10|1/5 3/5 4/5 9/10        ; un nombre supérieur à 1",
    })
    void lesDroitesSontBornees(String niveau, String lues, String message) {
        juger(CATALOGUE_DROITE, droites(niveau, lues.split("\\+")), message.isEmpty(), message);
    }

    /** Trois droites en fractions qui tiennent DC5 et DC6, avec de la marge pour une question de plus. */
    private static final String FRACTIONS = "0 2|1/4|1/4 1/2 3/4 3/2 7/4+0 1|1/10|1/5 3/5+0 3|1/3|2/3 4/3";

    /** Sept millièmes, qui suffisent seuls à un paquet. */
    private static final String MILLIEMES = "12,34 12,35|0,001|12,341 12,342 12,343 12,344 12,345 12,346 12,348";

    /** DC1 à DC8 (ADR-0018) : la droite limite acceptée, puis la première refusée. « F » et « M » la complètent. */
    @ParameterizedTest
    @CsvSource(delimiter = ';', value = {
        "0 900_000_000|100000000|700_000_000 100_000_000 200_000_000 300_000_000 400_000_000 500_000_000 600_000_000 ; ''",
        "0 10|1|12/4 1 2 4 5 6 7      ; au CM2, avec un pas entier",
        "0 10|1|1,0 2 3 4 5 6 7       ; au CM2, avec un pas entier",
        "0 20/2|1|1 2 3 4 5 6 7       ; au CM2, avec un pas entier",
        "F+0 2|1/5|8/5                ; ''",
        "F+0 2|2/5|8/5                ; au CM2, le pas en fraction",
        "F+0 2|2/10|8/5               ; au CM2, le pas en fraction",
        "F+0 10|1/1|3/1               ; au CM2, le pas en fraction",
        "F+0 9|12/4|3/1               ; au CM2, le pas en fraction",
        "F+0 5|1/2|7/2                ; ''",
        "F+1 3|1/5|8/5                ; au CM2, une droite en fractions",
        "F+0 3/2|1/4|5/4              ; au CM2, une droite en fractions",
        "F+0 2|1/2|3/2                ; ''",
        "F+0 2|1/2|1,5                ; au CM2, sur une droite en fractions",
        "M+12,34 12,35|0,001|12,347   ; ''",
        "M+12,34 12,341|0,0001|12,3407 ; au CM2, le pas à virgule",
        "M+0 0,2|0,02|0,06            ; au CM2, le pas à virgule",
        "0 1|0,10|0,1 0,2 0,3 0,4 0,5 0,6 0,7 ; ''",
        "M+0,3 0,4|0,01|37/100 0,32   ; ''",
        "M+0,2 0,3|0,01|1/4           ; au CM2, avec un pas à virgule",
        "M+3/10 4/10|0,01|0,37        ; au CM2, avec un pas à virgule",
        // DC5 : 3 nombres supérieurs à 1 sur 9, puis sur 10. Les fractions sur un pas à virgule ne comptent pas.
        "F                            ; ''",
        "0 2|1/4|1/4 1/2 3/4 3/2 7/4+0 1|1/10|1/5 3/5 9/10+0 3|1/3|2/3 4/3 ; au CM2, sur les droites en fractions, un tiers",
        "F+0 1|0,1|1/10 9/10          ; ''",
        // DC6 : le tiers, les 3 dénominateurs, puis P1491.
        "0 2|1/4|1/4 3/4 5/4 7/4 3/2+0 2|1/3|1/3 4/3+0 1|1/10|1/5 3/5 ; ''",
        "0 2|1/4|1/4 3/4 5/4 7/4 3/2+0 2|1/3|1/3 2/3 4/3+0 1|1/10|1/5 3/5 ; au CM2, dans un tiers",
        "0 2|1/4|1/4 1/2 3/4 5/4 3/2 7/4+0 5|1/2|10/4 7/2+0 3|1/3|4/3 ; ''",
        "0 2|1/4|1/4 1/2 3/4 5/4 3/2 7/4+0 5|1/2|10/4 7/2 ; au CM2, il faut au moins 3 dénominateurs",
        "0 2|1/4|1/4 1/2 3/4 5/4 3/2 7/4+0 5|1/2|10/4 7/2+0 1|0,1|1/10 ; au CM2, il faut au moins 3 dénominateurs",
        "0 2|1/4|1/4 3/4 5/4 7/4+0 2|1/3|2/3 4/3+0 2|1/5|3/5 7/5 ; au CM2, dans un tiers",
    })
    void lesDroitesDuCm2SontBornees(String lues, String message) {
        var droites = Stream.of(lues.split("\\+"))
                .map(droite -> switch (droite.strip()) {
                    case "F" -> FRACTIONS;
                    case "M" -> MILLIEMES;
                    default -> droite;
                })
                .flatMap(droite -> Stream.of(droite.split("\\+")))
                .toArray(String[]::new);
        juger(CATALOGUE_DROITE, droites("CM2", droites), message.isEmpty(), message);
    }

    @Test
    void uneDroiteFautiveEstRefusee() {
        var juste = droites("CM1", "0 10|1|1 2 3 4 5 6 7");
        lire(CATALOGUE_DROITE, juste);
        refuse(CATALOGUE_DROITE, remplacer(juste, "    pas: \"1\"\n", "    pas: \"1\"\n    indice: \"x\"\n"),
                "clé inconnue 'indice'");
        refuse(CATALOGUE_DROITE.replace("nombreDeManches: 7", "nombreDeManches: 8"), juste,
                "7 valeurs différentes à placer");
        refuse(CATALOGUE, juste, "ne sait pas jouer");
    }

    static final String MOT_IMAGE = """
            schema: 1
            id: fictif
            type: mot-image
            descripteur: { matiere: "Une matière", niveau: "CP", domaine: "Un domaine", competence: "Une compétence" }
            lignesDeReferentiel: ["XXX-CP-01"]
            items:
              - mot: "salade"
                image: "dessin-a"
                texteAlternatif: "Des feuilles vertes dans un bol."
                distracteurs:
                  - nom: "sandale"
                    image: "dessin-b"
                    texteAlternatif: "Une chaussure ouverte."
                  - nom: "balai"
                    image: "dessin-c"
                    texteAlternatif: "Un outil pour nettoyer le sol."
                indice: "sa - la - de"
                explication: "Le mot est salade."
            """;

    @Test
    void unMotEnImageDonneUneQuestionAChoixSansLesNoms() {
        var question = (QuestionAChoix) lire(CATALOGUE, MOT_IMAGE).jeux().getFirst().paquet().source()
                .questions(new Random(1)).getFirst();

        assertEquals("salade", question.enonce());
        assertEquals("dessin-a", question.bonneReponse());
        assertEquals(question.propositions(), question.images().stream().map(Illustration::id).toList());
        assertEquals(Optional.empty(), question.reponseAPlacer());
        assertEquals(Optional.empty(), question.texteAVoixHaute());
        assertEquals(2, question.erreursAvantRevelation());
        assertFalse(question.toString().contains("sandale"));
    }

    @ParameterizedTest
    @CsvSource(quoteCharacter = '`', delimiter = '|', value = {
        "mot: \"salade\"          | mot: \"Salade\"                 | A1",
        "nom: \"balai\"            | nom: \"Sandale\"                | deux noms identiques",
        "nom: \"balai\"            | nom: \"Salade\"                 | deux noms identiques",
        "nom: \"balai\"            | nom: \"vélo\"                   | n'est pas proche",
        "nom: \"sandale\"         | nom: \"malade\"                 | A5",
        "\"sa - la - de\"         | \"Pas une Sandale.\"            | A8",
        "Une chaussure ouverte.   | Une sandale ouverte.           | le texte alternatif nomme",
        "Une chaussure ouverte.   | Une SALADE.                    | le texte alternatif nomme",
        "image: \"dessin-c\"      | image: \"dessin-b\"             | deux images identiques",
        "Un outil pour nettoyer le sol. | Une chaussure ouverte.         | deux textes alternatifs identiques",
        "image: \"dessin-c\"      | image: \"oeuvre-x\"             | reproduction du registre",
        "image: \"dessin-c\"      | image: \"un-balai\"             | contient le nom 'balai'",
        "indice: \"sa - la - de\" | texteAVoixHaute: \"salade\"     | clé inconnue 'texteAVoixHaute'",
        "indice: \"sa - la - de\" | explication: \"x\"              | duplicate key",
        "explication: \"Le mot est salade.\" | ``                   | 'explication' est absent",
        "indice: \"sa - la - de\" | ``                              | 'indice' est absent",
    })
    void unMotEnImageFautifEstRefuse(String juste, String fautif, String message) {
        refuse(CATALOGUE, remplacer(MOT_IMAGE, juste, fautif), message);
    }

    @Test
    void lesImagesSontAuNombreDeTroisOuQuatre() {
        var troisieme = """
                      - nom: "%s"
                        image: "dessin-%s"
                        texteAlternatif: "Dessin %s."
                """;
        var quatre = remplacer(MOT_IMAGE, "    indice:",
                troisieme.formatted("sapin", "d", "d") + "    indice:");
        lire(CATALOGUE, quatre);
        refuse(CATALOGUE, remplacer(quatre, "    indice:",
                troisieme.formatted("savon", "e", "e") + "    indice:"), "3 ou 4 images");
        var deux = MOT_IMAGE.replaceFirst("(?s)      - nom: \"balai\".*?(?=    indice:)", "");
        refuse(CATALOGUE, deux, "3 ou 4 images");
    }

    /** A2 : la même longueur à une lettre près suffit, sans deux lettres de suite en commun. */
    @Test
    void unNomALaLettrePresEstProche() {
        var paquet = MOT_IMAGE.replace("salade", "roi").replace("sa - la - de", "r - oi")
                .replace("sandale", "rat").replace("balai", "rui");
        refuse(CATALOGUE, paquet, "'rat' n'est pas proche");
        lire(CATALOGUE, paquet.replace("nom: \"rat\"", "nom: \"rai\""));
    }

    private static final String ANGLAIS = """
            supportAnglais:
                  texte: "The dog is in the house."
                  traductions:
                    - { mot: "in", traduction: "dans" }
                indice:""";

    @Test
    void unSupportAnglaisArriveJusquALaQuestion() {
        var question = (QuestionAChoix) lire(CATALOGUE, remplacer(PAQUET, "indice:", ANGLAIS)).jeux().getFirst()
                .paquet().source().questions(new Random(1)).getFirst();

        var support = question.supportAnglais().orElseThrow();
        assertEquals("The dog is in the house.", support.texte());
        assertEquals("dans", support.traductions().getFirst().traduction());
    }

    @ParameterizedTest
    @CsvSource(quoteCharacter = '`', delimiter = '|', value = {
        "indice:             | texteSupport: \"x\"\\n    indice: | M8f",
        "mot: \"in\"         | mot: \"cat\"                    | le mot 'cat' n'est pas dans le texte",
        "mot: \"in\"         | mot: \"hous\"                   | le mot 'hous' n'est pas dans le texte",
        "traduction: \"dans\" | traduction: \"Á\"              | donne la bonne réponse",
        "mot: \"in\"         | mot: \"A\"                      | le mot 'A' n'est pas dans le texte",
        "traductions:        | traduction:                     | clé inconnue 'traduction'",
    })
    void unSupportAnglaisFautifEstRefuse(String juste, String fautif, String message) {
        var paquet = remplacer(PAQUET, "indice:", ANGLAIS);
        refuse(CATALOGUE, remplacer(paquet, juste, fautif.replace("\\n", "\n")), message);
    }

    /** AN2 : 5 mots traduits au plus, et aucun deux fois. */
    @Test
    void lesTraductionsSontBorneesEtSansDoublon() {
        var texte = remplacer(remplacer(PAQUET, "indice:", ANGLAIS), "The dog is in the house.",
                "The dog is in the house now.");
        var ligne = "- { mot: \"in\", traduction: \"dans\" }";
        var cinq = ligne;
        for (var mot : List.of("The", "dog", "is", "house")) {
            cinq += "\n        - { mot: \"" + mot + "\", traduction: \"x\" }";
        }
        lire(CATALOGUE, remplacer(texte, ligne, cinq));
        refuse(CATALOGUE, remplacer(texte, ligne, cinq + "\n        - { mot: \"now\", traduction: \"x\" }"),
                "5 mots traduits au plus");
        refuse(CATALOGUE, remplacer(texte, ligne, ligne + "\n        - { mot: \"IN\", traduction: \"x\" }"),
                "traduit deux fois");
    }

    /** NV4 : le refus d'un paquet du CM2 nomme le CM2. */
    @Test
    void unRefusDeBornesDeDroitesOuDeDenombrementNommeLeNiveau() {
        refuse(CATALOGUE_ASSOCIER, classer("CM2", 5, 6), "au CM2, catégories");
        refuse(CATALOGUE_ASSOCIER, classer("CM2", 2, 9), "au CM2, éléments à classer");
        refuse(CATALOGUE_ASSOCIER, relier("CM2", 7), "au CM2, paires à relier");
        refuse(CATALOGUE_MEMORY, memory("CM2", 9), "au CM2, paires d'un memory");
        refuse(catalogueDe("glisser-deposer"), suites("rangement", "CM2", 7, 0), "au CM2, éléments à ranger");
        refuse(catalogueDe("glisser-deposer"), suites("phrase", "CM2", 7, 1), "au CM2, éléments d'une phrase");
        refuse(catalogueDe("glisser-deposer"), suites("phrase", "CM2", 4, 2), "au CM2, élément en trop");
        refuse(catalogueDe("puzzle"), suites("tuiles", "CM2", 9, 1), "au CM2, tuiles du mot");
        refuse(CATALOGUE_DROITE, droites("CM2", "0 2|1/4|1/4 1/2 3/4", "0 1|1/10|1/5 3/5 4/5 9/10"),
                "au CM2, sur les droites en fractions");
        refuse(CATALOGUE_DROITE, droites("CM2", "0 1|1/10|1/10 3/10 7/10 9/10 1/5 2/5 3/5"),
                "au CM2, il faut au moins 3 dénominateurs");
        refuse(CATALOGUE_DROITE, droites("CM2", "0 1|1/10|1/10 3/10 7/10 9/10 6/10 1/5 1/2"),
                "au CM2, dans un tiers");
        refuse(catalogueDeCollections(3), collections("CM2", "61:62:51", "21:22:12", "23:22:13"),
                "au CM2, on ne dénombre qu'au CP");
        refuse(CATALOGUE_DROITE, droites("CM2", "0 10|1|1 2 3 4 5 6"), "au CM2, valeurs différentes à placer");
        refuse(CATALOGUE_DROITE, droites("CM2", "0 10|1|1 2 3 4 5 6 7 7"), "au CM2, deux nombres de même valeur");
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
