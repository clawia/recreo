package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.yaml.snakeyaml.Yaml;

/** Chaque reproduction servie porte la preuve de l'oeuvre et celle de sa photographie (P0302). */
class ReproductionsLibresTest {

    private static final Path REGISTRE = Path.of("../squad/corpus/oeuvres-domaine-public.yaml");
    private static final Path REPRODUCTIONS = Path.of("../adapters/adapter-web/src/main/resources/static/oeuvres");

    /** Avant cette année, l'oeuvre est libre sans calcul de durée. */
    private static final int PIVOT = 1900;

    private static final String REGISTRE_JUSTE = """
            oeuvres:
              - identifiant: oeuvre-signee
                titre: "Un titre"
                auteur: "Une autrice"
                anneeDeLOeuvre: 1850
                anneeDeMortDeLAuteur: 1880
                lieuDeConservation: "Un musée"
                identifiantDObjet: "1.2"
                urlDeLaSource: "https://exemple.org/1"
                licenceDeLaReproduction: CC0-1.0
              - identifiant: oeuvre-sans-nom
                titre: "Un autre titre"
                auteur: "anonyme"
                anneeDeLOeuvre: -1800
                lieuDeConservation: "Un musée"
                identifiantDObjet: "3"
                urlDeLaSource: "https://exemple.org/3"
                licenceDeLaReproduction: CC0-1.0
            """;

    private static final Set<String> FICHIERS_JUSTES = Set.of("oeuvre-signee.jpg", "oeuvre-sans-nom.jpg");

    @Test
    void lesReproductionsServiesSontLibres() throws IOException {
        Set<String> fichiers;
        try (var chemins = Files.list(REPRODUCTIONS)) {
            fichiers = chemins.map(chemin -> chemin.getFileName().toString()).collect(Collectors.toSet());
        }
        assertFalse(fichiers.isEmpty());
        assertEquals(List.of(), defauts(Files.readString(REGISTRE), fichiers));
    }

    @Test
    void leRegistreDeDepartEstJuste() {
        assertEquals(List.of(), defauts(REGISTRE_JUSTE, FICHIERS_JUSTES));
    }

    @ParameterizedTest
    @CsvSource(quoteCharacter = '`', delimiter = '|', value = {
        "anneeDeMortDeLAuteur: 1880      | anneeDeMortDeLAuteur: 1900 | oeuvre-signee : oeuvre non libre",
        "anneeDeMortDeLAuteur: 1880      | note: 1                    | oeuvre-signee : oeuvre non libre",
        "anneeDeLOeuvre: -1800           | anneeDeLOeuvre: 1950       | oeuvre-sans-nom : oeuvre non libre",
        "CC0-1.0                         | domaine public             | oeuvre-signee : licence",
        "urlDeLaSource: \"https://exemple.org/1\" | urlDeLaSource: \"\" | oeuvre-signee : urlDeLaSource absent",
        "identifiantDObjet: \"3\"         | note: 1                    | oeuvre-sans-nom : identifiantDObjet absent",
        "titre: \"Un titre\"              | note: 1                    | oeuvre-signee : titre absent",
        "identifiant: oeuvre-sans-nom    | identifiant: oeuvre-autre  | oeuvre-sans-nom.jpg : aucune entree",
        "identifiant: oeuvre-sans-nom    | identifiant: oeuvre-signee | oeuvre-signee : deux entrees",
    })
    void unePreuveFautiveEstRefusee(String juste, String fautif, String attendu) {
        assertTrue(REGISTRE_JUSTE.contains(juste), juste);
        var lus = defauts(REGISTRE_JUSTE.replace(juste, fautif), FICHIERS_JUSTES);
        assertTrue(lus.stream().anyMatch(defaut -> defaut.startsWith(attendu)), lus::toString);
    }

    @Test
    void uneImageSansEntreeEtUneEntreeSansImageSontRefusees() {
        var fichiers = Set.of("oeuvre-signee.jpg", "oeuvre-inconnue.jpg");
        assertEquals(List.of("oeuvre-inconnue.jpg : aucune entree", "oeuvre-sans-nom : aucun fichier"),
                defauts(REGISTRE_JUSTE, fichiers).stream().sorted().toList());
    }

    private static List<String> defauts(String registre, Set<String> fichiers) {
        Map<String, List<Map<String, Object>>> document = new Yaml().load(registre);
        var defauts = new ArrayList<String>();
        var attendus = new HashSet<String>();
        for (var oeuvre : document.get("oeuvres")) {
            var id = String.valueOf(oeuvre.get("identifiant"));
            if (!attendus.add(id + ".jpg")) {
                defauts.add(id + " : deux entrees");
            }
            for (var champ : List.of("titre", "auteur", "lieuDeConservation", "identifiantDObjet",
                    "urlDeLaSource")) {
                if (!(oeuvre.get(champ) instanceof String texte) || texte.isBlank()) {
                    defauts.add(id + " : " + champ + " absent");
                }
            }
            boolean anonyme = "anonyme".equals(oeuvre.get("auteur"));
            var annee = oeuvre.get(anonyme ? "anneeDeLOeuvre" : "anneeDeMortDeLAuteur");
            if (!(annee instanceof Integer valeur) || valeur >= PIVOT) {
                defauts.add(id + " : oeuvre non libre, ou annee absente");
            }
            if (!"CC0-1.0".equals(oeuvre.get("licenceDeLaReproduction"))) {
                defauts.add(id + " : licence de la reproduction autre que CC0-1.0");
            }
        }
        fichiers.stream().filter(fichier -> !attendus.contains(fichier))
                .forEach(fichier -> defauts.add(fichier + " : aucune entree"));
        attendus.stream().filter(fichier -> !fichiers.contains(fichier))
                .forEach(fichier -> defauts.add(fichier.replace(".jpg", "") + " : aucun fichier"));
        return defauts;
    }
}
