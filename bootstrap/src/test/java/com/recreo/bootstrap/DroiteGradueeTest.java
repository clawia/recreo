package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Locator;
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
import com.recreo.domain.mechanic.QuestionASituer;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

/** Les gestes d'ADR-0016, M7c à M7o, sur de vraies parties au doigt et au clavier. */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Import(DroiteGradueeTest.Jeux.class)
class DroiteGradueeTest {

    /** Une droite de 0 à 10 : le rang de la bonne graduation est le nombre. */
    @TestConfiguration(proxyBeanMethods = false)
    static class Jeux {

        @Bean
        @Primary
        Catalogue catalogueASituer() {
            var questions = IntStream.rangeClosed(1, 9)
                    .mapToObj(n -> new QuestionASituer("item-" + n, List.of("0", "10"), "1", String.valueOf(n),
                            Optional.empty()))
                    .toList();
            var paquet = new Paquet("droite", new Descripteur("m", Niveau.CP, "d", "c"), List.of(),
                    new ItemsEcrits(questions));
            var jeu = new Jeu("droite", "Droite", "Place le nombre.", Optional.empty(), Mecanique.DROITE_GRADUEE,
                    paquet, 2);
            return () -> List.of(jeu);
        }
    }

    static Playwright playwright;
    static Browser navigateur;

    @LocalServerPort
    int port;

    Page page;
    final List<String> envois = new ArrayList<>();

    @BeforeAll
    static void ouvrirLeNavigateur() {
        playwright = Playwright.create();
        navigateur = playwright.chromium().launch();
    }

    @AfterAll
    static void fermerLeNavigateur() {
        playwright.close();
    }

    @AfterEach
    void fermerLaPage() {
        page.context().close();
    }

    /** M7c et M7g : un appui pose le curseur sur la graduation la plus proche, un autre le corrige. */
    @Test
    void unAppuiPosePuisCorrigeLeCurseurSansRienCouter() {
        jouer();
        assertEquals(0, page.locator("input[type=radio]:checked").count());
        assertTrue(valider().isDisabled());
        assertTrue(fleche("Vers la gauche").isDisabled() && fleche("Vers la droite").isDisabled());
        assertTrue(page.getByText("Choisis un trait.").isVisible());
        assertEquals("Graduation 8 sur 11", radio(7).getAttribute("aria-label"));

        var colonne = colonne(7).boundingBox();
        double milieu = colonne.x + colonne.width / 2;
        page.touchscreen().tap(milieu + colonne.width / 2 - 2, colonne.y + 80);
        assertEquals(7, curseur());
        page.touchscreen().tap(milieu + colonne.width / 2 + 2, colonne.y + 10);
        assertEquals(8, curseur());

        assertTrue(valider().isEnabled());
        assertFalse(page.getByText("Choisis un trait.").isVisible());
        assertTrue(colonne(8).locator(".curseur").isVisible());
        assertFalse(colonne(7).locator(".curseur").isVisible());
        assertEquals(List.of(), envois);
        assertEquals(3, page.locator(".coeur--plein").count());
    }

    /** M7n : la première flèche coche la graduation qui a le focus, rien au-delà d'un bout, Entrée envoie une fois. */
    @Test
    void laDroiteSeJoueAuClavier() {
        jouer();
        radio(0).focus();
        page.keyboard().press("Enter");
        assertEquals(List.of(), envois, "sans curseur");
        page.keyboard().press("ArrowRight");
        assertEquals(0, curseur());
        page.keyboard().press("ArrowLeft");
        assertEquals(0, curseur(), "au premier bout");
        for (int i = 0; i < 12; i++) {
            page.keyboard().press("ArrowRight");
        }
        assertEquals(10, curseur(), "au dernier bout");
        page.keyboard().press("Enter");

        page.locator(".verdict--faux").waitFor();
        assertEquals(1, envois.size());
    }

    /** M7h et U2 : une graduation essayée ne prend plus le curseur, les flèches la sautent. */
    @Test
    void uneGraduationEssayeeEstSautee() {
        jouer();
        int juste = nombre();
        int essayee = juste == 5 ? 4 : 5;
        repondre(essayee);
        page.locator(".verdict--faux").waitFor();

        assertEquals(0, page.locator("input[type=radio]:checked").count());
        assertTrue(valider().isDisabled());
        assertTrue(radio(essayee).isDisabled());
        assertEquals("Graduation " + (essayee + 1) + " sur 11, déjà essayée", radio(essayee).getAttribute("aria-label"));
        colonne(essayee).click(new Locator.ClickOptions().setForce(true));
        assertEquals(0, page.locator("input[type=radio]:checked").count());

        colonne(essayee - 1).click();
        fleche("Vers la droite").click();
        assertEquals(essayee + 1, curseur());
        fleche("Vers la gauche").click();
        assertEquals(essayee - 1, curseur());
        radio(essayee - 1).focus();
        page.keyboard().press("ArrowRight");
        assertEquals(essayee + 1, curseur());

        colonne(0).click();
        fleche("Vers la gauche").click();
        assertEquals(0, curseur(), "au bout, la flèche est sans effet");
    }

    /** M7e : avant la fin, le HTML ne désigne pas la bonne graduation et n'écrit que les repères. */
    @Test
    void rienNeDitLaBonneGraduationAvantLaFin() {
        jouer();
        rienNeDitLaReponse();
        repondre(nombre() == 5 ? 4 : 5);
        page.locator(".verdict--faux").waitFor();
        rienNeDitLaReponse();
    }

    /**
     * M7m et U4 : seule la dernière croix est entourée ; à la révélation, le nombre est sous sa graduation et la
     * dernière réponse reste entourée. M7o : la fin montre la droite et le nombre placé.
     */
    @Test
    void laRevelationGardeLaDerniereReponseEtLaFinRelitLaDroite() {
        jouer();
        int juste = nombre();
        var faux = IntStream.of(0, 10, juste == 5 ? 4 : 5).boxed().toList();
        for (int rang : faux) {
            repondre(rang);
            page.waitForCondition(() -> colonne(rang).locator(".croix--entouree").count() == 1);
            assertEquals(1, page.locator(".croix--entouree").count());
        }
        page.locator(".verdict--revele").waitFor();

        assertEquals(3, page.locator(".croix").count());
        assertEquals("REPONSE", colonne(juste).getAttribute("class").replace("graduation graduation--", ""));
        assertTrue(colonne(juste).locator(".curseur").isVisible());
        place(juste, "Réponse");
        assertEquals(0, page.locator("input[type=radio]:enabled, [data-valider], [data-pas]").count());

        attendre();
        page.getByText("Continuer", new Page.GetByTextOptions().setExact(true)).click();
        page.waitForCondition(() -> page.locator(".avancement").textContent().equals("Question 2 sur 2"));
        assertEquals(List.of("0", "10"), ecrits(), "seuls les repères restent");

        int suivant = nombre();
        repondre(suivant);
        page.locator(".verdict--juste").waitFor();
        place(suivant, "Juste");
        attendre();
        page.getByText("Continuer", new Page.GetByTextOptions().setExact(true)).click();
        page.locator(".revisions").waitFor();

        assertEquals(1, page.locator(".revisions li").count());
        assertEquals(11, page.locator(".revisions [data-graduation]").count());
        assertEquals(String.valueOf(juste), page.locator(".revisions .nombre-place").textContent());
        assertEquals(String.valueOf(juste),
                page.locator(".revisions .nombre-place").getAttribute("data-sous"));
    }

    private void place(int rang, String mot) {
        assertEquals(String.valueOf(rang), page.locator(".nombre-place").textContent());
        assertEquals(String.valueOf(rang), page.locator(".nombre-place").getAttribute("data-sous"));
        assertEquals(mot, page.locator(".resultat").textContent());
    }

    private void rienNeDitLaReponse() {
        var servi = page.request().get("http://localhost:" + port + "/partie").text();
        assertFalse(servi.contains("graduation--JUSTE") || servi.contains("graduation--REPONSE")
                || servi.contains("nombre-place") || servi.contains("<!--"), servi);
        assertEquals(List.of("0", "10"), ecrits());
    }

    private List<String> ecrits() {
        return page.locator(".ecrits > span").allTextContents();
    }

    private void jouer() {
        var contexte = navigateur.newContext(new Browser.NewContextOptions()
                .setViewportSize(1024, 640).setHasTouch(true).setReducedMotion(ReducedMotion.REDUCE));
        contexte.addInitScript(PartieTest.SANS_DELAI_A2);
        page = contexte.newPage();
        envois.clear();
        page.onRequest(requete -> {
            if (requete.url().endsWith("/partie/reponse")) {
                envois.add(requete.url());
            }
        });
        page.navigate("http://localhost:" + port + "/jeux");
        page.locator("form[action$='/jeux/droite'] button").click();
        attendre();
    }

    private void attendre() {
        page.locator("#ecran[data-pret]").waitFor();
    }

    private void repondre(int rang) {
        attendre();
        colonne(rang).click();
        valider().click();
        attendre();
    }

    private int nombre() {
        return Integer.parseInt(page.locator("[data-enonce] .enonce").textContent().strip());
    }

    private int curseur() {
        return Integer.parseInt(page.locator("input[type=radio]:checked").getAttribute("value"));
    }

    private Locator colonne(int rang) {
        return page.locator("[data-droite] [data-graduation='" + rang + "']");
    }

    private Locator radio(int rang) {
        return colonne(rang).locator("input");
    }

    private Locator valider() {
        return page.locator("[data-valider]");
    }

    private Locator fleche(String nom) {
        return page.locator("[data-pas][aria-label='" + nom + "']");
    }
}
