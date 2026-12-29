package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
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
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

/**
 * R13 et ADR-0007 : tous les items de tous les jeux du catalogue, avant réponse, avec l'indice et à la
 * révélation, aux deux fenêtres. La liste vient du catalogue : un paquet ajouté est contrôlé sans rien écrire.
 */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Import({ControleDesItemsTest.Jeux.class, ControleEcrans.class})
class ControleDesItemsTest {

    private static final int NAVIGATEURS = 4;
    private static final int[][] FENETRES = {{360, 640}, {744, 551}};

    /** Un jeu fait pour être refusé : un mot plus large que l'écran. */
    private static final String FAUTIF = "fautif";

    @TestConfiguration(proxyBeanMethods = false)
    static class Jeux {

        @Bean
        @Primary
        Catalogue catalogueControle() {
            var item = new QuestionAChoix("item-0", "Énoncé", List.of("m".repeat(60), "non"), false, "non",
                    Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(),
                    Optional.empty(), Optional.empty());
            var paquet = new Paquet(FAUTIF, new Descripteur("m", Niveau.CP, "d", "c"), List.of(),
                    new ItemsEcrits(List.of(item)));
            var jeux = Stream.of(
                    new CatalogueYaml("").jeux().stream(),
                    new CatalogueYaml("/fictif").jeux().stream(),
                    Stream.of(new Jeu(FAUTIF, "Fautif", "Choisis.", Optional.empty(), Mecanique.CHOIX, paquet, 1)))
                    .flatMap(flux -> flux)
                    .toList();
            return () -> jeux;
        }
    }

    private record Affichage(String ou, String chemin, int largeur, int hauteur) {
    }

    @LocalServerPort
    int port;

    @Autowired
    Catalogue catalogue;

    @Test
    void aucunItemNEstCoupeNiSuperpose() throws Exception {
        var jeux = catalogue.jeux().stream().filter(jeu -> !jeu.id().equals(FAUTIF)).toList();
        var affichages = affichages(jeux);
        int attendu = 0;
        for (var jeu : jeux) {
            var questions = ControleEcrans.questions(jeu);
            assertFalse(questions.isEmpty(), jeu.paquet().id() + " ne donne aucun item");
            attendu += questions.stream().mapToInt(q -> ControleEcrans.etats(q).size()).sum() * FENETRES.length;
        }
        var controles = new AtomicInteger();

        var defauts = controler(affichages, controles);

        assertEquals(attendu, controles.get(), "affichages contrôlés");
        assertEquals(List.of(), defauts.stream().limit(40).toList(), defauts.size() + " défauts");
    }

    @Test
    void unDefautEstNommeParPaquetItemLargeurEtEtat() throws Exception {
        var fautifs = catalogue.jeux().stream().filter(jeu -> jeu.id().equals(FAUTIF)).toList();

        var defauts = controler(affichages(fautifs), new AtomicInteger());

        for (var ou : List.of("fautif item-0 360 AVANT", "fautif item-0 744 REVELATION")) {
            assertTrue(defauts.stream().anyMatch(d -> d.startsWith(ou)), () -> ou + " absent de " + defauts);
        }
    }

    /** D6 sur le contenu servi et fictif : sans support ni image, tout tient à 360 x 640. */
    @Test
    void lesQuestionsSansSupportTiennentSansDefiler() {
        var trop = new ArrayList<String>();
        int lus = 0;
        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage(new Browser.NewPageOptions()
                    .setViewportSize(360, 640)
                    .setReducedMotion(ReducedMotion.REDUCE));
            for (var jeu : catalogue.jeux()) {
                var questions = ControleEcrans.questions(jeu);
                for (int rang = 0; rang < questions.size(); rang++) {
                    if (jeu.id().equals(FAUTIF) || !(questions.get(rang) instanceof QuestionAChoix choix)
                            || !sansSupport(choix)) {
                        continue;
                    }
                    page.navigate("http://localhost:" + port + "/controle/" + jeu.id() + "/" + rang + "/AVANT");
                    page.evaluate("document.fonts.ready.then(() => true)");
                    var reponses = page.locator(".jeu-reponses").boundingBox();
                    lus++;
                    if (reponses.y + reponses.height > 640) {
                        trop.add(jeu.paquet().id() + " " + choix.id() + " : " + (reponses.y + reponses.height));
                    }
                }
            }
        }
        assertTrue(lus > 500, "items lus : " + lus);
        assertEquals(List.of(), trop);
    }

    /**
     * P1 et P0401 : un paquet lu en entier par l'adulte, à propositions de 6 caractères au plus, a ses rouleaux
     * côte à côte, de 84 px (A3), à 8 px d'écart (D4), chaque proposition sur une ligne à 28 px (D3).
     */
    @Test
    void lesPaquetsLusAPropositionsCourtesOntLeursRouleauxCoteACote() {
        var ecarts = new ArrayList<String>();
        int lus = 0;
        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage(new Browser.NewPageOptions()
                    .setReducedMotion(ReducedMotion.REDUCE));
            for (var jeu : catalogue.jeux()) {
                if (jeu.id().equals(FAUTIF)
                        || !ControleEcrans.questions(jeu).stream().allMatch(ControleDesItemsTest::lueEtCourte)) {
                    continue;
                }
                for (var affichage : affichages(List.of(jeu))) {
                    page.setViewportSize(affichage.largeur(), affichage.hauteur());
                    page.navigate("http://localhost:" + port + affichage.chemin());
                    page.evaluate("document.fonts.ready.then(() => true)");
                    var mesure = (String) page.evaluate("""
                            () => {
                                const boites = [...document.querySelectorAll('.rouleaux .proposition')]
                                    .map((p) => p.getBoundingClientRect());
                                const textes = [...document.querySelectorAll('.rouleaux .proposition-texte')];
                                const lignes = textes.map((t) => {
                                    const plage = document.createRange();
                                    plage.selectNodeContents(t);
                                    return plage.getClientRects().length;
                                });
                                return [
                                    'hauts ' + new Set(boites.map((b) => Math.round(b.top))).size,
                                    'hauteurs ' + [...new Set(boites.map((b) => Math.round(b.height)))],
                                    'ecarts ' + [...new Set(boites.slice(1)
                                        .map((b, i) => Math.round(b.left - boites[i].right)))],
                                    'lignes ' + [...new Set(lignes)],
                                    'taille ' + [...new Set(textes.map((t) => getComputedStyle(t).fontSize))],
                                ].join(', ');
                            }""");
                    lus++;
                    if (!mesure.equals("hauts 1, hauteurs 84, ecarts 8, lignes 1, taille 28px")) {
                        ecarts.add(affichage.ou() + " : " + mesure);
                    }
                }
            }
        }
        assertTrue(lus > 0, "aucun paquet lu à propositions courtes");
        assertEquals(List.of(), ecarts.stream().limit(40).toList(), ecarts.size() + " écarts");
    }

    private static boolean lueEtCourte(Question question) {
        return question instanceof QuestionAChoix choix && choix.texteAVoixHaute().isPresent()
                && !choix.propositionsEnImages()
                && choix.propositions().stream().allMatch(p -> p.length() <= 6);
    }

    private static boolean sansSupport(QuestionAChoix question) {
        return question.texteSupport().isEmpty() && question.tableau().isEmpty() && question.illustration().isEmpty()
                && !question.propositionsEnImages() && question.enonce().length() <= 80
                && question.propositions().size() == 3
                && question.propositions().stream().allMatch(p -> p.length() <= 12);
    }

    private static List<Affichage> affichages(List<Jeu> jeux) {
        var affichages = new ArrayList<Affichage>();
        for (var jeu : jeux) {
            var questions = ControleEcrans.questions(jeu);
            for (int rang = 0; rang < questions.size(); rang++) {
                for (var etat : ControleEcrans.etats(questions.get(rang))) {
                    for (var fenetre : FENETRES) {
                        affichages.add(new Affichage(
                                jeu.paquet().id() + " " + questions.get(rang).id() + " " + fenetre[0] + " " + etat,
                                "/controle/" + jeu.id() + "/" + rang + "/" + etat, fenetre[0], fenetre[1]));
                    }
                }
            }
        }
        return affichages;
    }

    /** Playwright n'est pas partageable entre fils : chacun a le sien. */
    private List<String> controler(List<Affichage> affichages, AtomicInteger controles) throws Exception {
        String script;
        try (var flux = getClass().getResourceAsStream("/controle-ecran.js")) {
            script = new String(flux.readAllBytes(), StandardCharsets.UTF_8);
        }
        var file = new ConcurrentLinkedQueue<>(affichages);
        var defauts = new ConcurrentLinkedQueue<String>();
        try (var fils = Executors.newFixedThreadPool(NAVIGATEURS)) {
            var travaux = new ArrayList<Future<?>>();
            for (int i = 0; i < NAVIGATEURS; i++) {
                travaux.add(fils.submit(() -> {
                    visiter(file, script, defauts, controles);
                    return null;
                }));
            }
            for (var travail : travaux) {
                travail.get();
            }
        }
        return defauts.stream().sorted().toList();
    }

    private void visiter(Queue<Affichage> file, String script, Queue<String> defauts, AtomicInteger controles)
            throws IOException {
        try (var playwright = Playwright.create()) {
            var navigateur = playwright.chromium().launch();
            var page = navigateur.newPage(new Browser.NewPageOptions().setReducedMotion(ReducedMotion.REDUCE));
            for (var affichage = file.poll(); affichage != null; affichage = file.poll()) {
                controler(page, affichage, script, defauts);
                controles.incrementAndGet();
            }
        }
    }

    private void controler(Page page, Affichage affichage, String script, Queue<String> defauts) {
        page.setViewportSize(affichage.largeur(), affichage.hauteur());
        var reponse = page.navigate("http://localhost:" + port + affichage.chemin());
        if (reponse.status() != 200) {
            defauts.add(affichage.ou() + " : réponse " + reponse.status());
            return;
        }
        // La police embarquée (D2) est chargée avant la mesure.
        page.evaluate("document.fonts.ready.then(() => true)");
        ((List<?>) page.evaluate(script)).forEach(defaut -> defauts.add(affichage.ou() + " : " + defaut));
    }
}
