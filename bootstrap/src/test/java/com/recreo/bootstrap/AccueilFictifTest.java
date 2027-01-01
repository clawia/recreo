package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.recreo.adapters.content.CatalogueYaml;
import com.recreo.adapters.content.MatieresYaml;
import com.recreo.application.Catalogue;
import com.recreo.application.Rayons;
import com.recreo.domain.content.Niveau;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

/** A-4, avec le catalogue fictif : français et maths au CP, sciences au CM1 et au CM2. */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Import(AccueilFictifTest.Jeux.class)
class AccueilFictifTest {

    @TestConfiguration(proxyBeanMethods = false)
    static class Jeux {

        @Bean
        @Primary
        Catalogue catalogueDeLAccueil() {
            var jeux = new CatalogueYaml("/fictif").jeux();
            return () -> jeux;
        }
    }

    @LocalServerPort
    int port;

    @Test
    void uneMatiereSansJeuNEstPasAffichee() {
        try (var playwright = Playwright.create(); var navigateur = playwright.chromium().launch()) {
            var page = navigateur.newPage();
            assertEquals(List.of("Français", "Maths"), tuiles(page, "/classes/CP"));
            assertEquals(List.of("Sciences"), tuiles(page, "/classes/CM1"));
            page.navigate("http://localhost:" + port + "/matieres");
            assertEquals(List.of("Français", "Maths", "Sciences"), page.locator("summary .nom").allTextContents());
            page.navigate("http://localhost:" + port + "/jeux");
            assertEquals(List.of("Français", "Maths", "Sciences"), page.locator(".rayon h2").allTextContents());
        }
    }

    /** S5-5 : le CM2 vient après le CM1 dans le parcours par classe comme dans le parcours par matière. */
    @Test
    void leCm2VientApresLeCm1DansLesDeuxParcours() {
        try (var playwright = Playwright.create(); var navigateur = playwright.chromium().launch()) {
            var page = navigateur.newPage();
            assertEquals(List.of("CP", "CM1", "CM2"), tuiles(page, "/classes"));
            assertEquals(List.of("Sciences"), tuiles(page, "/classes/CM2"));
            page.navigate("http://localhost:" + port + "/matieres");
            assertEquals(List.of("CM1", "CM2"),
                    page.locator("details:has(> summary.matiere--sciences) h2").allTextContents());
        }
    }

    @Test
    void uneClasseSansJeuNEstPasAffichee() {
        var cp = new CatalogueYaml("/fictif").jeux().stream()
                .filter(jeu -> jeu.paquet().descripteur().niveau() == Niveau.CP)
                .toList();
        assertEquals(List.of(Niveau.CP), new Rayons(() -> cp, MatieresYaml.lire()).classes());
    }

    private List<String> tuiles(Page page, String adresse) {
        page.navigate("http://localhost:" + port + adresse);
        return page.locator(".tuile .nom").allTextContents();
    }
}
