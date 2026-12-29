package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Route;
import java.util.ArrayList;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class AccueilTest {

    static Playwright playwright;
    static Browser navigateur;

    @LocalServerPort
    int port;

    Page page;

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
        page.close();
    }

    @ParameterizedTest
    @ValueSource(ints = {640, 744, 1024})
    void lAccueilTientDansLaLargeur(int largeur) {
        ouvrirUnePage(largeur);
        assertEquals(200, page.navigate(accueil()).status());
        assertEquals("recreo", page.locator("h1").textContent());
        assertEquals(0, debordementHorizontal());
    }

    @ParameterizedTest
    @ValueSource(ints = {640, 744, 1024})
    void unePageTropLargeEstDetectee(int largeur) {
        ouvrirUnePage(largeur);
        page.setContent("<body style='margin:0'><div style='width:" + (largeur + 1) + "px'>trop large</div>");
        assertEquals(1, debordementHorizontal());
    }

    @Test
    void htmxEstServiParRecreo() {
        ouvrirUnePage(640);
        var adresses = new ArrayList<String>();
        page.onRequest(requete -> adresses.add(requete.url()));
        page.navigate(accueil());
        assertEquals("2.0.11", page.evaluate("htmx.version"));
        assertTrue(adresses.stream().allMatch(adresse -> adresse.startsWith(accueil())), adresses::toString);
    }

    @Test
    void unHtmxModifieEstRefuse() {
        ouvrirUnePage(640);
        page.route("**/htmx.min.js", route -> {
            var original = route.fetch();
            route.fulfill(new Route.FulfillOptions().setResponse(original).setBody(original.text() + "\n"));
        });
        page.navigate(accueil());
        assertEquals("undefined", page.evaluate("typeof htmx"));
    }

    private void ouvrirUnePage(int largeur) {
        page = navigateur.newPage(new Browser.NewPageOptions().setViewportSize(largeur, 800));
    }

    private String accueil() {
        return "http://localhost:" + port + "/";
    }

    private int debordementHorizontal() {
        return (int) page.evaluate(
                "document.documentElement.scrollWidth - document.documentElement.clientWidth");
    }
}
