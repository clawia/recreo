package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.FormData;
import com.microsoft.playwright.options.RequestOptions;
import com.recreo.application.Catalogue;
import com.recreo.domain.content.Descripteur;
import com.recreo.domain.content.ItemsEcrits;
import com.recreo.domain.content.Jeu;
import com.recreo.domain.content.Niveau;
import com.recreo.domain.content.Paquet;
import com.recreo.domain.mechanic.Mecanique;
import com.recreo.domain.mechanic.Question;
import com.recreo.domain.mechanic.QuestionAChoix;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;
import java.util.stream.IntStream;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

/** Tests d'acceptation des écrans d'une partie (E1 à E5, E9 à E11, V5 à V7, A2, A8), avec des jeux fictifs. */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Import(PartieTest.JeuxFictifs.class)
class PartieTest {

    @TestConfiguration(proxyBeanMethods = false)
    static class JeuxFictifs {

        @Bean
        @Primary
        Catalogue catalogueFictif() {
            var jeux = List.of(
                    jeu("trois-cp", Niveau.CP, 12, "juste", "faux-a", "faux-b"),
                    jeu("trois-cm1", Niveau.CM1, 12, "juste", "faux-a", "faux-b"),
                    jeu("deux-cp", Niveau.CP, 2, "juste", "faux-a"),
                    jeu("deux-cm1", Niveau.CM1, 2, "juste", "faux-a"),
                    jeu("trois-cm2", Niveau.CM2, 12, "juste", "faux-a", "faux-b"),
                    jeu("deux-cm2", Niveau.CM2, 2, "juste", "faux-a"));
            return () -> jeux;
        }

        private static Jeu jeu(String id, Niveau niveau, int questions, String... propositions) {
            var items = IntStream.range(0, questions).<Question>mapToObj(i -> new QuestionAChoix("item-" + i,
                    "Énoncé " + i, List.of(propositions), List.of(), "juste", Optional.of("Un indice."),
                    Optional.of("Une explication."), Optional.empty(), Optional.empty(), Optional.empty(),
                    Optional.empty(), Optional.empty())).toList();
            var paquet = new Paquet(id, new Descripteur("m", niveau, "d", "c"), List.of(), new ItemsEcrits(items));
            return new Jeu(id, "Jeu " + id, "Choisis.", Optional.empty(), Mecanique.CHOIX, paquet, 20);
        }
    }

    /** V6 et E6 : aucun écran ne les écrit. */
    static final Pattern INTERDITS = Pattern.compile("(?i)perdu|game over|plus de c|presque|bravo|dommage");

    /**
     * P0404 : la minuterie d'A2 ramenée à 0 dans les parties qui ne la mesurent pas. Le délai reste gardé par
     * unAppuiTropTotEstIgnore et GestesTest, qui n'emploient pas ce script.
     */
    static final String SANS_DELAI_A2 = """
            const minuterie = window.setTimeout.bind(window);
            window.setTimeout = (fonction, delai, ...reste) => minuterie(fonction, delai === 500 ? 0 : delai, ...reste);
            """;

    static final String REPOS = "!document.querySelector('.htmx-request, .htmx-settling, .htmx-added')";

    static Playwright playwright;
    static Browser navigateur;

    @LocalServerPort
    int port;

    BrowserContext contexte;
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
        contexte = navigateur.newContext(new Browser.NewContextOptions().setViewportSize(640, 1024));
        contexte.addInitScript(SANS_DELAI_A2);
        page = contexte.newPage();
    }

    @AfterEach
    void fermerLaPage() {
        contexte.close();
    }

    /** P1169 : une adresse copiée n'ouvre pas la partie d'un autre navigateur. */
    @Test
    void lIdentifiantDeSessionNEstJamaisDansLAdresse() {
        var requete = contexte.request();
        var reponse = requete.post("http://localhost:" + port + "/jeux/trois-cp",
                RequestOptions.create().setMaxRedirects(0));
        assertEquals("/partie", URI.create(reponse.headers().get("location")).getPath());

        var session = contexte.cookies().getFirst().value;
        contexte.clearCookies();
        var copiee = requete.get("http://localhost:" + port + "/partie;jsessionid=" + session);
        assertFalse(copiee.text().contains("Énoncé"), "la partie s'ouvre sans son cookie");
    }

    @ParameterizedTest
    @ValueSource(strings = {"trois-cp", "trois-cm1", "trois-cm2"})
    void avecTroisPropositionsErreurPuisRevelation(String jeu) {
        demarrer(jeu);
        assertEquals(0, page.locator("[data-verdict]").count());
        assertEquals("3 cœurs sur 3", coeurs());

        repondre("faux-a");
        assertEquals("Ce n'est pas ça. Essaie encore. Un indice.", verdict());
        assertTrue(proposition("faux-a").isDisabled());
        assertEquals("faux-a, déjà essayée", proposition("faux-a").getAttribute("aria-label"));
        assertTrue(proposition("faux-a").textContent().contains("Essayé"));
        assertTrue(proposition("juste").isEnabled());
        assertEquals("3 cœurs sur 3", coeurs());

        repondre("faux-b");
        assertEquals("Voici la réponse. La réponse : juste Une explication. Continuer", verdict());
        assertEquals("juste, la bonne réponse", proposition("juste").getAttribute("aria-label"));
        assertTrue(proposition("juste").isDisabled());
        assertEquals("2 cœurs sur 3", coeurs());
        assertEquals(2, page.locator(".coeur--plein").count());
        assertEquals(1, page.locator(".coeur--vide").count());

        continuer();
        assertEquals("Question 2 sur 10", page.locator(".avancement").textContent());
        assertEquals(0, page.locator("[data-verdict]").count());
    }

    @ParameterizedTest
    @ValueSource(strings = {"deux-cp", "deux-cm1", "deux-cm2"})
    void avecDeuxPropositionsLIndiceAccompagneLaRevelation(String jeu) {
        demarrer(jeu);
        repondre("faux-a");
        assertEquals("Voici la réponse. La réponse : juste Un indice. Une explication. Continuer", verdict());
        assertEquals("2 cœurs sur 3", coeurs());
    }

    @Test
    void uneBonneReponseEstConfirmeeSurSaPropreQuestion() {
        demarrer("trois-cp");
        var enonce = page.locator(".enonce").textContent();
        repondre("juste");
        assertEquals("C'est juste ! Une explication. Continuer", verdict());
        assertEquals(enonce, page.locator(".enonce").textContent());
        assertEquals(0, page.locator(".jeu-reponses button:enabled").count());
    }

    @ParameterizedTest
    @CsvSource({"trois-cp, 10", "trois-cm1, 10", "trois-cm2, 10", "deux-cp, 2"})
    void unePartieSeJoueJusquAuBilan(String jeu, int total) {
        demarrer(jeu);
        var enonces = new ArrayList<String>();
        for (int numero = 1; numero <= total; numero++) {
            assertEquals("Question " + numero + " sur " + total, page.locator(".avancement").textContent());
            enonces.add(page.locator(".enonce").textContent());
            if (numero == 1) {
                repondre("faux-a");
                if (total > 2) {
                    repondre("faux-b");
                }
            } else {
                repondre("juste");
            }
            continuer();
        }
        assertEquals(total, enonces.stream().distinct().count());
        assertEquals("La partie est finie", page.locator("h1").textContent());
        int trouvees = total - 1;
        assertEquals("Tu as trouvé " + trouvees + (trouvees > 1 ? " questions" : " question") + " du premier coup.",
                page.locator(".trouvees").textContent());
        assertEquals("Tu as joué " + total + " questions.", page.locator(".jouees").textContent());
        assertEquals(List.of(enonces.getFirst() + " La réponse : juste"), textes(".revisions li"));
        assertFalse(Pattern.compile("\\d\\s*(/|%|points?)").matcher(page.locator("#ecran").innerText()).find());

        page.getByText("Rejouer").click();
        assertEquals("Question 1 sur " + total, page.locator(".avancement").textContent());
        assertEquals("3 cœurs sur 3", coeurs());
    }

    @ParameterizedTest
    @ValueSource(strings = {"trois-cm1", "trois-cm2"})
    void auCm1EtAuCm2TroisRevelationsMenentAuBilan(String jeu) {
        demarrer(jeu);
        for (int i = 0; i < 3; i++) {
            repondre("faux-a");
            repondre("faux-b");
            assertEquals("Voici la réponse.", page.locator("[data-verdict] .verdict-phrase span").textContent());
            continuer();
        }
        assertEquals("Tu n’as trouvé aucune question du premier coup.", page.locator(".trouvees").textContent());
        assertEquals("Tu as joué 3 questions.", page.locator(".jouees").textContent());
        assertEquals(3, page.locator(".revisions li").count());
        sansMotInterdit();
    }

    @Test
    void quitterDemandeUneConfirmation() {
        demarrer("trois-cp");
        repondre("faux-a");
        var enonce = page.locator(".enonce").textContent();

        page.getByText("Quitter").click();
        assertEquals("Tu veux arrêter la partie ?", normalise(page.locator("h1").textContent()));
        page.keyboard().press("Escape");
        page.getByText("Continuer à jouer").click();
        assertEquals(enonce, page.locator(".enonce").textContent());
        assertTrue(proposition("faux-a").isDisabled());

        page.getByText("Quitter").click();
        page.locator("button", new Page.LocatorOptions().setHasText("Arrêter la partie")).click();
        assertEquals("recreo", page.locator("h1").textContent());
        page.navigate(adresse("/partie"));
        sessionPerdue();
    }

    @Test
    void uneSessionPerdueMeneAuxJeux() {
        demarrer("trois-cp");
        contexte.clearCookies();
        repondre("juste");
        sessionPerdue();
        page.getByText("Les jeux").click();
        assertEquals("recreo", page.locator("h1").textContent());
    }

    @Test
    void unEnvoiPerimeNeCouteRien() {
        demarrer("trois-cp");
        var valeurs = page.locator("#ecran").getAttribute("hx-vals");
        var partie = valeurs.substring(valeurs.indexOf(":\"") + 2, valeurs.lastIndexOf('"'));
        repondre("faux-a");
        // Le second appui d'un double appui porte le nombre d'essais de l'écran précédent.
        var rendu = envoyer("/partie/reponse", partie, 1, 0, "faux-b");
        assertTrue(rendu.contains("3 cœurs sur 3"), rendu);
        envoyer("/partie/reponse", "autre-partie", 1, 1, "faux-b");
        envoyer("/partie/reponse", partie, 2, 1, "faux-b");
        envoyer("/partie/suite", partie, 1, 1, "");
        page.reload();
        assertEquals("3 cœurs sur 3", coeurs());
        assertEquals("Question 1 sur 10", page.locator(".avancement").textContent());
        assertTrue(proposition("faux-b").isEnabled());
    }

    @Test
    void unAppuiTropTotEstIgnore() {
        // Une page sans le script : ici le délai est ce qu'on mesure.
        contexte.close();
        contexte = navigateur.newContext(new Browser.NewContextOptions().setViewportSize(640, 1024));
        page = contexte.newPage();
        page.clock().install();
        demarrer("trois-cp");
        page.clock().pauseAt(System.currentTimeMillis() + 60_000);
        page.clock().runFor(1000);
        page.waitForResponse("**/partie/reponse", () -> proposition("faux-a").click());
        page.locator("[data-verdict]").waitFor();
        page.clock().runFor(100);

        proposition("faux-b").click();
        proposition("juste").press("Enter");
        proposition("juste").press(" ");
        page.clock().runFor(350);
        assertEquals("Ce n'est pas ça. Essaie encore.", page.locator("[data-verdict] .verdict-phrase span").textContent());
        assertTrue(proposition("faux-b").isEnabled());
        assertEquals(0, page.locator("#ecran[data-pret]").count());

        page.clock().runFor(200);
        assertEquals(1, page.locator("#ecran[data-pret]").count());
        page.waitForResponse("**/partie/reponse", () -> proposition("faux-b").click());
        page.clock().runFor(100);
        page.getByText("Voici la réponse.").waitFor();
    }

    @Test
    void leFocusSuitLeVerdictPuisLEnonce() {
        page.setViewportSize(640, 200);
        demarrer("trois-cp");
        pret();
        proposition("faux-a").focus();
        page.keyboard().press("Enter");
        page.waitForFunction("document.activeElement.hasAttribute('data-verdict')");
        assertEquals(0, ((Number) page.evaluate("window.scrollY")).intValue());

        repondre("juste");
        page.waitForFunction("document.activeElement.hasAttribute('data-verdict')");
        continuer();
        page.waitForFunction("document.activeElement.hasAttribute('data-enonce')");
        assertEquals(0, ((Number) page.evaluate("window.scrollY")).intValue());
    }

    private void demarrer(String jeu) {
        page.navigate(adresse("/jeux"));
        page.getByText("Jeu " + jeu, new Page.GetByTextOptions().setExact(true)).click();
        page.locator(".avancement").waitFor();
    }

    /** A2 : l'écran n'accepte un appui qu'après son délai. */
    private void pret() {
        page.locator("#ecran[data-pret]").waitFor();
    }

    private void repondre(String reponse) {
        pret();
        page.waitForResponse("**/partie/reponse", () -> proposition(reponse).click());
        page.waitForFunction(REPOS);
    }

    private void continuer() {
        pret();
        page.waitForResponse("**/partie/suite", () -> page.locator("[data-verdict] button").click());
        page.waitForFunction(REPOS);
    }

    private Locator proposition(String reponse) {
        return page.locator("button[value='" + reponse + "']");
    }

    private String verdict() {
        sansMotInterdit();
        return normalise(page.locator("[data-verdict]").textContent());
    }

    private String coeurs() {
        return page.locator(".coeurs").getAttribute("aria-label");
    }

    private void sessionPerdue() {
        page.getByText("La partie s'est arrêtée.").waitFor();
        sansMotInterdit();
    }

    private void sansMotInterdit() {
        var texte = page.locator("body").innerText();
        assertFalse(INTERDITS.matcher(texte).find(), texte);
    }

    private List<String> textes(String selecteur) {
        return page.locator(selecteur).allTextContents().stream().map(PartieTest::normalise).toList();
    }

    private static String normalise(String texte) {
        return texte.replaceAll("[\\s\\u00a0]+", " ").strip();
    }

    private String envoyer(String chemin, String partie, int question, int essais, String reponse) {
        var formulaire = FormData.create().set("partie", partie).set("question", question)
                .set("essais", essais).set("reponse", reponse);
        var rendu = page.request().post(adresse(chemin), RequestOptions.create().setForm(formulaire));
        assertEquals(200, rendu.status());
        return rendu.text();
    }

    private String adresse(String chemin) {
        return "http://localhost:" + port + chemin;
    }
}
