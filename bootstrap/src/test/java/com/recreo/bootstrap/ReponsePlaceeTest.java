package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.ReducedMotion;
import com.recreo.application.Catalogue;
import com.recreo.domain.content.Descripteur;
import com.recreo.domain.content.ItemsEcrits;
import com.recreo.domain.content.Jeu;
import com.recreo.domain.content.Niveau;
import com.recreo.domain.content.Paquet;
import com.recreo.domain.mechanic.Mecanique;
import com.recreo.domain.mechanic.QuestionAChoix;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

/** P0303 et P1625 : un signe placé dans l'énoncé n'est pas souligné, sinon "&lt;" se lit "≤" et "-" se lit "=". */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Import(ReponsePlaceeTest.Jeux.class)
class ReponsePlaceeTest {

    private static final Map<String, String> REPONSES =
            Map.of("inferieur", "<", "superieur", ">", "egal", "=", "plus", "+", "moins", "-", "mot", "et");

    @TestConfiguration(proxyBeanMethods = false)
    static class Jeux {

        @Bean
        @Primary
        Catalogue catalogueDesSignes() {
            var jeux = REPONSES.entrySet().stream().map(entree -> jeu(entree.getKey(), entree.getValue())).toList();
            return () -> jeux;
        }

        private static Jeu jeu(String id, String bonne) {
            var item = new QuestionAChoix("item-0", "8 ___ 15", List.of(bonne, "a", "b"), List.of(), bonne,
                    Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(),
                    Optional.empty(), Optional.empty());
            var paquet = new Paquet(id, new Descripteur("m", Niveau.CP, "d", "c"), List.of(),
                    new ItemsEcrits(List.of(item)));
            return new Jeu(id, id, "Choisis.", Optional.empty(), Mecanique.CHOIX, paquet, 1);
        }
    }

    static Playwright playwright;
    static Browser navigateur;

    @LocalServerPort
    int port;

    @BeforeAll
    static void ouvrirLeNavigateur() {
        playwright = Playwright.create();
        navigateur = playwright.chromium().launch();
    }

    @AfterAll
    static void fermerLeNavigateur() {
        playwright.close();
    }

    @ParameterizedTest
    @CsvSource({"inferieur, none", "superieur, none", "egal, none", "plus, none", "moins, none", "mot, underline"})
    void leSoulignementDependDeLaReponseALaConfirmationEtALaRevelation(String jeu, String trait) {
        for (var reponses : List.of(List.of(REPONSES.get(jeu)), List.of("a", "b"))) {
            try (var page = navigateur.newPage(new Browser.NewPageOptions().setReducedMotion(ReducedMotion.REDUCE))) {
                page.navigate("http://localhost:" + port + "/jeux");
                page.locator("form[action$='/jeux/" + jeu + "'] button").click();
                reponses.forEach(reponse -> appuyer(page, reponse));
                var placee = page.locator(".reponse-placee");
                placee.waitFor();
                assertEquals(REPONSES.get(jeu), placee.textContent());
                assertEquals(trait, style(page, "textDecorationLine"));
                assertEquals("700", style(page, "fontWeight"));
                // --designe
                assertEquals(trait.equals("none") ? "rgb(255, 224, 102)" : "rgba(0, 0, 0, 0)",
                        style(page, "backgroundColor"));
            }
        }
    }

    private static void appuyer(Page page, String reponse) {
        page.locator("#ecran[data-pret]").waitFor();
        page.locator("button[value='" + reponse + "']").click();
        page.locator("#ecran[data-pret]").waitFor();
    }

    private static Object style(Page page, String propriete) {
        return page.locator(".reponse-placee").evaluate("(e, p) => getComputedStyle(e)[p]", propriete);
    }
}
