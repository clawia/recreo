package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.recreo.adapters.content.MatieresYaml;
import com.recreo.application.Matiere;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

/** D1 : le texte est à l'encre, sur un fond déclaré ; les bordures et repères atteignent 3. */
class ContrasteTest {

    /** Les teintes des matières : un fond et un contour par segment de matieres.yaml. */
    static final List<String> TEINTES = MatieresYaml.lire().stream().map(Matiere::segment).toList();

    static final List<String> FONDS = Stream.concat(Stream.of("creme", "carte", "corail", "vitre", "designe", "bleu",
            "vert", "orange", "jaune", "paille", "juste-fond", "faux-fond", "revele-fond", "essaye-fond"),
            TEINTES.stream().map(segment -> "fond-" + segment)).toList();

    static final List<String> REPERES = Stream.concat(
            Stream.of("rouge-fonce", "bleu-fonce", "vert-fonce", "orange-fonce", "gris"),
            TEINTES.stream().map(segment -> "contour-" + segment)).toList();

    static String regles;
    static final Map<String, String> COULEURS = new HashMap<>();

    @BeforeAll
    static void lireLaFeuille() throws IOException {
        try (var css = ContrasteTest.class.getResourceAsStream("/static/css/recreo.css")) {
            var texte = new String(css.readAllBytes(), StandardCharsets.UTF_8).replaceAll("(?s)/\\*.*?\\*/", "");
            var racine = Pattern.compile("(?s):root\\s*\\{(.*?)\\}").matcher(texte);
            assertTrue(racine.find());
            var variables = Pattern.compile("--([\\w-]+):\\s*(#[0-9a-f]{6})").matcher(racine.group(1));
            while (variables.find()) {
                COULEURS.put(variables.group(1), variables.group(2));
            }
            regles = texte.replace(racine.group(), "");
        }
    }

    static List<String> fonds() {
        return FONDS;
    }

    static List<String> reperes() {
        return REPERES;
    }

    @ParameterizedTest
    @MethodSource("fonds")
    void lEncreSeLitSurLeFond(String fond) {
        assertTrue(contraste("encre", fond) >= 4.5, () -> fond + " : " + contraste("encre", fond));
    }

    @ParameterizedTest
    @MethodSource("reperes")
    void leRepereSeVoitSurLaPageEtSurLaCarte(String repere) {
        assertTrue(contraste(repere, "carte") >= 3 && contraste(repere, "creme") >= 3, repere);
    }

    static List<String> teintes() {
        return TEINTES;
    }

    @ParameterizedTest
    @MethodSource("teintes")
    void chaqueMatiereDeclareeASaClasse(String segment) {
        assertTrue(regles.contains(".matiere--" + segment + " { --fond: var(--fond-" + segment
                + "); --contour: var(--contour-" + segment + "); }"), segment);
    }

    @Test
    void chaqueCouleurDeclareeEstControlee() {
        var controlees = new HashSet<>(FONDS);
        controlees.addAll(REPERES);
        controlees.add("encre");
        assertEquals(controlees, COULEURS.keySet());
    }

    @Test
    void lesReglesNEmploientQueLesCouleursDeclarees() {
        var declarations = Pattern.compile("(?<![\\w-])(color|background[\\w-]*|border[\\w-]*|outline[\\w-]*"
                + "|fill|stroke|box-shadow|text-decoration)\\s*:\\s*([^;}]+)").matcher(regles);
        var lues = 0;
        while (declarations.find()) {
            lues++;
            var reste = declarations.group(2)
                    .replaceAll("var\\(--[\\w-]+\\)", "")
                    .replaceAll("linear-gradient|\\b(solid|dashed|double|none|transparent|underline|collapse"
                            + "|round|inherit)\\b|-?[\\d.]+(px|%)?|[(),\\s]", "");
            assertEquals("", reste, declarations.group());
        }
        assertTrue(lues > 30, "declarations lues : " + lues);
    }

    @Test
    void leTexteEstALEncreEtRienNEstEstompe() {
        var textes = Pattern.compile("(?<![\\w-])color\\s*:\\s*([^;}]+)").matcher(regles);
        while (textes.find()) {
            assertEquals("var(--encre)", textes.group(1).trim());
        }
        assertTrue(!regles.contains("opacity") && !regles.contains("filter"), "aucune opacite");
    }

    static double contraste(String a, String b) {
        var claire = Math.max(luminance(a), luminance(b));
        var sombre = Math.min(luminance(a), luminance(b));
        return (claire + 0.05) / (sombre + 0.05);
    }

    private static double luminance(String variable) {
        var rgb = Integer.parseInt(COULEURS.get(variable).substring(1), 16);
        return 0.2126 * canal(rgb >> 16) + 0.7152 * canal(rgb >> 8) + 0.0722 * canal(rgb);
    }

    private static double canal(int valeur) {
        var c = (valeur & 0xff) / 255.0;
        return c <= 0.04045 ? c / 12.92 : Math.pow((c + 0.055) / 1.055, 2.4);
    }
}
