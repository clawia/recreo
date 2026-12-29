package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.ReducedMotion;
import com.recreo.adapters.content.CatalogueYaml;
import com.recreo.application.Catalogue;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

/** Les présentations du jeu à choix, les supports (E12, D10) et l'écran de fin (A6), avec les jeux fictifs. */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Import({ChoixTest.Jeux.class, ControleEcrans.class})
class ChoixTest {

    @TestConfiguration(proxyBeanMethods = false)
    static class Jeux {

        @Bean
        @Primary
        Catalogue catalogueDuChoix() {
            return new CatalogueYaml("/fictif");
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

    @BeforeEach
    void ouvrirLaPage() {
        page = navigateur.newPage(new Browser.NewPageOptions()
                .setViewportSize(360, 640)
                .setReducedMotion(ReducedMotion.REDUCE));
    }

    @AfterEach
    void fermerLaPage() {
        page.close();
    }

    @Test
    void lAccueilMeneAuxJeux() {
        aller("/");
        page.getByText("Les jeux").click();
        assertEquals("Les jeux", page.locator("h1").textContent());
        assertEquals(3, page.locator(".jeux button").count());
    }

    @Test
    void desPropositionsDeQuatreCaracteresSontDesRouleauxCoteACote() {
        aller("/controle/fictif-additions/0/AVANT");
        assertEquals(1, page.locator(".rouleaux.rouleaux--ligne.rouleaux--arrivee").count());
    }

    @Test
    void lesRouleauxNeTournentPlusApresUneErreur() {
        aller("/controle/fictif-cp/0/INDICE");
        assertEquals(1, page.locator(".rouleaux").count());
        assertEquals(0, page.locator(".rouleaux--ligne, .rouleaux--arrivee").count());
    }

    @Test
    void unePropositionLongueDonneLaCarteQuestionATousLesItemsDuPaquet() {
        aller("/controle/fictif-cm1/0/AVANT");
        assertEquals(1, page.locator(".choix").count());
        assertEquals(0, page.locator(".rouleaux").count());
        assertTrue(!page.locator("body").innerText().toLowerCase().contains("aventure"));
    }

    @Test
    void lesSupportsDUnItemSontAffiches() {
        aller("/controle/fictif-cp/0/AVANT");
        assertEquals("Adulte Lisez le mot à voix haute. Voir le mot Le mot est loup.", texte(".adulte"));

        aller("/controle/fictif-cm1/0/AVANT");
        assertEquals(List.of("Animal", "Régime"), page.locator(".tableau th").allTextContents());

        aller("/controle/fictif-cm1/1/AVANT");
        assertEquals("Léa prend son cartable et part à l'école.", texte(".support"));

        aller("/controle/fictif-cp/1/AVANT");
        assertEquals("Un animal assis.", page.locator("img.illustration").getAttribute("alt"));

        aller("/controle/fictif-cp/2/AVANT");
        assertEquals("arbre", page.locator(".designe").textContent());
    }

    /** E12 et M8b : les supports restent après une erreur et à la révélation. */
    @ParameterizedTest
    @CsvSource({"fictif-cp, 0, .adulte", "fictif-cm1, 0, .tableau", "fictif-cm1, 1, .support",
        "fictif-cp, 1, img.illustration", "fictif-cp, 2, .designe"})
    void lesSupportsRestentAffiches(String jeu, int rang, String support) {
        for (var etat : List.of("INDICE", "REVELATION")) {
            aller("/controle/" + jeu + "/" + rang + "/" + etat);
            assertTrue(page.locator(support).isVisible(), etat);
        }
    }

    /** P0405 : avant la fin de la question, le texte à voix haute n'est que dans l'élément replié. */
    @Test
    void leTexteAVoixHauteEstRepliePendantLaQuestion() {
        for (var etat : List.of("AVANT", "INDICE", "REVELATION")) {
            aller("/controle/fictif-cp/0/" + etat);
            verifierLeRepli(etat);
        }
        page.locator("summary").click();
        assertTrue(page.locator(".adulte details p").isVisible());
        page.locator("summary").click();
        assertTrue(!page.locator(".adulte details p").isVisible());

        // Un item sans texte à lire n'a rien à déplier.
        aller("/controle/fictif-cp/1/AVANT");
        assertEquals(0, page.locator("summary").count());
    }

    @Test
    void leTexteAVoixHauteResteRepliALaConfirmation() {
        // Le tirage prend 2 des 4 items : la partie est relancée jusqu'à commencer par l'item lu.
        for (int essai = 0; essai < 60 && page.locator("summary").count() == 0; essai++) {
            aller("/jeux");
            page.getByText("Jeu fictif de CP").click();
            page.locator("#ecran[data-pret]").waitFor();
        }

        page.locator("button.proposition[value=loup]").click();
        page.locator(".verdict--juste").waitFor();

        verifierLeRepli("confirmation");
    }

    private void verifierLeRepli(String ou) {
        assertNull(page.locator(".adulte details").getAttribute("open"), ou);
        assertEquals("Le mot est loup.", page.locator(".adulte details p").textContent(), ou);
        assertTrue(!page.locator("body").innerText().contains("Le mot est loup."), ou);
        assertEquals(2, page.locator("body").textContent().split("Le mot est loup\\.", -1).length, ou);
    }

    @Test
    void desOeuvresProposeesSontNumeroteesEtJamaisNommees() {
        aller("/controle/fictif-cp/3/REVELATION");
        assertEquals("La réponse : l’image " + rangDeLaBonne(), texte(".details p:first-child"));
        assertEquals(3, page.locator(".oeuvres .proposition img").count());
        assertTrue(!page.locator("body").innerText().contains("oeuvre-"));
        page.locator(".oeuvres img").all()
                .forEach(image -> assertTrue(image.boundingBox().width >= 148, "oeuvre trop petite"));
    }

    @Test
    void laReponsePrendLaPlaceDuTrouALaRevelation() {
        aller("/controle/fictif-cm1/2/AVANT");
        assertTrue(texte(".enonce").startsWith("___"));
        aller("/controle/fictif-cm1/2/REVELATION");
        assertEquals("Parce que le ciel est couvert de gros nuages gris", texte(".reponse-placee"));
    }

    static Stream<Arguments> fins() {
        return Stream.of("fictif-cp", "fictif-cm1", "fictif-additions")
                .flatMap(jeu -> Stream.of(Arguments.of(jeu, 360, 640), Arguments.of(jeu, 744, 551)));
    }

    @ParameterizedTest
    @MethodSource("fins")
    void lEcranDeFinNEstNiCoupeNiSuperpose(String jeu, int largeur, int hauteur) throws IOException {
        page.setViewportSize(largeur, hauteur);
        aller("/controle/" + jeu + "/fin");
        assertEquals(List.of(), defauts());
        page.locator("summary").all().forEach(repli -> repli.click());
        assertEquals(List.of(), defauts(), "details ouverts");
    }

    @Test
    void lEcranDeFinMontreLesSupportsDesQuestionsRevelees() {
        aller("/controle/fictif-cp/fin");
        var revisions = page.locator(".revisions li");
        assertTrue(revisions.nth(0).locator(".adulte").textContent().contains("Le mot est loup."));
        assertEquals("Un animal assis.", revisions.nth(1).locator("img.illustration").getAttribute("alt"));
        assertEquals("arbre", revisions.nth(2).locator(".designe").textContent());
        assertEquals(2, revisions.nth(3).locator(".oeuvres img").count());
        assertTrue(!revisions.nth(3).textContent().contains("La réponse"));

        aller("/controle/fictif-cm1/fin");
        assertEquals(List.of("Revoir le tableau", "Revoir le texte"),
                page.locator("summary").allTextContents());
    }

    /** D6 sur le gabarit du jeu : sans support ni image, tout tient à 360 x 640, après comme avant. */
    @Test
    void uneQuestionSansSupportTientDansLaFenetre() {
        aller("/controle/fictif-additions/0/AVANT");
        var boite = page.locator(".jeu-reponses").boundingBox();
        assertTrue(boite.y + boite.height <= 640, () -> "bas a " + (boite.y + boite.height));
    }

    /**
     * P0413 et B3 : cote a cote, les lettres d'une marque restent a 6 px au moins de la bordure, et le rouleau garde
     * sa hauteur apres la reponse. D6 aux fenetres d'ADR-0007, contre leur bas limite.
     */
    @ParameterizedTest
    @CsvSource({"640, 1024, 1024", "744, 1133, 1133", "1024, 640, 551"})
    void lesMarquesNeTouchentPasLeBordDUnRouleau(int largeur, int hauteur, int basLimite) {
        page.setViewportSize(largeur, hauteur);
        aller("/controle/fictif-additions/0/AVANT");
        double avant = page.locator(".proposition").first().boundingBox().height;

        aller("/controle/fictif-additions/0/REVELATION");

        assertEquals(avant, page.locator(".proposition").first().boundingBox().height);
        var ecarts = (List<?>) page.evaluate("""
                () => [...document.querySelectorAll('.rouleaux--ligne .marque')].map(marque => {
                    const bouton = marque.closest('.proposition');
                    const texte = marque.lastChild.textContent;
                    const mot = document.createElement('span');
                    const ligneDeBase = document.createElement('span');
                    ligneDeBase.style.display = 'inline-block';
                    mot.append(texte, ligneDeBase);
                    marque.lastChild.replaceWith(mot);
                    const pinceau = document.createElement('canvas').getContext('2d');
                    pinceau.font = getComputedStyle(mot).font;
                    const basDeLEncre = ligneDeBase.getBoundingClientRect().top
                            + pinceau.measureText(texte).actualBoundingBoxDescent;
                    return bouton.getBoundingClientRect().bottom - parseFloat(getComputedStyle(bouton).borderBottomWidth)
                            - basDeLEncre;
                })""");
        assertEquals(3, ecarts.size());
        ecarts.forEach(ecart -> assertTrue(((Number) ecart).doubleValue() >= 6, ecarts::toString));
        var boite = page.locator(".jeu-reponses").boundingBox();
        assertTrue(boite.y + boite.height <= basLimite, () -> "bas a " + (boite.y + boite.height));
    }

    private int rangDeLaBonne() {
        var bonne = page.locator(".proposition--juste").getAttribute("aria-label");
        return Integer.parseInt(bonne.replaceAll("\\D", ""));
    }

    private List<?> defauts() throws IOException {
        try (var flux = getClass().getResourceAsStream("/controle-ecran.js")) {
            return (List<?>) page.evaluate(new String(flux.readAllBytes(), StandardCharsets.UTF_8));
        }
    }

    private String texte(String selecteur) {
        return page.locator(selecteur).textContent().replaceAll("[\\s\\u00a0]+", " ").strip();
    }

    private void aller(String chemin) {
        assertEquals(200, page.navigate("http://localhost:" + port + chemin).status());
        page.evaluate("document.fonts.ready.then(() => true)");
    }
}
