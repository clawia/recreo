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
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

/** M9c à M9n sur de vraies parties, avec un jeu fictif d'une question : le tirage n'y change rien. */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Import(SaisieTest.Jeux.class)
class SaisieTest {

    @TestConfiguration(proxyBeanMethods = false)
    static class Jeux {

        @Bean
        @Primary
        Catalogue catalogueDeSaisie() {
            return new CatalogueYaml("/fictif-saisie");
        }
    }

    private static final String LARGE = "mmmmmmmmmmmmmmmmmmmm";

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
    void leChampNAidePasEtNEstPasActiveDOffice() {
        jouer("dictee");
        var champ = page.locator(".champ");
        assertEquals("text", champ.getAttribute("type"));
        assertEquals("off", champ.getAttribute("autocomplete"));
        assertEquals("off", champ.getAttribute("autocorrect"));
        assertEquals("none", champ.getAttribute("autocapitalize"));
        assertEquals("false", champ.getAttribute("spellcheck"));
        assertNull(champ.getAttribute("placeholder"));
        assertNull(champ.getAttribute("inputmode"));
        assertEquals("", champ.inputValue());
        assertEquals("BODY", page.evaluate("document.activeElement.tagName"));
        var boite = champ.boundingBox();
        assertTrue(boite.height >= 48, () -> "champ de " + boite.height);
        assertTrue(taille(".champ") >= 28);
    }

    @Test
    void unPaquetDeNombresDemandeLeClavierNumerique() {
        jouer("calcul");
        assertEquals("numeric", page.locator(".champ").getAttribute("inputmode"));
        assertEquals("text", page.locator(".champ").getAttribute("type"));
        assertEquals(0, page.locator(".adulte").count());
    }

    @Test
    void leMotDicteResteDansLeBlocAdulteReplieApresUneErreur() {
        jouer("dictee");
        verifierLeMotCache();
        page.locator("summary").click();
        assertTrue(page.locator(".mot").isVisible());
        page.locator("summary").click();
        assertTrue(!page.locator(".mot").isVisible());
        page.locator("summary").click();

        valider("vello");

        verifierLeMotCache();
    }

    private void verifierLeMotCache() {
        assertTrue(page.locator(".adulte").innerText().contains("Ne montrez pas"));
        assertTrue(!page.locator("body").innerText().contains("vélo"));
        assertEquals("Le mot est vélo.", page.locator(".adulte details p").textContent());
    }

    @ParameterizedTest
    @CsvSource({"velo", "VELO", "' vé lo'", "velo."})
    void uneReponseJusteEstConfirmeeAvecLaFormeDeReference(String reponse) {
        jouer("dictee");
        valider(reponse);
        assertEquals("C'est juste !", phrase());
        assertEquals("vélo", page.locator("[data-verdict] .mot").textContent());
        assertEquals(0, page.locator(".champ").count());
    }

    @Test
    void unChampVideOuUneReponseDejaRefuseeNeCoutentRien() {
        jouer("dictee");
        valider("");
        assertEquals("Écris ta réponse, puis appuie sur Valider.", phrase());
        assertEquals(0, page.locator(".refus li").count());

        valider("vello");
        assertEquals("Ce n'est pas ça. Essaie encore.", phrase());
        valider("VEL LO.");
        assertEquals("Tu as déjà essayé cette réponse. Change-la.", phrase());
        assertEquals("VEL LO.", page.locator(".champ").inputValue());
        valider("  ");
        assertEquals("Écris ta réponse, puis appuie sur Valider.", phrase());
        assertEquals("vello", page.locator(".champ").inputValue());

        assertEquals(List.of("vello"), page.locator(".refus span").allTextContents());
        // P0423 : la croix marque le refus, aucun trait ne barre le mot.
        assertEquals("none", page.locator(".refus span")
                .evaluate("e => getComputedStyle(e).textDecorationLine"));
        assertEquals(0, page.locator(".refus s, .refus del, .refus strike").count());
        assertEquals(1, page.locator(".refus li svg").count());
        assertEquals("3 cœurs sur 3", page.locator(".coeurs").getAttribute("aria-label"));
    }

    @Test
    void lesBlocsDeLEcranSuiventLOrdreDeA1() {
        jouer("dictee");
        valider("vello");
        var hauts = List.of("[data-verdict]", ".adulte", "[data-enonce]", ".refus", ".champ", "text=Valider").stream()
                .map(selecteur -> page.locator(selecteur).boundingBox().y)
                .toList();
        assertEquals(hauts.stream().sorted().toList(), hauts);
    }

    @Test
    void laTroisiemeErreurRevelePuisLEcranDeFinMontreLeMot() {
        jouer("dictee");
        valider("vello");
        valider("velot");
        valider("<b>x  y</b>");

        assertEquals("Voici la réponse.", phrase());
        assertEquals("<b>x  y</b>", page.locator(".tapee").innerText());
        assertEquals("vélo", page.locator("[data-verdict] .reponse").textContent());
        assertEquals(0, page.locator(".champ, .refus, [data-verdict] b").count());
        assertTrue(!page.locator("[data-verdict]").innerText().contains("La réponse :"));
        assertTrue(bas("[data-verdict]") <= 640, () -> "bas du verdict a " + bas("[data-verdict]"));

        page.getByText("Continuer").click();
        assertTrue(page.locator(".revisions").textContent().contains("Le mot est vélo."));
        assertEquals("vélo", page.locator(".revisions .reponse").textContent());
    }

    @Test
    void unCalculRevelePrendLaPlaceDuPointDInterrogation() {
        jouer("calcul");
        valider("1");
        valider("10-3");
        valider("il y en a sept");
        assertEquals("3 +\u00a07 = 10", page.locator(".enonce").textContent().strip());
        assertEquals("7", page.locator(".enonce .reponse-placee").textContent());

        page.getByText("Continuer").click();
        assertEquals("3 +\u00a07 = 10", page.locator(".revisions .enonce").textContent().strip());
    }

    @Test
    void unCalculTrouvePrendLaPlaceDuPointDInterrogation() {
        jouer("calcul");
        valider("7");
        assertEquals("3 +\u00a07 = 10", page.locator(".enonce").textContent().strip());
        assertEquals("7", page.locator(".enonce .reponse-placee").textContent());
    }

    /** P0422 : l'énoncé d'un calcul est plus haut que celui d'une dictée. */
    @Test
    void avecDeuxRefusDeVingtChiffresLEnonceEtLeChampActifTiennentDans360Sur360() throws IOException {
        jouer("calcul");
        valider("1".repeat(20));
        valider("2".repeat(20));
        verifierLeClavierOuvert();
    }

    /** M9k et M9l : la fenêtre de 360 x 360 imite le clavier ouvert. */
    @Test
    void avecDeuxRefusDeVingtLettresLEnonceEtLeChampActifTiennentDans360Sur360() throws IOException {
        jouer("dictee");
        valider(LARGE);
        valider(LARGE.replace('m', 'w'));
        verifierLeClavierOuvert();
    }

    private void verifierLeClavierOuvert() throws IOException {
        assertEquals(List.of(), defauts());

        page.setViewportSize(360, 360);
        page.locator(".champ").click();

        double haut = page.locator("[data-enonce]").boundingBox().y;
        assertTrue(haut >= -1, () -> "enonce a " + haut);
        assertTrue(bas(".champ") <= 360, () -> "bas du champ a " + bas(".champ"));
    }

    @Test
    void laToucheEntreeValide() {
        jouer("calcul");
        page.locator(".champ").fill("sept");
        pret();
        page.locator(".champ").press("Enter");
        page.locator(".verdict--juste").waitFor();
    }

    private void jouer(String jeu) {
        page.navigate("http://localhost:" + port + "/jeux");
        page.locator("form[action$='/jeux/" + jeu + "'] button").click();
        page.locator(".champ").waitFor();
        page.evaluate("document.fonts.ready.then(() => true)");
    }

    private void pret() {
        page.locator("#ecran[data-pret]").waitFor();
    }

    private void valider(String reponse) {
        page.locator(".champ").fill(reponse);
        pret();
        page.getByText("Valider", new Page.GetByTextOptions().setExact(true)).click();
        // L'envoi retire data-pret : son retour marque le nouvel écran.
        pret();
    }

    private String phrase() {
        return page.locator(".verdict-phrase span").textContent().replace('\u00a0', ' ');
    }

    private double bas(String selecteur) {
        var boite = page.locator(selecteur).boundingBox();
        return boite.y + boite.height;
    }

    private double taille(String selecteur) {
        return Double.parseDouble(((String) page.locator(selecteur)
                .evaluate("e => getComputedStyle(e).fontSize")).replace("px", ""));
    }

    private List<?> defauts() throws IOException {
        try (var flux = getClass().getResourceAsStream("/controle-ecran.js")) {
            return (List<?>) page.evaluate(new String(flux.readAllBytes(), StandardCharsets.UTF_8));
        }
    }
}
