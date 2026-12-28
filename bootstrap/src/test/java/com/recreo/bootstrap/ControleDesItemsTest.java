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
 * R13 et ADR-0002 : tous les items de tous les jeux du catalogue, avant réponse, avec l'indice et à la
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
