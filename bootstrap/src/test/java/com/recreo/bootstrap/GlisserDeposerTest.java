package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.CDPSession;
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
import com.recreo.domain.mechanic.QuestionAOrdonner;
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

/** G1, G2, G5 à G7, G9, D8, E1 à E10 et les vies sur de vraies parties. Les plateaux d'un jeu sont identiques. */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Import(GlisserDeposerTest.Jeux.class)
class GlisserDeposerTest {

    private static final List<String> NOMBRES = List.of("8", "12", "21", "34");
    private static final List<String> PHRASE = List.of("Le", "chat", "dort", ".");
    private static final List<String> ETAPES = List.of("La graine germe", "La tige grandit",
            "La fleur s’ouvre et attire les abeilles", "Le fruit mûrit");

    @TestConfiguration(proxyBeanMethods = false)
    static class Jeux {

        @Bean
        @Primary
        Catalogue catalogueAOrdonner() {
            var jeux = List.of(
                    jeu("rang-cm1", Niveau.CM1, 5, i -> rangement(i, NOMBRES)),
                    jeu("rang-cp", Niveau.CP, 5, i -> rangement(i, NOMBRES)),
                    jeu("etapes", Niveau.CM1, 3, i -> rangement(i, ETAPES)),
                    jeu("phrase", Niveau.CP, 3, i -> QuestionAOrdonner.phrase("plateau-" + i, PHRASE, List.of("le"),
                            Optional.of("Un indice."), Optional.empty())));
            return () -> jeux;
        }

        private static QuestionAOrdonner rangement(int i, List<String> elements) {
            return QuestionAOrdonner.rangement("plateau-" + i, "le plus petit", "le plus grand", elements,
                    Optional.of("Un indice."), Optional.of("Une explication."));
        }

        private static Jeu jeu(String id, Niveau niveau, int plateaux,
                java.util.function.IntFunction<QuestionAOrdonner> plateau) {
            var paquet = new Paquet(id, new Descripteur("m", niveau, "d", "c"), List.of(),
                    new ItemsEcrits(IntStream.range(0, plateaux).mapToObj(plateau).toList()));
            return new Jeu(id, id, "Range.", Optional.empty(), Mecanique.GLISSER_DEPOSER, paquet, plateaux);
        }
    }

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
        page.context().close();
    }

    @Test
    void deuxAppuisPlacentUnElementEtUnTroisiemeLeReprend() {
        jouer("rang-cm1");
        assertEquals("Il reste 4 places à remplir.", restants());
        assertTrue(valider().isDisabled());
        assertEquals("le plus petit", page.locator(".bout--debut").innerText().strip());
        assertEquals("le plus grand", page.locator(".bout--fin").innerText().strip());

        element("8").click();
        assertTrue(element("8").innerText().contains("Choisi"));
        place(2).click();

        assertEquals("8, place 2 sur 4", element("8").getAttribute("aria-label"));
        assertEquals("Il reste 3 places à remplir.", restants());

        attendre();
        element("8").click();
        assertEquals(0, casier(2).locator("[data-element]").count());
        assertEquals("8", element("8").getAttribute("aria-label"));
        assertEquals("Il reste 4 places à remplir.", restants());
    }

    /** D8 et G9 : tout se joue au clavier, et le focus suit la pose. */
    @Test
    void unPlateauSeJoueAuClavier() {
        jouer("rang-cm1");
        for (int i = 0; i < NOMBRES.size(); i++) {
            var tuile = page.locator("[data-place] > [data-element]").first();
            int rang = NOMBRES.indexOf(tuile.getAttribute("data-nom")) + 1;
            tuile.focus();
            page.keyboard().press("Enter");
            place(rang).focus();
            page.keyboard().press("Space");
        }
        assertEquals("Valider", page.evaluate("document.activeElement.textContent"));
        page.keyboard().press("Enter");

        page.locator(".verdict--juste").waitFor();
    }

    /** E1, E8, G5, G6 : les justes restent, les autres reviennent, leur place refusée est inactive. */
    @Test
    void apresUneErreurLesJustesRestentEtLaPlaceRefuseeEstInactive() {
        jouer("rang-cm1");
        poser("8", "21", "12", "34");
        valider().click();
        page.locator(".verdict--faux").waitFor();

        assertEquals("Ce n'est pas ça. Il reste 2 places à remplir.",
                page.locator(".verdict-phrase").innerText().strip());
        assertEquals("Un indice.", page.locator(".indice").textContent());
        assertTrue(element("8").isDisabled());
        assertEquals("8, place 1 sur 4, juste", element("8").getAttribute("aria-label"));
        assertEquals("12, à replacer", element("12").getAttribute("aria-label"));
        assertEquals(3, page.locator(".coeur--plein").count());

        attendre();
        element("12").click();
        assertTrue(casier(3).getAttribute("class").contains("cible--refusee"));
        assertTrue(place(3).isDisabled());
        casier(3).click(new Locator.ClickOptions().setForce(true));
        assertEquals(1, reserve("12").count(), "un appui sur une place refusée ne compte pas");
        place(2).click();
        assertEquals("12, place 2 sur 4", element("12").getAttribute("aria-label"));

        // Prise par une autre tuile, la place refusée à « 12 » reste marquée.
        attendre();
        element("12").click();
        attendre();
        element("21").click();
        attendre();
        place(3).click();
        attendre();
        element("12").click();
        assertEquals("dashed", casier(3).evaluate("c => getComputedStyle(c).outlineStyle"));
        assertEquals("none", casier(2).evaluate("c => getComputedStyle(c).outlineStyle"));
        attendre();
        element("21").click();
        assertEquals("21, place 3 sur 4", element("21").getAttribute("aria-label"));
        assertEquals(1, reserve("12").count());
    }

    /** Le texte attendu d'une place non acquise n'est écrit nulle part avant la fin du plateau (ADR-0011). */
    @Test
    void lePlateauServiNeDesignePasLOrdre() {
        jouer("rang-cm1");
        poser("34", "21", "12", "8");
        valider().click();
        page.locator(".verdict--faux").waitFor();

        assertEquals(0, page.locator("[data-depot] > *").count());
        var places = (String) page.evaluate(
                "() => [...document.querySelectorAll('.casier')].map((c) => c.outerHTML.replace(/data-cible=\"\\d\"/, '')"
                        + ".replace(/Place \\d/, '')).join('\\n')");
        assertEquals(1, places.lines().filter(ligne -> ligne.contains("casier")).distinct().count(),
                "les places vides se ressemblent : " + places);
    }

    /** E3, E4, G7, E9, E10 et V4 : au CM1, la partie s'arrête au dernier cœur, et la fin relit les plateaux rangés. */
    @Test
    void auCm1LaTroisiemeErreurReveleEtLaPartieSArreteSansCoeur() {
        jouer("rang-cm1");
        for (int plateau = 1; plateau <= 3; plateau++) {
            assertEquals("Plateau " + plateau + " sur 5", page.locator(".avancement").textContent());
            reveler();
            assertEquals("Une explication.", page.locator(".explication").textContent());
            assertEquals(0, page.locator(".reserve, .envoi").count());
            assertEquals(NOMBRES, page.locator(".casier .element-texte").allTextContents());
            assertTrue(page.locator(".casier .element--REPONSE").count() >= 2);
            assertEquals(3 - plateau, page.locator(".coeur--plein").count());
            continuer();
        }
        assertEquals("Tu n’as trouvé aucun plateau du premier coup.", page.locator(".trouvees").textContent());
        assertEquals("Tu as joué 3 plateaux.", page.locator(".jouees").textContent());
        assertEquals(3, page.locator(".rangement").count());
        assertEquals(NOMBRES, page.locator(".rangement").first().locator("li").allTextContents());
        // P0883 : les deux bouts sont écrits comme sur le plateau, sans mot qui les relie.
        assertEquals(List.of("le plus petit", "le plus grand"), page.locator(".revisions > li").first()
                .locator(".bout").allInnerTexts().stream().map(String::strip).toList());
    }

    /** V2, V3, V4 au CP, et E5 : à 0 cœur la partie continue, et un plateau trouvé d'emblée en rend un. */
    @Test
    void auCpLaPartieContinueSansCoeurEtUnPremierCoupEnRendUn() {
        jouer("rang-cp");
        for (int plateau = 1; plateau <= 3; plateau++) {
            reveler();
            continuer();
        }
        assertEquals("Plateau 4 sur 5", page.locator(".avancement").textContent());
        assertEquals(0, page.locator(".coeur--plein").count());
        poser(NOMBRES.toArray(String[]::new));
        valider().click();
        page.locator(".verdict--juste").waitFor();

        assertEquals("Une explication.", page.locator(".explication").textContent());
        assertEquals("Plateau 4 sur 5", page.locator(".avancement").textContent());
        assertEquals("8, place 1 sur 4, juste", element("8").getAttribute("aria-label"));
        assertEquals(1, page.locator(".coeur--plein").count());
    }

    /** M4e appliqué à une phrase (T3) : la tuile en trop est annoncée et reste en réserve. */
    @Test
    void uneTuileEnTropResteEnReserve() {
        jouer("phrase");
        assertEquals("Il restera 1 étiquette.", page.locator(".case-vide").textContent());
        poser(PHRASE.toArray(String[]::new));

        assertEquals(1, reserve("le").count());
        assertFalse(valider().isDisabled());
        assertEquals("Valider", page.evaluate("document.activeElement.textContent"));
        valider().click();
        page.locator(".verdict--juste").waitFor();
        assertEquals(PHRASE, page.locator(".casier .element-texte").allTextContents());
    }

    @Test
    void unElementGlisseSePoseSurSaPlace() {
        jouer("rang-cm1");
        glisser(element("8"), casier(3));

        assertEquals("8, place 3 sur 4", element("8").getAttribute("aria-label"));
        assertEquals(0, page.locator("[aria-pressed]").count());
        assertEquals("Il reste 3 places à remplir.", restants());
    }

    /** G2 : lâché hors d'une place, l'élément revient d'où il vient, sans erreur. */
    @Test
    void unElementLacheHorsDUnePlaceRevient() {
        jouer("rang-cm1");
        glisser(element("8"), page.locator(".consigne"));
        assertEquals(1, reserve("8").count());

        attendre();
        glisser(element("8"), casier(1));
        attendre();
        glisser(element("8"), page.locator(".consigne"));
        assertEquals("8, place 1 sur 4", element("8").getAttribute("aria-label"));
        assertEquals(3, page.locator(".coeur--plein").count());
    }

    /** T2 : deux places s'échangent, et un élément de la réserve rend l'occupant à la réserve. */
    @Test
    void glisserSurUnePlacePriseEchangeOuRendLOccupant() {
        jouer("rang-cm1");
        poser("8", "12");
        attendre();
        glisser(element("8"), casier(2));
        assertEquals("8, place 2 sur 4", element("8").getAttribute("aria-label"));
        assertEquals("12, place 1 sur 4", element("12").getAttribute("aria-label"));

        attendre();
        glisser(element("21"), casier(1));
        assertEquals("21, place 1 sur 4", element("21").getAttribute("aria-label"));
        assertEquals(1, reserve("12").count());
    }

    /** T1 et T2 : une place refusée ne reçoit rien, et l'élément délogé vers elle retourne à la réserve. */
    @Test
    void unePlaceRefuseeNeRecoitRienEnGlissant() {
        jouer("rang-cm1");
        // Seul « 34 » est juste. « 12 » est refusé à la place 1, « 21 » à la place 2 et « 8 » à la place 3.
        poser("12", "21", "8", "34");
        valider().click();
        page.locator(".verdict--faux").waitFor();

        attendre();
        glisser(element("12"), casier(1));
        assertEquals(1, reserve("12").count());
        attendre();
        glisser(element("8"), casier(4));
        assertEquals("34, place 4 sur 4, juste", element("34").getAttribute("aria-label"));
        assertEquals(1, reserve("8").count());

        attendre();
        glisser(element("21"), casier(1));
        attendre();
        glisser(element("8"), casier(2));
        attendre();
        // La place 2 est refusée à « 21 » : il ne prend pas la place de départ de « 8 ».
        glisser(element("8"), casier(1));
        assertEquals("8, place 1 sur 4", element("8").getAttribute("aria-label"));
        assertEquals(1, reserve("21").count());
    }

    /** T1 : sur un plateau à élément de plus de 20 caractères, on ne glisse pas. */
    @Test
    void unPlateauAElementLongNeSeGlissePas() {
        jouer("etapes");
        glisser(element("La graine germe"), casier(1));

        assertEquals(0, page.locator("[data-depot] > *").count());
        attendre();
        element("La graine germe").click();
        attendre();
        place(1).click();
        assertEquals(1, casier(1).locator("[data-element]").count());
    }

    /** G1 et G2 au doigt : un glisser pose, deux appuis posent, un appui reprend. */
    @Test
    void auDoigtOnGlisseOuOnAppuieDeuxFois() {
        var contexte = navigateur.newContext(new Browser.NewContextOptions()
                .setViewportSize(640, 1024).setHasTouch(true).setReducedMotion(ReducedMotion.REDUCE));
        page = contexte.newPage();
        demarrer("rang-cm1");
        var depart = element("8").boundingBox();
        var arrivee = casier(1).boundingBox();
        var cdp = contexte.newCDPSession(page);
        double x = depart.x + depart.width / 2;
        double y = depart.y + depart.height / 2;
        toucher(cdp, "touchStart", x, y);
        for (int i = 1; i <= 10; i++) {
            toucher(cdp, "touchMove", x + (arrivee.x + arrivee.width / 2 - x) * i / 10,
                    y + (arrivee.y + arrivee.height / 2 - y) * i / 10);
        }
        // Le doigt s'arrête avant de se lever : sans pause, le navigateur y voit un lancer, et l'appui suivant
        // l'arrête au lieu de cliquer.
        page.waitForTimeout(200);
        toucher(cdp, "touchMove", arrivee.x + arrivee.width / 2, arrivee.y + arrivee.height / 2);
        toucher(cdp, "touchEnd", x, y);
        page.locator(".casier [data-element]").waitFor();
        assertEquals("8, place 1 sur 4", element("8").getAttribute("aria-label"));

        attendre();
        element("12").tap();
        attendre();
        place(2).tap();
        assertEquals("12, place 2 sur 4", element("12").getAttribute("aria-label"));

        attendre();
        element("12").tap();
        assertEquals(1, reserve("12").count());
    }

    private static void toucher(CDPSession cdp, String type, double x, double y) {
        var points = new JsonArray();
        if (!type.equals("touchEnd")) {
            var point = new JsonObject();
            point.addProperty("x", x);
            point.addProperty("y", y);
            points.add(point);
        }
        var evenement = new JsonObject();
        evenement.addProperty("type", type);
        evenement.add("touchPoints", points);
        cdp.send("Input.dispatchTouchEvent", evenement);
    }

    private void glisser(Locator depuis, Locator vers) {
        var a = depuis.boundingBox();
        var b = vers.boundingBox();
        page.mouse().move(a.x + a.width / 2, a.y + a.height / 2);
        page.mouse().down();
        page.mouse().move(b.x + b.width / 2, b.y + b.height / 2, new com.microsoft.playwright.Mouse.MoveOptions()
                .setSteps(8));
        page.mouse().up();
    }

    private void jouer(String jeu) {
        page = navigateur.newPage(Fenetre.PAYSAGE.options().setReducedMotion(ReducedMotion.REDUCE));
        demarrer(jeu);
    }

    private void demarrer(String jeu) {
        page.navigate("http://localhost:" + port + "/jeux");
        page.locator("form[action$='/" + jeu + "'] button").click();
        page.locator("[data-plateau]").waitFor();
        attendre();
    }

    /** A2 et B8 : la page accepte les appuis, et le précédent n'est plus « au même endroit ». */
    private void attendre() {
        page.waitForTimeout(550);
        // P0844 : après un envoi, le nouvel écran peut arriver plus tard que ce délai.
        page.locator("#ecran[data-pret]").waitFor();
    }

    private void poser(String... noms) {
        for (int i = 0; i < noms.length; i++) {
            attendre();
            element(noms[i]).click();
            attendre();
            place(i + 1).click();
        }
    }

    /** Trois erreurs, chacune avec aucune tuile sur une place déjà refusée : l'ordre inverse, puis des rotations. */
    private void reveler() {
        for (var ordre : List.of(List.of("34", "21", "12", "8"), List.of("12", "8", "34", "21"),
                List.of("21", "34", "8", "12"))) {
            poser(ordre.toArray(String[]::new));
            attendre();
            valider().click();
            attendre();
        }
        page.locator(".verdict--revele").waitFor();
    }

    private void continuer() {
        page.locator(".verdict button").click();
        attendre();
    }

    private String restants() {
        return page.locator(".restants").textContent();
    }

    private Locator element(String nom) {
        return page.locator("[data-element][data-nom='" + nom + "']");
    }

    private Locator reserve(String nom) {
        return page.locator("[data-place] > [data-element][data-nom='" + nom + "']");
    }

    /** La place de rang {@code n}, à partir de 1. */
    private Locator casier(int n) {
        return page.locator("[data-cible='" + (n - 1) + "']");
    }

    private Locator place(int n) {
        return casier(n).locator("[data-placer]");
    }

    private Locator valider() {
        return page.locator("[data-valider]");
    }
}
