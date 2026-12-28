package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.ReducedMotion;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Import;

/** D3 à D6 et E7 sur le gabarit commun, aux deux fenêtres d'audit. */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Import(EssaiEcrans.class)
class EcranTest {

    static Playwright playwright;
    static Browser navigateur;
    static String controle;

    @LocalServerPort
    int port;

    Page page;

    @BeforeAll
    static void ouvrirLeNavigateur() throws IOException {
        try (var script = EcranTest.class.getResourceAsStream("/controle-ecran.js")) {
            controle = new String(script.readAllBytes(), StandardCharsets.UTF_8);
        }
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

    static Stream<Arguments> ecrans() {
        return aux("carte", "rouleaux-ligne", "rouleaux-colonne", "erreur", "revelation", "juste", "support",
                "saisie", "zones", "fin", "quitter", "jeux");
    }

    static Stream<Arguments> questionsSansSupport() {
        return aux("carte", "rouleaux-ligne", "rouleaux-colonne");
    }

    static Stream<Arguments> verdicts() {
        return aux("erreur", "revelation", "juste");
    }

    private static Stream<Arguments> aux(String... cas) {
        return Stream.of(cas).flatMap(c -> Stream.of(Arguments.of(c, 360, 640), Arguments.of(c, 744, 551)));
    }

    @ParameterizedTest
    @MethodSource("ecrans")
    void rienNEstCoupeNiSuperpose(String cas, int largeur, int hauteur) {
        ouvrir(cas, largeur, hauteur);
        assertEquals(List.of(), defauts());
        var replis = page.locator("summary").all();
        replis.forEach(repli -> repli.click());
        assertEquals(List.of(), defauts(), "details ouverts");
    }

    @ParameterizedTest
    @MethodSource("questionsSansSupport")
    void laQuestionEtSesPropositionsSontVisiblesSansDefiler(String cas, int largeur, int hauteur) {
        ouvrir(cas, largeur, hauteur);
        assertTrue(page.locator(".enonce").textContent().length() >= 80);
        assertEquals(3, page.locator(".proposition").count());
        assertTrue(bas(".enonce-carte") <= hauteur && bas(".jeu-reponses") <= hauteur,
                () -> bas(".enonce-carte") + " et " + bas(".jeu-reponses"));
    }

    @ParameterizedTest
    @MethodSource("verdicts")
    void leVerdictEtSonBoutonSontVisiblesSansDefiler(String cas, int largeur, int hauteur) {
        ouvrir(cas, largeur, hauteur);
        assertTrue(bas(".verdict") <= hauteur, () -> "bas du verdict a " + bas(".verdict"));
    }

    static Stream<Arguments> fautes() {
        return Stream.of(
                Arguments.of("cible de", "<button style='width:40px;height:48px'></button>"),
                Arguments.of("cibles trop proches", "<button style='width:60px;height:60px'>a</button>"
                        + "<button style='width:60px;height:60px;margin-left:4px'>b</button>"),
                Arguments.of("defilement horizontal", "<div style='width:400px;height:9px'>a</div>"),
                Arguments.of("mot coupe", "<p style='width:40px;overflow-wrap:anywhere'>anticonstitution</p>"),
                Arguments.of("contenu masque", "<p style='height:10px;overflow:hidden'>un<br>deux</p>"),
                Arguments.of("texte sorti de son bloc", "<p style='width:40px;white-space:nowrap'>une longue phrase</p>"),
                // La coupure permise à la réponse tapée ne s'étend pas à ce qui l'entoure.
                Arguments.of("mot coupe", "<p style='width:40px;overflow-wrap:anywhere'>"
                        + "<s data-coupure-permise>aa</s> anticonstitution</p>"),
                Arguments.of("contenu masque", "<input style='width:60px;height:48px' value='une longue reponse'>"),
                Arguments.of("cible de", "<input style='width:200px;height:40px'>"),
                Arguments.of("image absente", "<img src='data:,' alt='x' style='width:60px;height:60px'>"),
                Arguments.of("superposition", "<p>dessus</p><p style='margin-top:-40px'>dessous</p>"),
                Arguments.of("texte de 15", "<p style='font-size:15px'>petit</p>"),
                Arguments.of("texte de 22 px, 24 attendus",
                        "<div class='jeu'><p class='enonce' style='font-size:22px'>a</p></div>"),
                Arguments.of("texte de 24 px, 28 attendus",
                        "<span class='proposition-texte' style='font-size:24px'>loup</span>"),
                Arguments.of("verdict a ", "<div data-verdict style='margin-top:620px'>bas</div>"));
    }

    @ParameterizedTest
    @MethodSource("fautes")
    void leControleDetecteUneFaute(String attendu, String html) {
        page = navigateur.newPage(new Browser.NewPageOptions().setViewportSize(360, 640));
        page.setContent("<body style='margin:0;font:20px sans-serif'>" + html);
        var lus = defauts();
        assertTrue(lus.stream().anyMatch(d -> d.startsWith(attendu)), lus::toString);
    }

    private void ouvrir(String cas, int largeur, int hauteur) {
        page = navigateur.newPage(new Browser.NewPageOptions()
                .setViewportSize(largeur, hauteur)
                .setReducedMotion(ReducedMotion.REDUCE));
        assertEquals(200, page.navigate("http://localhost:" + port + "/essai/" + cas).status());
        page.evaluate("document.fonts.ready.then(() => true)");
    }

    private List<String> defauts() {
        var lus = new ArrayList<String>();
        ((List<?>) page.evaluate(controle)).forEach(d -> lus.add((String) d));
        return lus;
    }

    private double bas(String selecteur) {
        var boite = page.locator(selecteur).boundingBox();
        return boite.y + boite.height;
    }
}
