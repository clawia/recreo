package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.ReducedMotion;
import com.recreo.adapters.content.CatalogueYaml;
import com.recreo.application.Catalogue;
import com.recreo.domain.content.Descripteur;
import com.recreo.domain.content.ItemsEcrits;
import com.recreo.domain.content.Jeu;
import com.recreo.domain.content.Niveau;
import com.recreo.domain.content.Paquet;
import com.recreo.domain.mechanic.Mecanique;
import com.recreo.domain.mechanic.Question;
import com.recreo.domain.mechanic.QuestionAChoix;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

/** M6 : le texte à trou, avec des jeux fictifs et, pour l'écran, tous les jeux à trou servis. */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Import({TexteATrouTest.Jeux.class, ControleEcrans.class})
class TexteATrouTest {

    private static final String JEU = "trou-fictif";
    private static final String LARGEURS = "trou-largeurs";
    private static final String FAUTIF = "trou-fautif";
    private static final Fenetre[] FENETRES = {Fenetre.PORTRAIT_ETROIT, Fenetre.PORTRAIT, Fenetre.PAYSAGE};

    /** Le bas de la phrase et des propositions (M6h), et le nombre de lignes de propositions (T10). */
    private static final String MESURE = """
            () => {
                const bas = (s) => document.querySelector(s).getBoundingClientRect().bottom + window.scrollY;
                return [Math.max(bas('.enonce-carte'), bas('.jeu-reponses')),
                    new Set([...document.querySelectorAll('.jeu-reponses .proposition')]
                        .map((p) => Math.round(p.getBoundingClientRect().top))).size];
            }""";

    @TestConfiguration(proxyBeanMethods = false)
    static class Jeux {

        @Bean
        @Primary
        Catalogue catalogueATrou() {
            var jeux = Stream.concat(
                    new CatalogueYaml("").jeux().stream().filter(jeu -> jeu.mecanique() == Mecanique.TEXTE_A_TROU),
                    Stream.of(
                            jeu(JEU, item("deux", "___, il dort ici.", "donc", "mais"),
                                    item("trois", "Le chat ___ ici.", "dort", "dors", "dorment"),
                                    item("quatre", "Les chats ___ ici.", "dorment", "dort", "dors", "dormez")),
                            jeu(LARGEURS, item("court", "Il y ___.", "a", "avait eu"),
                                    item("long", "Il y ___.", "avait eu", "a")),
                            jeu(FAUTIF, item("fautif", "Très long. ".repeat(100) + "___.", "oui", "non", "si", "où"))))
                    .toList();
            return () -> jeux;
        }

        private static Jeu jeu(String id, Question... items) {
            var paquet = new Paquet(id, new Descripteur("m", Niveau.CP, "d", "c"), List.of(),
                    new ItemsEcrits(List.of(items)));
            return new Jeu(id, id, "Complète.", Optional.empty(), Mecanique.TEXTE_A_TROU, paquet, items.length);
        }

        private static Question item(String id, String enonce, String bonne, String... autres) {
            var propositions = Stream.concat(Stream.of(bonne), Stream.of(autres)).toList();
            return new QuestionAChoix(id, enonce, propositions, List.of(), bonne, Optional.of("Un indice."),
                    Optional.of("Une explication."), Optional.empty(), Optional.empty(), Optional.empty(),
                    Optional.empty(), Optional.empty());
        }
    }

    /** La phrase sans son mot, la phrase complète, la bonne réponse et les fausses. */
    private record Attendu(String trouee, String complete, String bonne, List<String> fausses) {
    }

    private static final Map<String, Attendu> ATTENDUS = new LinkedHashMap<>();
    static {
        ATTENDUS.put(", il", new Attendu(", il dort ici.", "Donc, il dort ici.", "donc", List.of("mais")));
        ATTENDUS.put("Le chat ", new Attendu("Le chat  ici.", "Le chat dort ici.", "dort",
                List.of("dors", "dorment")));
        ATTENDUS.put("Les chats", new Attendu("Les chats  ici.", "Les chats dorment ici.", "dorment",
                List.of("dort", "dors", "dormez")));
    }

    static Playwright playwright;
    static Browser navigateur;

    @LocalServerPort
    int port;

    @Autowired
    Catalogue catalogue;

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
        page = navigateur.newPage(Fenetre.PORTRAIT_ETROIT.options().setReducedMotion(ReducedMotion.REDUCE));
        page.addInitScript(PartieTest.SANS_DELAI_A2);
    }

    @AfterEach
    void fermerLaPage() {
        page.close();
    }

    /** M6a, M6b, M6d à M6f, E1 à E4 et V2 : révélation à la première, deuxième ou troisième erreur. */
    @Test
    void leTrouResteVideJusquALaRevelationDeDeuxATroisOuQuatrePropositions() {
        demarrer();
        for (int numero = 1; numero <= 3; numero++) {
            var attendu = attendu();
            for (int erreur = 1; erreur <= attendu.fausses().size(); erreur++) {
                repondre(attendu.fausses().get(erreur - 1));
                if (erreur < attendu.fausses().size()) {
                    assertEquals(attendu.trouee(), phrase());
                    assertEquals(1, page.locator(".enonce .trou").count());
                    assertEquals("Un indice.", page.locator(".indice").textContent());
                    assertEquals(erreur, page.locator(".proposition--essayee").count());
                    coeurs(4 - numero);
                }
            }
            assertEquals("Voici la réponse.", page.locator(".verdict-phrase span").textContent());
            assertEquals(attendu.complete(), phrase());
            assertEquals(0, page.locator(".enonce .trou").count());
            assertEquals(1, page.locator(".enonce .reponse-placee").count());
            assertEquals(attendu.bonne(), page.locator(".proposition--juste .proposition-texte").textContent(),
                    "la liste garde le texte du paquet");
            assertEquals("Une explication.", page.locator(".explication").textContent());
            coeurs(3 - numero);
            continuer();
        }
    }

    /** M6a et E5 : la réponse est confirmée dans sa phrase. */
    @Test
    void laBonneReponsePrendLaPlaceDuTrouSurSaQuestion() {
        demarrer();
        for (int numero = 1; numero <= 3; numero++) {
            var attendu = attendu();
            repondre(attendu.bonne());
            assertEquals("C'est juste !", page.locator(".verdict-phrase span").textContent().replace('\u00a0', ' '));
            assertEquals(attendu.complete(), phrase());
            assertEquals("Une explication.", page.locator(".explication").textContent());
            assertEquals("Question " + numero + " sur 3", page.locator(".avancement").textContent());
            continuer();
        }
        assertEquals("Tu as trouvé 3 questions du premier coup.", page.locator(".trouvees").textContent());
    }

    /** M6g : un emplacement nommé, de la largeur de la plus longue proposition quel que soit le mot juste. */
    @Test
    void leTrouALaMemeLargeurQuelQueSoitLeMotJuste() {
        var largeurs = new ArrayList<Double>();
        for (int rang = 0; rang < 2; rang++) {
            aller("/controle/" + LARGEURS + "/" + rang + "/AVANT");
            var trou = page.locator(".trou");
            assertEquals("mot à trouver", trou.getAttribute("aria-label"));
            assertEquals("img", trou.getAttribute("role"));
            largeurs.add(trou.boundingBox().width);
        }
        assertEquals(largeurs.get(0), largeurs.get(1));
        // P0820 : le trou reste dans la ligne de sa phrase.
        assertEquals("inline-grid", page.locator(".trou").evaluate("t => getComputedStyle(t).display"));
        var mot = (Number) page.evaluate("""
                () => {
                    const pinceau = document.createElement('canvas').getContext('2d');
                    pinceau.font = getComputedStyle(document.querySelector('.trou')).font;
                    return pinceau.measureText('avait eu').width;
                }""");
        assertTrue(largeurs.getFirst() >= mot.doubleValue(), largeurs + " pour " + mot);
    }

    /** M6h et T10, sur les jeux servis et le fictif : chaque item, dans chaque état, aux trois fenêtres. */
    @Test
    void laPhraseEtSesPropositionsSontVisiblesSansDefiler() {
        var jeux = catalogue.jeux().stream()
                .filter(jeu -> !jeu.id().equals(FAUTIF) && !jeu.id().equals(LARGEURS)).toList();
        assertTrue(jeux.stream().anyMatch(jeu -> !jeu.id().equals(JEU)), "aucun jeu à trou servi");
        var ecarts = new ArrayList<String>();

        for (var jeu : jeux) {
            ecarts.addAll(mesurer(jeu));
        }

        assertEquals(List.of(), ecarts.stream().limit(40).toList(), ecarts.size() + " écarts");
    }

    /** Cas fautifs : une phrase trop haute, puis quatre propositions sur une ligne à 640 px. */
    @Test
    void leControleVoitUnePhraseTropHauteEtQuatrePropositionsSurUneLigne() {
        var fautif = catalogue.jeux().stream().filter(jeu -> jeu.id().equals(FAUTIF)).findFirst().orElseThrow();
        var trop = mesurer(fautif);
        assertTrue(trop.stream().anyMatch(e -> e.startsWith("trou-fautif fautif 1024 AVANT : bas")), trop::toString);

        page.onLoad(chargee -> chargee.addStyleTag(new Page.AddStyleTagOptions()
                .setContent(".choix--trou.choix--4 { display: flex; }")));
        var enLigne = mesurer(fautif);
        assertTrue(enLigne.contains("trou-fautif fautif 640 AVANT : 1 ligne(s) de propositions"), enLigne::toString);
    }

    private List<String> mesurer(Jeu jeu) {
        var ecarts = new ArrayList<String>();
        var questions = ControleEcrans.questions(jeu);
        for (int rang : IntStream.range(0, questions.size()).toArray()) {
            var question = (QuestionAChoix) questions.get(rang);
            for (var etat : ControleEcrans.etats(question)) {
                aller("/controle/" + jeu.id() + "/" + rang + "/" + etat);
                for (var fenetre : FENETRES) {
                    fenetre.appliquer(page);
                    var mesure = (List<?>) page.evaluate(MESURE);
                    var ou = jeu.paquet().id() + " " + question.id() + " " + fenetre.largeur + " " + etat + " : ";
                    double bas = ((Number) mesure.get(0)).doubleValue();
                    if (bas > fenetre.basLimite) {
                        ecarts.add(ou + "bas " + bas);
                    }
                    int lignes = ((Number) mesure.get(1)).intValue();
                    if (lignes != (question.propositions().size() == 4 && fenetre.largeur < 700 ? 2 : 1)) {
                        ecarts.add(ou + lignes + " ligne(s) de propositions");
                    }
                }
            }
        }
        return ecarts;
    }

    private void demarrer() {
        aller("/jeux");
        page.locator("form[action$='/jeux/" + JEU + "'] button").click();
        page.locator("#ecran[data-pret]").waitFor();
    }

    private Attendu attendu() {
        var lue = phrase();
        return ATTENDUS.entrySet().stream().filter(e -> lue.startsWith(e.getKey())).findFirst().orElseThrow()
                .getValue();
    }

    private String phrase() {
        return page.locator("[data-enonce] .enonce").textContent().strip();
    }

    private void repondre(String mot) {
        page.locator("button.proposition[value='" + mot + "']").click();
        page.locator("#ecran[data-pret]").waitFor();
    }

    private void continuer() {
        page.getByText("Continuer", new Page.GetByTextOptions().setExact(true)).click();
        page.locator("#ecran[data-pret]").waitFor();
    }

    private void coeurs(int restants) {
        assertEquals(restants, page.locator(".coeur--plein").count());
    }

    private void aller(String chemin) {
        assertEquals(200, page.navigate("http://localhost:" + port + chemin).status());
        page.evaluate("document.fonts.ready.then(() => true)");
    }
}
