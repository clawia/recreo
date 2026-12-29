package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.ReducedMotion;
import com.microsoft.playwright.options.WaitForSelectorState;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Import;

/** Arbitrages A1, A2, A3, A5 et A8 du verdict de design, D2, D7 à D9 et M1b. */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Import(EssaiEcrans.class)
class GestesTest {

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
        page.close();
    }

    @Test
    void unAppuiPendantLes500PremieresMillisecondesEstIgnore() {
        nouvellePage(Fenetre.PORTRAIT_ETROIT);
        page.clock().install();
        page.clock().pauseAt(System.currentTimeMillis() + 60_000);
        aller("carte");
        var proposition = page.locator(".proposition").first();
        page.clock().runFor(499);
        proposition.dispatchEvent("click");
        assertEquals(0, page.locator("#ecran[data-pret]").count());
        assertEquals(List.of(), envois);
        page.clock().runFor(1);
        assertEquals(1, page.locator("#ecran[data-pret]").count());
        proposition.dispatchEvent("click");
        page.waitForCondition(() -> envois.size() == 1);
    }

    @Test
    void apresUneReponseLeFocusVaAuVerdictPuisALEnonce() {
        nouvellePage(640, 360);
        aller("carte");
        pret();
        page.evaluate("window.scrollTo(0, 200)");
        assertTrue(((Number) page.evaluate("window.scrollY")).intValue() > 0, "l'écran ne défile pas");
        page.locator(".proposition").first().press("Enter");
        page.locator("[data-verdict]:focus").waitFor();
        assertEquals(0, ((Number) page.evaluate("window.scrollY")).intValue());
        pret();
        page.getByText("Continuer").press("Enter");
        page.locator("[data-enonce]:focus").waitFor();
    }

    @Test
    void leChampNEstActiveQueParLEnfantEtMonteLEnonce() {
        nouvellePage(Fenetre.CLAVIER);
        aller("saisie");
        assertEquals("BODY", page.evaluate("document.activeElement.tagName"));
        page.locator(".champ").click();
        var haut = page.locator("[data-enonce]").boundingBox().y;
        var champ = page.locator(".champ").boundingBox();
        assertTrue(Math.abs(haut) <= 1, () -> "enonce a " + haut);
        assertTrue(champ.y + champ.height <= Fenetre.CLAVIER.basLimite, () -> "bas du champ a " + (champ.y + champ.height));
    }

    @Test
    void lesRouleauxTournentAuPlusUneDemiSecondePuisMontrentLaProposition() {
        nouvellePage(Fenetre.PORTRAIT_ETROIT);
        page.clock().install();
        aller("rouleaux-colonne");
        var durees = (List<?>) page.evaluate(
                "document.getAnimations().map(a => a.effect.getComputedTiming().endTime)");
        assertEquals(6, durees.size());
        assertTrue(durees.stream().allMatch(d -> ((Number) d).doubleValue() <= 500), durees::toString);
        page.locator(".bande").last().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        assertEquals(84, page.locator(".proposition").first().boundingBox().height);
    }

    @Test
    void sansMouvementRienNeTourne() {
        page = navigateur.newPage(new Browser.NewPageOptions().setReducedMotion(ReducedMotion.REDUCE));
        aller("rouleaux-colonne");
        assertEquals(0, page.evaluate("document.getAnimations().length"));
        assertEquals(false, page.locator(".bande").first().isVisible());
    }

    @Test
    void lesEtatsSeLisentSansLaCouleur() {
        nouvellePage(Fenetre.PORTRAIT_ETROIT);
        aller("revelation");
        assertEquals("Essayé", page.locator(".proposition--essayee .marque").textContent().trim());
        assertEquals("Réponse", page.locator(".proposition--juste .marque").textContent().trim());
        assertTrue(page.locator(".proposition--juste").getAttribute("aria-label").endsWith(", la bonne réponse"));
        assertEquals(3, page.locator(".proposition:disabled").count());
        assertEquals("2 cœurs sur 3", page.locator(".coeurs").getAttribute("aria-label"));
        assertEquals(1, page.locator(".coeur--vide").count());
    }

    @Test
    void leFocusClavierEstVisibleEtLesZonesOntLeMemeContour() {
        nouvellePage(Fenetre.PORTRAIT_ETROIT);
        aller("zones");
        page.keyboard().press("Tab");
        page.keyboard().press("Tab");
        assertEquals("solid 4px", page.locator(":focus")
                .evaluate("e => getComputedStyle(e).outlineStyle + ' ' + getComputedStyle(e).outlineWidth"));
        var contour = "e => getComputedStyle(e).borderTopWidth + ' ' + getComputedStyle(e).borderTopColor";
        var zone = page.locator(".zone").first();
        assertEquals("3px rgb(28, 111, 184)", zone.evaluate(contour));
        zone.hover();
        assertEquals("3px rgb(28, 111, 184)", zone.evaluate(contour));
    }

    @Test
    void laPoliceEstServieParRecreo() {
        nouvellePage(Fenetre.PORTRAIT_ETROIT);
        var adresses = new ArrayList<String>();
        page.onRequest(requete -> adresses.add(requete.url()));
        aller("carte");
        assertEquals(List.of("400", "700"), page.evaluate("document.fonts.ready.then(f => [...f]"
                + ".filter(p => p.family.replaceAll('\"', '') === 'Andika' && p.status === 'loaded')"
                + ".map(p => p.weight).sort())"));
        var polices = adresses.stream().filter(a -> a.contains(".woff2")).toList();
        assertEquals(2, polices.size(), polices::toString);
        assertTrue(polices.stream().allMatch(a -> a.startsWith(racine() + "/fonts/andika/")), polices::toString);
    }

    private void nouvellePage(Fenetre fenetre) {
        nouvellePage(fenetre.largeur, fenetre.hauteur);
    }

    private void nouvellePage(int largeur, int hauteur) {
        page = navigateur.newPage(new Browser.NewPageOptions().setViewportSize(largeur, hauteur));
        page.onRequest(requete -> {
            if (requete.method().equals("POST")) {
                envois.add(requete.url());
            }
        });
    }

    private void aller(String cas) {
        page.navigate(racine() + "/essai/" + cas);
    }

    private void pret() {
        page.locator("#ecran[data-pret]").waitFor();
    }

    private String racine() {
        return "http://localhost:" + port;
    }
}
