package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Request;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.Route;
import com.microsoft.playwright.TimeoutError;
import com.microsoft.playwright.options.ReducedMotion;
import com.recreo.adapters.content.CatalogueYaml;
import com.recreo.application.Catalogue;
import com.recreo.bootstrap.ControleEcrans.EtatMemory;
import com.recreo.domain.content.Descripteur;
import com.recreo.domain.content.ItemsEcrits;
import com.recreo.domain.content.Jeu;
import com.recreo.domain.content.Niveau;
import com.recreo.domain.content.Paquet;
import com.recreo.domain.mechanic.Mecanique;
import com.recreo.domain.mechanic.PlateauMemory;
import com.recreo.domain.mechanic.PlateauMemory.Paire;
import com.recreo.domain.mechanic.Question;
import com.recreo.domain.mechanic.QuestionAAssocier;
import com.recreo.domain.mechanic.QuestionAChoix;
import com.recreo.domain.mechanic.QuestionASuite;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Queue;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;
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
 * R13 et ADR-0009 : tous les items de tous les jeux du catalogue, avant réponse, avec l'indice et à la
 * révélation, aux trois fenêtres d'ADR-0009. La liste vient du catalogue : un paquet ajouté est contrôlé sans rien écrire.
 */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Import({ControleDesItemsTest.Jeux.class, ControleEcrans.class})
class ControleDesItemsTest {

    private static final int NAVIGATEURS = 4;
    private static final Fenetre[] FENETRES = {Fenetre.PORTRAIT_ETROIT, Fenetre.PORTRAIT, Fenetre.PAYSAGE};

    /** Un jeu fait pour être refusé : un mot plus large que l'écran. */
    private static final String FAUTIF = "fautif";
    private static final String MEMORY_FAUTIF = "memory-fautif";

    @TestConfiguration(proxyBeanMethods = false)
    static class Jeux {

        @Bean
        @Primary
        Catalogue catalogueControle() {
            var item = new QuestionAChoix("item-0", "Énoncé", List.of("m".repeat(90), "non"), List.of(), "non",
                    Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(),
                    Optional.empty(), Optional.empty());
            var paquet = new Paquet(FAUTIF, new Descripteur("m", Niveau.CP, "d", "c"), List.of(),
                    new ItemsEcrits(List.of(item)));
            var jeux = Stream.of(
                    new CatalogueYaml("").jeux().stream(),
                    new CatalogueYaml("/fictif").jeux().stream(),
                    new CatalogueYaml("/fictif-plateaux").jeux().stream(),
                    new CatalogueYaml("/fictif-associer").jeux().stream(),
                    new CatalogueYaml("/fictif-memory").jeux().stream(),
                    new CatalogueYaml("/fictif-ordre").jeux().stream(),
                    new CatalogueYaml("/fictif-puzzle").jeux().stream(),
                    new CatalogueYaml("/fictif-denombrer").jeux().stream(),
                    new CatalogueYaml("/fictif-images").jeux().stream(),
                    new CatalogueYaml("/fictif-droite").jeux().stream(),
                    // Le texte à trou de ces fixtures n'est pas contrôlé ici.
                    new CatalogueYaml("/fictif-suites").jeux().stream()
                            .filter(jeu -> jeu.mecanique() != Mecanique.TEXTE_A_TROU),
                    Stream.of(new Jeu(FAUTIF, "Fautif", "Choisis.", Optional.empty(), Mecanique.CHOIX, paquet, 1),
                            memoryFautif()))
                    .flatMap(flux -> flux)
                    .toList();
            return () -> jeux;
        }
    }

    /**
     * P0504 : sur 4 colonnes, un mot trop large pour sa carte est refusé. P0640 : seul le second plateau est
     * fautif.
     */
    private static Jeu memoryFautif() {
        var paquet = new Paquet(MEMORY_FAUTIF, new Descripteur("m", Niveau.CM1, "d", "c"), List.of(),
                new ItemsEcrits(List.of(plateau("plateau-0", "a"), plateau("plateau-1", "anticonstitutionnel"))));
        return new Jeu(MEMORY_FAUTIF, "Fautif", "Retrouve.", Optional.empty(), Mecanique.MEMORY, paquet, 1);
    }

    private static PlateauMemory plateau(String id, String mot) {
        return PlateauMemory.de(id,
                IntStream.range(0, 8).mapToObj(i -> new Paire(mot + i, "b" + i, "lecture " + i)).toList());
    }

    private record Affichage(String ou, String chemin, Fenetre fenetre) {
    }

    @LocalServerPort
    int port;

    @Autowired
    Catalogue catalogue;

    @Test
    void aucunItemNEstCoupeNiSuperpose() throws Exception {
        var jeux = choisis(catalogue.jeux().stream().filter(jeu -> !jeu.id().endsWith(FAUTIF)).toList(),
                System.getProperty("recreo.paquets", ""));
        var affichages = affichages(jeux);
        int attendu = 0;
        for (var jeu : jeux) {
            if (jeu.mecanique() == Mecanique.MEMORY) {
                attendu += ControleEcrans.plateaux(jeu).size() * EtatMemory.values().length * FENETRES.length;
                continue;
            }
            var questions = ControleEcrans.questions(jeu);
            assertFalse(questions.isEmpty(), jeu.paquet().id() + " ne donne aucun item");
            attendu += questions.stream().mapToInt(q -> ControleEcrans.etats(q).size()).sum() * FENETRES.length;
        }
        var controles = new AtomicInteger();

        var defauts = controler(affichages, controles);

        assertEquals(attendu, controles.get(), "affichages contrôlés");
        assertEquals(List.of(), defauts.stream().limit(40).toList(), defauts.size() + " défauts");
    }

    /** En local, -Drecreo.paquets=a,b limite le contrôle à ces paquets. Sans la propriété, tous sont contrôlés. */
    private static List<Jeu> choisis(List<Jeu> jeux, String paquets) {
        if (paquets.isBlank()) {
            return jeux;
        }
        var demandes = Stream.of(paquets.split(",")).map(String::strip).collect(Collectors.toSet());
        var choisis = jeux.stream().filter(jeu -> demandes.contains(jeu.paquet().id())).toList();
        var inconnus = new LinkedHashSet<>(demandes);
        choisis.forEach(jeu -> inconnus.remove(jeu.paquet().id()));
        assertTrue(inconnus.isEmpty(), "paquets absents du catalogue : " + inconnus);
        return choisis;
    }

    @Test
    void seulsLesPaquetsDemandesSontControlesEtUnNomInconnuEstRefuse() {
        var jeux = catalogue.jeux().stream().filter(jeu -> jeu.id().endsWith(FAUTIF)).toList();

        assertEquals(jeux, choisis(jeux, ""));
        assertEquals(List.of(MEMORY_FAUTIF),
                choisis(jeux, " " + MEMORY_FAUTIF).stream().map(Jeu::id).toList());
        assertThrows(AssertionError.class, () -> choisis(jeux, FAUTIF + ",absent"));
    }

    @Test
    void unDefautEstNommeParPaquetItemLargeurEtEtat() throws Exception {
        var fautifs = catalogue.jeux().stream().filter(jeu -> jeu.id().equals(FAUTIF)).toList();

        var defauts = controler(affichages(fautifs), new AtomicInteger());

        for (var ou : List.of("fautif item-0 640 AVANT", "fautif item-0 744 REVELATION",
                "fautif item-0 1024 AVANT")) {
            assertTrue(defauts.stream().anyMatch(d -> d.startsWith(ou)), () -> ou + " absent de " + defauts);
        }
    }

    /** M3a : un memory fautif est nommé par son plateau et son état, en cartes retournées. */
    @Test
    void unMotPlusLargeQueSaCarteEstRefuse() throws Exception {
        var fautifs = catalogue.jeux().stream().filter(jeu -> jeu.id().equals(MEMORY_FAUTIF)).toList();

        var defauts = controler(affichages(fautifs), new AtomicInteger());

        for (var ou : List.of("memory-fautif plateau-1 640 UNE_CARTE", "memory-fautif plateau-1 1024 FIN")) {
            assertTrue(defauts.stream().anyMatch(d -> d.startsWith(ou)), () -> ou + " absent de " + defauts);
        }
    }

    /** D6 sur le contenu servi et fictif : sans support ni image, tout tient au-dessus du bas limite. */
    @Test
    void lesQuestionsSansSupportTiennentSansDefiler() throws Exception {
        var trop = new ConcurrentLinkedQueue<String>();
        var lus = new AtomicInteger();
        var ecrans = new ArrayList<Consumer<Page>>();
        for (var jeu : catalogue.jeux()) {
            var questions = ControleEcrans.questions(jeu);
            for (int rang = 0; rang < questions.size(); rang++) {
                if (jeu.id().equals(FAUTIF) || !(questions.get(rang) instanceof QuestionAChoix choix)
                        || !sansSupport(choix)) {
                    continue;
                }
                var chemin = "/controle/" + jeu.id() + "/" + rang + "/AVANT";
                ecrans.add(page -> {
                    naviguer(page, "http://localhost:" + port + chemin, 30_000);
                    page.evaluate("document.fonts.ready.then(() => true)");
                    lus.incrementAndGet();
                    for (var fenetre : FENETRES) {
                        fenetre.appliquer(page);
                        var question = page.locator(".enonce-carte").boundingBox();
                        var reponses = page.locator(".jeu-reponses").boundingBox();
                        double bas = Math.max(question.y + question.height, reponses.y + reponses.height);
                        if (bas > fenetre.basLimite) {
                            trop.add(jeu.paquet().id() + " " + choix.id() + " " + fenetre.largeur + " : " + bas);
                        }
                    }
                });
            }
        }
        enParallele(ecrans, (page, ecran) -> ecran.accept(page));
        assertTrue(lus.get() > 500, "items lus : " + lus);
        assertEquals(List.of(), trop.stream().sorted().toList());
    }

    /**
     * P1 et P0401 : un paquet lu en entier par l'adulte, à propositions de 6 caractères au plus, a ses rouleaux
     * côte à côte, de 92 px (B3), à 8 px d'écart (D4), chaque proposition sur une ligne à 28 px (D3).
     */
    @Test
    void lesPaquetsLusAPropositionsCourtesOntLeursRouleauxCoteACote() {
        var ecarts = new ArrayList<String>();
        int lus = 0;
        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage(new Browser.NewPageOptions()
                    .setDeviceScaleFactor(Fenetre.ECHELLE)
                    .setReducedMotion(ReducedMotion.REDUCE));
            for (var jeu : catalogue.jeux()) {
                if (jeu.id().equals(FAUTIF) || jeu.mecanique() == Mecanique.MEMORY
                        || !ControleEcrans.questions(jeu).stream().allMatch(ControleDesItemsTest::lueEtCourte)) {
                    continue;
                }
                for (var affichage : affichages(List.of(jeu))) {
                    affichage.fenetre().appliquer(page);
                    naviguer(page, "http://localhost:" + port + affichage.chemin(), 30_000);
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
                    if (!mesure.equals("hauts 1, hauteurs 92, ecarts 8, lignes 1, taille 28px")) {
                        ecarts.add(affichage.ou() + " : " + mesure);
                    }
                }
            }
        }
        assertTrue(lus > 0, "aucun paquet lu à propositions courtes");
        assertEquals(List.of(), ecarts.stream().limit(40).toList(), ecarts.size() + " écarts");
    }

    /** S2-1, Q1 et H1 : le texte et l'œuvre d'un plateau restent affichés dans tous ses états. */
    @Test
    void leSupportDUnPlateauResteAfficheDansTousSesEtats() {
        var absents = new ArrayList<String>();
        int textes = 0;
        int images = 0;
        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage(Fenetre.PAYSAGE.options()
                    .setReducedMotion(ReducedMotion.REDUCE));
            for (var jeu : catalogue.jeux()) {
                var questions = ControleEcrans.questions(jeu);
                for (int rang = 0; rang < questions.size(); rang++) {
                    if (!(questions.get(rang) instanceof QuestionAAssocier plateau)) {
                        continue;
                    }
                    boolean image = plateau.illustration().isPresent();
                    if (plateau.support().isEmpty() && !image) {
                        continue;
                    }
                    for (var etat : ControleEcrans.etats(plateau)) {
                        naviguer(page,
                                "http://localhost:" + port + "/controle/" + jeu.id() + "/" + rang + "/" + etat, 30_000);
                        var lus = page.locator(".plateau-support .support:visible").allTextContents();
                        boolean dessinee = page.locator(".plateau-support img:visible").count() == 1;
                        if (!lus.equals(plateau.support()) || dessinee != image) {
                            absents.add(jeu.paquet().id() + " " + plateau.id() + " " + etat);
                        }
                    }
                    textes += plateau.support().isEmpty() ? 0 : 1;
                    images += image ? 1 : 0;
                }
            }
        }
        assertTrue(textes > 0 && images > 0, "plateaux à texte : " + textes + ", à image : " + images);
        assertEquals(List.of(), absents);
    }

    /** P0414 : sur chaque jeu à question, la consigne est hors de la carte et la question seule est en gras. */
    @Test
    void laConsigneEtLaQuestionSeDistinguent() {
        var confondues = new ArrayList<String>();
        int lus = 0;
        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage(Fenetre.PAYSAGE.options()
                    .setReducedMotion(ReducedMotion.REDUCE));
            for (var jeu : catalogue.jeux()) {
                // Un plateau ou une collection n'a pas de question : la consigne suffit.
                if (jeu.id().equals(FAUTIF) || jeu.mecanique() == Mecanique.MEMORY || jeu.mecanique().enPlateaux()
                        || jeu.mecanique() == Mecanique.DENOMBRER) {
                    continue;
                }
                naviguer(page, "http://localhost:" + port + "/controle/" + jeu.id() + "/0/AVANT", 30_000);
                lus++;
                var distinctes = (Boolean) page.evaluate("""
                        () => {
                            const graisse = (e) => Number(getComputedStyle(e).fontWeight);
                            const consigne = document.querySelector('.jeu .consigne');
                            const enonce = document.querySelector('.jeu .enonce');
                            return !consigne.closest('.enonce-carte') && graisse(consigne) < 700
                                && graisse(enonce) >= 700;
                        }""");
                if (!distinctes) {
                    confondues.add(jeu.id());
                }
            }
        }
        assertTrue(lus > 100, "jeux lus : " + lus);
        assertEquals(List.of(), confondues);
    }

    private static boolean lueEtCourte(Question question) {
        return question instanceof QuestionAChoix choix && choix.texteAVoixHaute().isPresent()
                && !choix.propositionsEnImages()
                && choix.propositions().stream().allMatch(p -> p.length() <= 6);
    }

    private static boolean sansSupport(QuestionAChoix question) {
        return question.texteSupport().isEmpty() && question.supportAnglais().isEmpty()
                && question.tableau().isEmpty() && question.illustration().isEmpty()
                && !question.propositionsEnImages() && question.enonce().length() <= 80
                && question.propositions().size() == 3
                && question.propositions().stream().allMatch(p -> p.length() <= 12);
    }

    private static List<Affichage> affichages(List<Jeu> jeux) {
        var affichages = new ArrayList<Affichage>();
        for (var jeu : jeux) {
            if (jeu.mecanique() == Mecanique.MEMORY) {
                var plateaux = ControleEcrans.plateaux(jeu);
                for (int rang = 0; rang < plateaux.size(); rang++) {
                    for (var etat : EtatMemory.values()) {
                        for (var fenetre : FENETRES) {
                            affichages.add(new Affichage(
                                    jeu.paquet().id() + " " + plateaux.get(rang).id() + " " + fenetre.largeur + " "
                                            + etat,
                                    "/controle/" + jeu.id() + "/memory/" + rang + "/" + etat, fenetre));
                        }
                    }
                }
            }
            var questions = ControleEcrans.questions(jeu);
            for (int rang = 0; rang < questions.size(); rang++) {
                for (var etat : ControleEcrans.etats(questions.get(rang))) {
                    for (var fenetre : FENETRES) {
                        affichages.add(new Affichage(
                                jeu.paquet().id() + " " + questions.get(rang).id() + " " + fenetre.largeur + " "
                                        + etat,
                                "/controle/" + jeu.id() + "/" + rang + "/" + etat, fenetre));
                    }
                }
            }
        }
        return affichages;
    }

    /**
     * Un écran est chargé et joué une fois, puis mesuré aux trois fenêtres : recreo.js ne place rien selon la taille
     * au chargement. CHOISI compare avant et après un geste dans chaque fenêtre : il est rejoué à chacune.
     */
    private List<String> controler(List<Affichage> affichages, AtomicInteger controles) throws Exception {
        var ecrans = affichages.stream()
                .collect(Collectors.groupingBy(
                        a -> a.chemin().endsWith("/CHOISI") ? a.chemin() + a.fenetre() : a.chemin(),
                        LinkedHashMap::new, Collectors.toList()))
                .values();
        var defauts = new ConcurrentLinkedQueue<String>();
        enParallele(ecrans, (page, ecran) -> controler(page, ecran, defauts, controles));
        return defauts.stream().sorted().toList();
    }

    /**
     * Répartit les travaux sur les navigateurs. Playwright n'est pas partageable entre fils : chacun a le sien. La
     * minuterie d'A2 est ramenée à 0 (P0404) : aucun contrôle d'ici ne la mesure.
     */
    private static <T> void enParallele(Collection<T> travaux, BiConsumer<Page, T> travail) throws Exception {
        var file = new ConcurrentLinkedQueue<>(travaux);
        try (var fils = Executors.newFixedThreadPool(NAVIGATEURS)) {
            var lances = new ArrayList<Future<?>>();
            for (int i = 0; i < NAVIGATEURS; i++) {
                lances.add(fils.submit(() -> {
                    try (var playwright = Playwright.create()) {
                        var page = playwright.chromium().launch()
                                .newPage(new Browser.NewPageOptions().setReducedMotion(ReducedMotion.REDUCE)
                                        .setDeviceScaleFactor(Fenetre.ECHELLE));
                        page.addInitScript(PartieTest.SANS_DELAI_A2);
                        for (var suivant = file.poll(); suivant != null; suivant = file.poll()) {
                            travail.accept(page, suivant);
                        }
                    }
                }));
            }
            for (var lance : lances) {
                lance.get();
            }
        }
    }

    private void controler(Page page, List<Affichage> ecran, Queue<String> defauts, AtomicInteger controles) {
        var affichage = ecran.getFirst();
        affichage.fenetre().appliquer(page);
        var reponse = naviguer(page, "http://localhost:" + port + affichage.chemin(), 30_000);
        if (reponse.status() != 200) {
            controles.addAndGet(ecran.size());
            defauts.add(affichage.ou() + " : réponse " + reponse.status());
            return;
        }
        // La police embarquée (D2) est chargée avant la mesure.
        page.evaluate("document.fonts.ready.then(() => true)");
        if (affichage.chemin().endsWith("/MARQUE")) {
            marquer(page, 10);
        } else if (affichage.chemin().endsWith("/REFUS")) {
            marquer(page, 3);
            page.locator("[data-grouper]").dispatchEvent("click");
            assertTrue(page.locator("[data-message=refus]").isVisible(), "paquet refusé");
        } else if (affichage.chemin().endsWith("/PAQUETS")) {
            finirLesPaquets(page);
        } else if (affichage.chemin().endsWith("/PARTIEL")) {
            placer(page, 1);
        } else if (affichage.chemin().endsWith("/COMPLET")) {
            placer(page, Integer.MAX_VALUE);
        } else if (affichage.chemin().endsWith("/CHOISI")) {
            boolean bougeAuChoix = choisirApresUneErreur(page);
            if (page.locator("[data-plateau=ranger]").count() > 0 && bougeALaPose(page)) {
                defauts.add(affichage.ou() + " : le plateau bouge à la pose d'un élément");
            }
            if (bougeAuChoix) {
                defauts.add(affichage.ou() + " : le plateau bouge au choix d'un élément");
            }
            if (page.locator("[data-plateau=relier]").count() > 0) {
                Ordres.mesurer(page, affichage.fenetre()).defauts()
                        .forEach(defaut -> defauts.add(affichage.ou() + " : " + defaut));
                controles.incrementAndGet();
                return;
            }
        }
        if (affichage.chemin().endsWith("/CURSEUR") || affichage.chemin().endsWith("/CURSEUR_ERREUR")) {
            var libres = page.locator("[data-droite] input[type=radio]:enabled");
            libres.first().dispatchEvent("click");
            for (var mesure : ecran) {
                mesure.fenetre().appliquer(page);
                mesure.fenetre().defauts(page)
                        .forEach(defaut -> defauts.add(mesure.ou() + " au premier bout : " + defaut));
            }
            libres.last().dispatchEvent("click");
            assertTrue(page.locator("[data-valider]").isEnabled(), "curseur posé");
        }
        for (var mesure : ecran) {
            mesure.fenetre().appliquer(page);
            mesure.fenetre().defauts(page).forEach(defaut -> defauts.add(mesure.ou() + " : " + defaut));
            controles.incrementAndGet();
        }
    }

    /**
     * P1102 : un délai dépassé nomme les requêtes restées sans fin et les réponses reçues. Rien n'est rejoué.
     */
    private static Response naviguer(Page page, String url, double delai) {
        var sansFin = new LinkedHashSet<Request>();
        var recues = new ArrayList<String>();
        Consumer<Request> partie = sansFin::add;
        Consumer<Request> finie = sansFin::remove;
        Consumer<Response> recue = reponse -> recues.add(reponse.status() + " " + reponse.url());
        page.onRequest(partie);
        page.onRequestFinished(finie);
        page.onRequestFailed(finie);
        page.onResponse(recue);
        try {
            return page.navigate(url, new Page.NavigateOptions().setTimeout(delai));
        } catch (TimeoutError e) {
            throw new AssertionError("navigation vers " + url + " ; requêtes sans fin : "
                    + sansFin.stream().map(Request::url).toList() + " ; réponses reçues : " + recues, e);
        } finally {
            page.offRequest(partie);
            page.offRequestFinished(finie);
            page.offRequestFailed(finie);
            page.offResponse(recue);
        }
    }

    /** P1102, cas fautif : une feuille de style qui ne répond jamais est nommée. */
    @Test
    void unDelaiDeNavigationDepasseNommeLaRequeteSansFin() {
        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage();
            page.route("**/*", route -> {
                if (!route.request().url().endsWith("bloquee.css")) {
                    route.fulfill(new Route.FulfillOptions().setContentType("text/html")
                            .setBody("<link rel='stylesheet' href='bloquee.css'>"));
                }
            });

            var erreur = assertThrows(AssertionError.class, () -> naviguer(page, "http://essai.test/", 1_000));

            assertTrue(erreur.getMessage().contains("requêtes sans fin : [http://essai.test/bloquee.css]"),
                    erreur::getMessage);
            assertTrue(erreur.getMessage().contains("200 http://essai.test/"), erreur::getMessage);
        }
    }

    /** Marque les {@code combien} premiers objets seuls. */
    private static void marquer(Page page, int combien) {
        var seuls = page.locator("[data-objet]:not(.objet--groupe)");
        for (int i = 0; i < combien; i++) {
            seuls.nth(i).dispatchEvent("click");
        }
    }

    private static void finirLesPaquets(Page page) {
        while (page.locator("[data-objet]:not(.objet--groupe)").count() >= 10) {
            marquer(page, 10);
            page.locator("[data-grouper]").dispatchEvent("click");
        }
        assertEquals(3, page.locator("[data-nombre]:enabled").count(), "nombres actifs");
    }

    /**
     * Ce que le contrôle commun ne voit pas d'une collection : M11e (aucune ligne complète de 5 ou 10), M11f (rien
     * ne bouge au groupement) et M11k (bas limite à l'arrivée, puis paquets finis).
     */
    private static List<String> defautsDUneCollection(Page page, Fenetre fenetre) {
        var defauts = new ArrayList<String>();
        var colonnes = ((Number) page.evaluate("""
                () => {
                    const hauts = [...document.querySelectorAll('[data-objet]')]
                        .map((o) => Math.round(o.getBoundingClientRect().top));
                    return hauts.filter((h) => h === hauts[0]).length;
                }""")).intValue();
        if (colonnes == 5 || colonnes == 10) {
            defauts.add("lignes de " + colonnes);
        }
        var bas = """
                (selecteur) => Math.max(...[...document.querySelectorAll(selecteur)]
                    .filter((e) => e.checkVisibility({visibilityProperty: true}))
                    .map((e) => e.getBoundingClientRect().bottom + window.scrollY))""";
        var arrivee = ((Number) page.evaluate(bas, ".denombrement .consigne, [data-objet], [data-grouper]"))
                .doubleValue();
        if (arrivee > fenetre.basLimite) {
            defauts.add("collection a " + Math.round(arrivee) + " px pour " + fenetre.basLimite);
        }
        var positions = """
                () => JSON.stringify([...document.querySelectorAll('.case, [data-grouper], [data-paquet], [data-nombre]')]
                    .map((e) => e.getBoundingClientRect())
                    .map((r) => [r.x, r.y, r.width, r.height].map(Math.round)))""";
        var avant = page.evaluate(positions);
        finirLesPaquets(page);
        if (!avant.equals(page.evaluate(positions))) {
            defauts.add("la collection bouge au groupement");
        }
        var finis = ((Number) page.evaluate(bas, "[data-paquet], [data-objet], [data-nombre]")).doubleValue();
        if (finis > fenetre.basLimite) {
            defauts.add("nombres a " + Math.round(finis) + " px pour " + fenetre.basLimite);
        }
        return defauts;
    }

    @Test
    void lesCollectionsTiennentSansDefilerEtRienNyBouge() {
        var defauts = new ArrayList<String>();
        int lus = 0;
        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage(new Browser.NewPageOptions()
                    .setDeviceScaleFactor(Fenetre.ECHELLE)
                    .setReducedMotion(ReducedMotion.REDUCE));
            for (var jeu : catalogue.jeux()) {
                if (jeu.mecanique() != Mecanique.DENOMBRER) {
                    continue;
                }
                var questions = ControleEcrans.questions(jeu);
                for (int rang = 0; rang < questions.size(); rang++) {
                    for (var fenetre : FENETRES) {
                        fenetre.appliquer(page);
                        naviguer(page,
                                "http://localhost:" + port + "/controle/" + jeu.id() + "/" + rang + "/AVANT", 30_000);
                        page.evaluate("document.fonts.ready.then(() => true)");
                        lus++;
                        var ou = jeu.paquet().id() + " " + questions.get(rang).id() + " " + fenetre.largeur + " : ";
                        defautsDUneCollection(page, fenetre).forEach(d -> defauts.add(ou + d));
                    }
                }
            }
        }
        assertTrue(lus >= 3 * FENETRES.length, "collections lues : " + lus);
        assertEquals(List.of(), defauts);
    }

    /** Cas fautifs d'une collection : des lignes de 10, des objets trop bas, une case qui bouge au groupement. */
    @Test
    void leControleVoitDesDizainesUneCollectionTropBasseEtUnPaquetQuiPousse() {
        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage(new Browser.NewPageOptions()
                    .setDeviceScaleFactor(Fenetre.ECHELLE)
                    .setReducedMotion(ReducedMotion.REDUCE));
            Fenetre.PAYSAGE.appliquer(page);
            naviguer(page, "http://localhost:" + port + "/controle/collections-fictives/0/AVANT", 30_000);
            page.addStyleTag(new Page.AddStyleTagOptions().setContent("""
                    .collection { grid-template-columns: repeat(10, 48px) !important; padding-top: 500px; }
                    .case:has(.objet--groupe) { margin-top: 4px; }"""));

            var defauts = defautsDUneCollection(page, Fenetre.PAYSAGE);

            for (var attendu : List.of("lignes de 10", "collection a ", "la collection bouge au groupement",
                    "nombres a ")) {
                assertTrue(defauts.stream().anyMatch(d -> d.startsWith(attendu)), () -> attendu + " : " + defauts);
            }
        }
    }

    /** E10 : l'écran de fin, avec toutes les collections à revoir. */
    @Test
    void lEcranDeFinDesCollectionsNEstNiCoupeNiSuperpose() {
        var defauts = new ArrayList<String>();
        int lus = 0;
        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage(new Browser.NewPageOptions()
                    .setDeviceScaleFactor(Fenetre.ECHELLE)
                    .setReducedMotion(ReducedMotion.REDUCE));
            for (var jeu : catalogue.jeux()) {
                if (jeu.mecanique() != Mecanique.DENOMBRER) {
                    continue;
                }
                for (var fenetre : FENETRES) {
                    fenetre.appliquer(page);
                    naviguer(page, "http://localhost:" + port + "/controle/" + jeu.id() + "/fin", 30_000);
                    page.evaluate("document.fonts.ready.then(() => true)");
                    lus++;
                    fenetre.defauts(page).forEach(d -> defauts.add(jeu.id() + " " + fenetre.largeur + " : " + d));
                }
            }
        }
        assertTrue(lus > 0, "aucun jeu à dénombrer");
        assertEquals(List.of(), defauts);
    }

    /**
     * P0610 : après une erreur, l'enfant choisit un élément. La croix est ensuite posée sur toutes les cibles, pour
     * voir chaque nom avec elle, quelle que soit l'erreur jouée. Rend vrai si le choix a déplacé quelque chose.
     */
    private static boolean choisirApresUneErreur(Page page) {
        page.locator("#ecran[data-pret]").waitFor();
        var places = """
                () => JSON.stringify([...document.querySelectorAll('.cible-titre, [data-element], [data-valider]')]
                    .map((e) => e.getBoundingClientRect())
                    .map((r) => [r.x, r.y, r.width, r.height]))""";
        var avant = page.evaluate(places);
        page.locator("[data-place] > [data-element]").first().dispatchEvent("click");
        assertEquals(1, page.locator(".element--choisi").count(), "élément choisi");
        var apres = page.evaluate(places);
        page.evaluate("() => document.querySelectorAll('[data-cible]')"
                + ".forEach((cible) => cible.classList.add('cible--refusee'))");
        return !avant.equals(apres);
    }

    /**
     * P0880 et G8 : après une erreur, chaque élément de la réserve est posé sur la première place libre qui le
     * reçoit. Rend vrai si une place, une case de la réserve ou « Valider » s'est déplacé.
     */
    private static boolean bougeALaPose(Page page) {
        var places = """
                () => JSON.stringify([...document.querySelectorAll('.casier, .reserve > .place, [data-valider]')]
                    .map((e) => e.getBoundingClientRect())
                    .map((r) => [r.x, r.y + window.scrollY, r.width, r.height].map(Math.round)))""";
        var avant = page.evaluate(places);
        boolean bouge = false;
        var libre = page.locator(".casier:not(.cible--refusee):not(:has([data-element])) > [data-placer]");
        for (var rang : page.locator("[data-place] > [data-element]").all().stream()
                .map(e -> e.getAttribute("data-element")).toList()) {
            var element = page.locator("[data-place] > [data-element='" + rang + "']");
            if (!element.getAttribute("class").contains("element--choisi")) {
                element.dispatchEvent("click");
            }
            if (libre.count() > 0) {
                libre.first().dispatchEvent("click");
                bouge |= !avant.equals(page.evaluate(places));
            }
        }
        return bouge;
    }

    /** P0880, cas fautif : une place qui ne compte pas la marque s'élargit à la pose. */
    @Test
    void leControleVoitUnePlaceQuiSElargitALaPose() {
        var jeu = catalogue.jeux().stream()
                .filter(j -> j.paquet().id().equals("cp-phrase-fictive"))
                .findFirst().orElseThrow();
        var affichage = new Affichage("fautif", "/controle/" + jeu.id() + "/0/CHOISI", Fenetre.PAYSAGE);
        var defauts = new ConcurrentLinkedQueue<String>();
        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage(new Browser.NewPageOptions()
                    .setDeviceScaleFactor(Fenetre.ECHELLE)
                    .setReducedMotion(ReducedMotion.REDUCE));
            page.onLoad(chargee -> chargee.addStyleTag(new Page.AddStyleTagOptions()
                    .setContent(".suite .gabarit::after { display: none; }")));
            controler(page, List.of(affichage), defauts, new AtomicInteger());
        }
        assertTrue(defauts.contains("fautif : le plateau bouge à la pose d'un élément"), defauts::toString);
    }

    /** Cas fautifs de l'état « élément choisi après une erreur » : une croix sur le nom, un élément qui descend. */
    @Test
    void leControleVoitUneCroixSurUnNomEtUnPlateauQuiBougeAuChoix() {
        var jeu = catalogue.jeux().stream()
                .filter(j -> ControleEcrans.questions(j).getFirst() instanceof QuestionAAssocier plateau
                        && plateau.forme() == QuestionAAssocier.Forme.RELIER)
                .findFirst().orElseThrow();
        var affichage = new Affichage("fautif", "/controle/" + jeu.id() + "/0/CHOISI", Fenetre.PAYSAGE);
        var defauts = new ConcurrentLinkedQueue<String>();
        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage(new Browser.NewPageOptions()
                    .setDeviceScaleFactor(Fenetre.ECHELLE)
                    .setReducedMotion(ReducedMotion.REDUCE));
            page.onLoad(chargee -> chargee.addStyleTag(new Page.AddStyleTagOptions().setContent("""
                    .cible-titre > .icone { top: 0; bottom: auto; right: calc(50% - 10px); }
                    .element--choisi { margin-top: 6px; }""")));
            controler(page, List.of(affichage), defauts, new AtomicInteger());
        }
        assertTrue(defauts.stream().anyMatch(d -> d.contains("superposition") && d.contains("cible-nom")),
                defauts::toString);
        assertTrue(defauts.contains("fautif : le plateau bouge au choix d'un élément"), defauts::toString);
    }

    /** P0612 : 8 px au moins entre la consigne d'un plateau et le bloc « Adulte ». */
    @Test
    void laConsigneDUnPlateauNeTouchePasLeBlocAdulte() {
        var ecarts = new ArrayList<String>();
        int lus = 0;
        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage(new Browser.NewPageOptions()
                    .setDeviceScaleFactor(Fenetre.ECHELLE)
                    .setReducedMotion(ReducedMotion.REDUCE));
            for (var jeu : catalogue.jeux()) {
                if (jeu.mecanique() != Mecanique.ASSOCIER || jeu.consigneAdulte().isEmpty()) {
                    continue;
                }
                for (var fenetre : FENETRES) {
                    fenetre.appliquer(page);
                    naviguer(page, "http://localhost:" + port + "/controle/" + jeu.id() + "/0/AVANT", 30_000);
                    page.evaluate("document.fonts.ready.then(() => true)");
                    lus++;
                    var ecart = ((Number) page.evaluate("""
                            () => {
                                const adulte = document.querySelector('.plateau-consigne .adulte');
                                return adulte.getBoundingClientRect().top
                                    - adulte.previousElementSibling.getBoundingClientRect().bottom;
                            }""")).doubleValue();
                    if (ecart < 7.5) {
                        ecarts.add(jeu.paquet().id() + " " + fenetre.largeur + " : " + ecart);
                    }
                }
            }
        }
        assertTrue(lus > 0, "aucun plateau avec une consigne pour l'adulte");
        assertEquals(List.of(), ecarts);
    }

    /** P0614 : à l'écran de fin, un dessin à recompter a la taille qu'il avait dans la réserve. */
    @Test
    void lesDessinsDeLaFinOntLaTailleDeLaReserve() {
        var ecarts = new ArrayList<String>();
        int lus = 0;
        var dessine = """
                (selecteur) => {
                    const image = document.querySelector(selecteur);
                    const boite = image.getBoundingClientRect();
                    const echelle = Math.min(boite.width / image.naturalWidth, boite.height / image.naturalHeight);
                    return Math.round(image.naturalWidth * echelle);
                }""";
        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage(new Browser.NewPageOptions()
                    .setDeviceScaleFactor(Fenetre.ECHELLE)
                    .setReducedMotion(ReducedMotion.REDUCE));
            for (var jeu : catalogue.jeux()) {
                if (jeu.mecanique() != Mecanique.ASSOCIER || !aDesDessins(jeu)) {
                    continue;
                }
                for (var fenetre : FENETRES) {
                    fenetre.appliquer(page);
                    naviguer(page, "http://localhost:" + port + "/controle/" + jeu.id() + "/0/AVANT", 30_000);
                    page.evaluate("document.fonts.ready.then(() => true)");
                    var source = page.locator(".reserve img").first().getAttribute("src");
                    var enJeu = page.evaluate(dessine, ".reserve img[src='" + source + "']");
                    naviguer(page, "http://localhost:" + port + "/controle/" + jeu.id() + "/fin", 30_000);
                    page.evaluate("document.fonts.ready.then(() => true)");
                    var aLaFin = page.evaluate(dessine, ".vignette[src='" + source + "']");
                    lus++;
                    if (!enJeu.equals(aLaFin)) {
                        ecarts.add(jeu.paquet().id() + " " + fenetre.largeur + " : " + enJeu + " puis " + aLaFin);
                    }
                }
            }
        }
        assertTrue(lus > 0, "aucun plateau dessiné");
        assertEquals(List.of(), ecarts);
    }

    private static boolean aDesDessins(Jeu jeu) {
        return ControleEcrans.questions(jeu).getFirst() instanceof QuestionAAssocier plateau
                && plateau.elements().stream().anyMatch(e -> e.image()
                        .map(image -> !image.id().startsWith("oeuvre-")).orElse(false));
    }

    /**
     * Pose jusqu'à {@code combien} éléments en appuyant comme l'enfant : en classer tous dans la première
     * catégorie, le pire cas, en relier chacun dans sa case.
     */
    private static void placer(Page page, int combien) {
        page.locator("#ecran[data-pret]").waitFor();
        boolean unParCible = page.locator("[data-plateau=classer]").count() == 0;
        // Une suite peut laisser des tuiles en trop : ses places bornent alors la pose.
        int aPoser = Math.min(combien, page.locator("[data-place] > [data-element]").count());
        if (unParCible) {
            aPoser = Math.min(aPoser, page.locator("[data-placer]").count());
        }
        for (int i = 0; i < aPoser; i++) {
            // Sans position, deux appuis successifs au même endroit seraient pris pour un seul (B8).
            page.locator("[data-place] > [data-element]").first().dispatchEvent("click");
            page.locator("[data-placer]").nth(unParCible ? i : 0).dispatchEvent("click");
        }
        assertEquals(aPoser, page.locator("[data-depot] > [data-element]:not(:disabled)").count(), "éléments posés");
    }

    /**
     * M2m : plateau vide, tout se voit sans défiler, sauf phrases, images d'œuvres et support. Une scène dessinée
     * n'est pas exemptée (PO6). Un plateau à relier
     * est mesuré dans tous les ordres de ses cibles (P0611).
     */
    @Test
    void lesPlateauxVidesTiennentSansDefiler() throws Exception {
        var trop = new ConcurrentLinkedQueue<String>();
        var lus = new AtomicInteger();
        var ecrans = new ArrayList<Consumer<Page>>();
        for (var jeu : catalogue.jeux()) {
            var questions = ControleEcrans.questions(jeu);
            for (int rang = 0; rang < questions.size(); rang++) {
                if (!(questions.get(rang) instanceof QuestionAAssocier plateau) || exempte(plateau)) {
                    continue;
                }
                var chemin = "/controle/" + jeu.id() + "/" + rang + "/AVANT";
                ecrans.add(page -> {
                    naviguer(page, "http://localhost:" + port + chemin, 30_000);
                    page.evaluate("document.fonts.ready.then(() => true)");
                    lus.incrementAndGet();
                    for (var fenetre : FENETRES) {
                        fenetre.appliquer(page);
                        double bas;
                        if (plateau.forme() == QuestionAAssocier.Forme.RELIER) {
                            var ordres = Ordres.mesurer(page, fenetre);
                            assertEquals(factorielle(plateau.cibles().size()), ordres.ordres(), "ordres mesurés");
                            bas = ordres.bas();
                        } else {
                            bas = ((Number) page.evaluate("""
                                    (plateau) => Math.max(...[...document.querySelectorAll(plateau)]
                                        .map((e) => e.getBoundingClientRect().bottom + window.scrollY))""",
                                    Ordres.PLATEAU)).doubleValue();
                        }
                        if (bas > fenetre.basLimite) {
                            trop.add(jeu.paquet().id() + " " + plateau.id() + " " + fenetre.largeur + " : " + bas);
                        }
                    }
                });
            }
        }
        enParallele(ecrans, (page, ecran) -> ecran.accept(page));
        assertTrue(lus.get() >= 5, "plateaux lus : " + lus);
        assertEquals(List.of(), trop.stream().sorted().toList());
    }

    /** Ce que le contrôle commun ne voit pas d'une suite : bas limite (G8), taille des places, ligne d'un mot (M4c). */
    private static final String SUITE = """
            (basLimite) => {
                const defauts = [];
                const boites = (selecteur) => [...document.querySelectorAll(selecteur)]
                    .map((e) => e.getBoundingClientRect());
                const places = boites('.casier');
                for (const [mesure, nom] of [['width', 'largeur'], ['height', 'hauteur']]) {
                    const lues = new Set(places.map((b) => Math.round(b[mesure])));
                    if (lues.size > 1) {
                        defauts.push(`places de ${nom} inégale : ${[...lues]}`);
                    }
                }
                if (document.querySelector('.suite--mot') && new Set(places.map((b) => Math.round(b.top))).size > 1) {
                    defauts.push('places sur plusieurs lignes');
                }
                const longs = [...document.querySelectorAll('[data-nom]')].some((e) => e.dataset.nom.length > 20);
                const bas = Math.max(...boites('.suite .consigne, .suite-enonce, .bout, .casier, [data-element], '
                    + '[data-valider], .restants').map((b) => b.bottom + window.scrollY));
                if (!longs && bas > basLimite) {
                    defauts.push(`plateau a ${Math.round(bas)} px pour ${basLimite}`);
                }
                return defauts;
            }""";

    /** Poser une tuile ne change la taille d'aucune place et ne déplace ni place ni « Valider » (G8). */
    private static List<String> defautsDUneSuite(Page page, Fenetre fenetre) {
        var defauts = new ArrayList<String>();
        ((List<?>) page.evaluate(SUITE, fenetre.basLimite)).forEach(d -> defauts.add((String) d));
        var positions = """
                () => JSON.stringify([...document.querySelectorAll('.casier, [data-valider]')]
                    .map((e) => e.getBoundingClientRect())
                    .map((r) => [r.x, r.y, r.width, r.height].map(Math.round)))""";
        var vide = page.evaluate(positions);
        placer(page, Integer.MAX_VALUE);
        if (!vide.equals(page.evaluate(positions))) {
            defauts.add("le plateau bouge a la pose");
        }
        return defauts;
    }

    @Test
    void lesPlacesDUneSuiteOntLaMemeTailleEtLePlateauVideTient() throws Exception {
        var defauts = new ConcurrentLinkedQueue<String>();
        var lus = new AtomicInteger();
        var ecrans = new ArrayList<Consumer<Page>>();
        for (var jeu : catalogue.jeux()) {
            var questions = ControleEcrans.questions(jeu);
            for (int rang = 0; rang < questions.size(); rang++) {
                if (!(questions.get(rang) instanceof QuestionASuite)) {
                    continue;
                }
                for (var fenetre : FENETRES) {
                    var chemin = "/controle/" + jeu.id() + "/" + rang + "/AVANT";
                    var ou = jeu.paquet().id() + " " + questions.get(rang).id() + " " + fenetre.largeur + " : ";
                    ecrans.add(page -> {
                        fenetre.appliquer(page);
                        naviguer(page, "http://localhost:" + port + chemin, 30_000);
                        page.evaluate("document.fonts.ready.then(() => true)");
                        lus.incrementAndGet();
                        defautsDUneSuite(page, fenetre).forEach(d -> defauts.add(ou + d));
                    });
                }
            }
        }
        enParallele(ecrans, (page, ecran) -> ecran.accept(page));
        assertTrue(lus.get() >= 3 * FENETRES.length, "plateaux lus : " + lus);
        assertEquals(List.of(), defauts.stream().sorted().toList());
    }

    /** Cas fautifs d'une suite : une place plus grande, un plateau trop bas, une place qui grandit à la pose. */
    @Test
    void leControleVoitUnePlaceInegaleUnPlateauTropBasEtUnPlateauQuiBouge() {
        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage(new Browser.NewPageOptions()
                    .setDeviceScaleFactor(Fenetre.ECHELLE)
                    .setReducedMotion(ReducedMotion.REDUCE));
            Fenetre.PAYSAGE.appliquer(page);
            naviguer(page, "http://localhost:" + port + "/controle/rang-fictif/0/AVANT", 30_000);
            page.addStyleTag(new Page.AddStyleTagOptions().setContent("""
                    .casier:first-child { padding-top: 20px; }
                    .casiers { align-items: start; justify-content: start; grid-template-columns: 120px !important;
                        grid-auto-columns: 96px; }
                    .suite-places { padding-top: 400px; }
                    .depot:has(.element) { padding-bottom: 30px; }"""));

            var defauts = defautsDUneSuite(page, Fenetre.PAYSAGE);

            for (var attendu : List.of("places de hauteur inégale", "plateau a ", "le plateau bouge a la pose")) {
                assertTrue(defauts.stream().anyMatch(d -> d.startsWith(attendu)), () -> attendu + " : " + defauts);
            }
        }
    }

    /** Cas fautifs d'un mot : des places sur deux lignes (M4c), un énoncé qui pousse le plateau trop bas (G8). */
    @Test
    void leControleVoitUnMotSurDeuxLignesEtUnEnonceTropHaut() {
        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage(new Browser.NewPageOptions()
                    .setDeviceScaleFactor(Fenetre.ECHELLE)
                    .setReducedMotion(ReducedMotion.REDUCE));
            Fenetre.PORTRAIT_ETROIT.appliquer(page);
            naviguer(page, "http://localhost:" + port + "/controle/mot-long-fictif/0/AVANT", 30_000);
            page.addStyleTag(new Page.AddStyleTagOptions().setContent("""
                    .casiers { max-width: 400px; }
                    .suite-enonce { min-height: 900px; }"""));

            var defauts = defautsDUneSuite(page, Fenetre.PORTRAIT_ETROIT);

            for (var attendu : List.of("places sur plusieurs lignes", "plateau a ")) {
                assertTrue(defauts.stream().anyMatch(d -> d.startsWith(attendu)), () -> attendu + " : " + defauts);
            }
        }
    }

    /** Cas fautif de P0841 et P0843 : une colonne d'énoncé de 240 px en paysage. */
    @Test
    void leControleVoitUneColonneDEnonceTropEtroite() {
        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage(Fenetre.PAYSAGE.options()
                    .setReducedMotion(ReducedMotion.REDUCE));
            for (var cas : List.of(new String[] {"mot-long-fictif", "traditionnellement", "texte sorti de son bloc"},
                    new String[] {"devinette-fictif", "changer de forme", "plateau a "})) {
                naviguer(page, "http://localhost:" + port + "/controle/" + cas[0] + "/" + rang(cas[0], cas[1])
                        + "/AVANT", 30_000);
                page.addStyleTag(new Page.AddStyleTagOptions().setContent("""
                        .suite--mot { grid-template-columns: 240px minmax(0, 1fr) 300px !important; }"""));
                page.evaluate("document.fonts.ready.then(() => true)");

                var defauts = new ArrayList<String>();
                Fenetre.PAYSAGE.defauts(page).forEach(d -> defauts.add(String.valueOf(d)));
                defauts.addAll(defautsDUneSuite(page, Fenetre.PAYSAGE));

                assertTrue(defauts.stream().anyMatch(d -> d.startsWith(cas[2])), () -> cas[2] + " : " + defauts);
            }
        }
    }

    /** Le rang, dans le tirage du contrôle, du plateau dont l'énoncé contient ce texte. */
    private int rang(String id, String texte) {
        var questions = ControleEcrans.questions(catalogue.jeux().stream()
                .filter(jeu -> jeu.id().equals(id)).findFirst().orElseThrow());
        return IntStream.range(0, questions.size()).filter(i -> questions.get(i).enonce().contains(texte))
                .findFirst().orElseThrow();
    }

    /**
     * P0770 : poser le dernier élément, qui vide le message des restants, ne fait remonter ni les cibles ni
     * « Valider ».
     */
    private static boolean lesCiblesBougentALaPose(Page page) {
        var hauts = """
                () => JSON.stringify([...document.querySelectorAll('.cibles, [data-valider]')]
                    .map((e) => Math.round(e.getBoundingClientRect().top)))""";
        var vide = page.evaluate(hauts);
        placer(page, Integer.MAX_VALUE);
        return !vide.equals(page.evaluate(hauts));
    }

    @Test
    void lesCiblesNeRemontentPasALaDernierePose() throws Exception {
        var bougent = new ConcurrentLinkedQueue<String>();
        var lus = new AtomicInteger();
        var ecrans = new ArrayList<Consumer<Page>>();
        for (var jeu : catalogue.jeux()) {
            var questions = ControleEcrans.questions(jeu);
            for (int rang = 0; rang < questions.size(); rang++) {
                if (!(questions.get(rang) instanceof QuestionAAssocier plateau)) {
                    continue;
                }
                var chemin = "/controle/" + jeu.id() + "/" + rang + "/AVANT";
                ecrans.add(page -> {
                        Fenetre.PAYSAGE.appliquer(page);
                        naviguer(page, "http://localhost:" + port + chemin, 30_000);
                        page.evaluate("document.fonts.ready.then(() => true)");
                        lus.incrementAndGet();
                        if (lesCiblesBougentALaPose(page)) {
                            bougent.add(jeu.paquet().id() + " " + plateau.id());
                        }
                });
            }
        }
        enParallele(ecrans, (page, ecran) -> ecran.accept(page));
        assertTrue(lus.get() >= 5, "plateaux lus : " + lus);
        assertEquals(List.of(), bougent.stream().sorted().toList());
    }

    /** Cas fautif : sans hauteur gardée au message, la ligne du haut rétrécit. */
    @Test
    void leControleVoitDesCiblesQuiRemontent() {
        var jeu = catalogue.jeux().stream()
                .filter(j -> ControleEcrans.questions(j).getFirst() instanceof QuestionAAssocier)
                .findFirst().orElseThrow();
        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage(Fenetre.PAYSAGE.options()
                    .setReducedMotion(ReducedMotion.REDUCE));
            naviguer(page, "http://localhost:" + port + "/controle/" + jeu.id() + "/0/AVANT", 30_000);
            // Un message assez haut pour fixer la hauteur de la première ligne, quelle que soit la consigne.
            page.addStyleTag(new Page.AddStyleTagOptions().setContent("""
                    .restants { min-height: 0 !important; line-height: 8; }"""));

            assertTrue(lesCiblesBougentALaPose(page));
        }
    }

    /**
     * Cas fautif de P0802 : un gabarit sur une ligne ne mesure pas l'élément de 20 caractères qui passe à la ligne
     * dans la réserve, et « Valider » monte quand il la quitte.
     */
    @Test
    void leControleVoitUnGabaritDeReserveQuiNePassePasALaLigne() {
        var jeu = catalogue.jeux().stream().filter(j -> j.id().equals("colonne-fictive")).findFirst().orElseThrow();
        var questions = ControleEcrans.questions(jeu);
        int rang = IntStream.range(0, questions.size())
                .filter(i -> ((QuestionASuite) questions.get(i)).suite().attendue().contains("Maman amène un melon"))
                .findFirst().orElseThrow();
        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage(new Browser.NewPageOptions()
                    .setDeviceScaleFactor(Fenetre.ECHELLE)
                    .setReducedMotion(ReducedMotion.REDUCE));
            Fenetre.PORTRAIT_ETROIT.appliquer(page);
            naviguer(page, "http://localhost:" + port + "/controle/" + jeu.id() + "/" + rang + "/AVANT", 30_000);
            page.addStyleTag(new Page.AddStyleTagOptions()
                    .setContent(".suite--colonne .reserve .gabarit { white-space: nowrap; }"));
            page.evaluate("document.fonts.ready.then(() => true)");

            var defauts = defautsDUneSuite(page, Fenetre.PORTRAIT_ETROIT);

            assertTrue(defauts.contains("le plateau bouge a la pose"), defauts::toString);
        }
    }

    /**
     * P0894 : une police un peu plus large, comme d'un système à l'autre, fait passer à la ligne la tuile de 20
     * caractères posée en colonne. La place doit avoir cette taille dès l'arrivée : à 0,3 px par lettre elle tient
     * sur une ligne, à 1 px sur deux.
     */
    @Test
    void uneTuilePlusLargeNeFaitPasBougerUnPlateauEnColonne() {
        var affichage = new Affichage("large", "/controle/colonne-fictive/3/CHOISI", Fenetre.PAYSAGE);
        try (var playwright = Playwright.create()) {
            for (var espacement : List.of("0.3px", "1px")) {
                var page = playwright.chromium().launch().newPage(new Browser.NewPageOptions()
                        .setDeviceScaleFactor(Fenetre.ECHELLE)
                        .setReducedMotion(ReducedMotion.REDUCE));
                page.onLoad(chargee -> chargee.addStyleTag(new Page.AddStyleTagOptions()
                        .setContent(".element, .gabarit { letter-spacing: " + espacement + "; }")));
                var defauts = new ConcurrentLinkedQueue<String>();

                controler(page, List.of(affichage), defauts, new AtomicInteger());

                assertFalse(defauts.contains("large : le plateau bouge à la pose d'un élément"),
                        () -> espacement + " : " + defauts);
            }
        }
    }

    private static int factorielle(int n) {
        return n < 2 ? 1 : n * factorielle(n - 1);
    }

    private static boolean exempte(QuestionAAssocier plateau) {
        if (plateau.illustration().isPresent()) {
            return plateau.illustration().get().id().startsWith("oeuvre-");
        }
        return !plateau.support().isEmpty() || plateau.elements().stream().anyMatch(e -> e.image()
                        .map(image -> image.id().startsWith("oeuvre-"))
                        .orElse(e.texte().length() > 20));
    }

    /** PO6 : une scène dessinée est mesurée, une œuvre reste exemptée. Une scène trop haute dépasse. */
    @Test
    void uneSceneDessineeNEstPasExemptee() {
        var jeu = catalogue.jeux().stream().filter(j -> j.id().equals("scene-fictive")).findFirst().orElseThrow();
        var dessinee = (QuestionAAssocier) ControleEcrans.questions(jeu).getFirst();
        assertFalse(exempte(dessinee), "scène dessinée exemptée");
        var oeuvre = catalogue.jeux().stream()
                .flatMap(j -> ControleEcrans.questions(j).stream())
                .filter(q -> q instanceof QuestionAAssocier p && p.illustration()
                        .map(image -> image.id().startsWith("oeuvre-")).orElse(false))
                .map(QuestionAAssocier.class::cast).findFirst().orElseThrow();
        assertTrue(exempte(oeuvre), "œuvre non exemptée");

        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage(Fenetre.PAYSAGE.options()
                    .setReducedMotion(ReducedMotion.REDUCE));
            naviguer(page, "http://localhost:" + port + "/controle/scene-fictive/0/AVANT", 30_000);
            page.evaluate("document.fonts.ready.then(() => true)");
            assertTrue(basDuPlateau(page) <= Fenetre.PAYSAGE.basLimite, () -> "bas a " + basDuPlateau(page));
            page.addStyleTag(new Page.AddStyleTagOptions()
                    .setContent(".oeuvre-du-plateau { height: 600px !important; }"));
            assertTrue(basDuPlateau(page) > Fenetre.PAYSAGE.basLimite, () -> "bas a " + basDuPlateau(page));
        }
    }

    /** PO6 et U9 : en paysage, la scène reste entière dans la fenêtre quand l'enfant descend pour poser. */
    @Test
    void uneSceneDessineeResteVisiblePendantLaPose() {
        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage(Fenetre.PAYSAGE.options()
                    .setReducedMotion(ReducedMotion.REDUCE));
            naviguer(page, "http://localhost:" + port + "/controle/scene-fictive/0/AVANT", 30_000);
            page.evaluate("document.fonts.ready.then(() => true)");
            placer(page, Integer.MAX_VALUE);

            assertTrue(sceneEntiereApresDefilement(page), "scène sortie de la fenêtre");
            page.addStyleTag(new Page.AddStyleTagOptions()
                    .setContent(".plateau-support { position: static !important; }"));
            assertFalse(sceneEntiereApresDefilement(page), "le cas fautif n'est pas vu");
        }
    }

    private static boolean sceneEntiereApresDefilement(Page page) {
        return (Boolean) page.evaluate("""
                () => {
                    window.scrollTo(0, document.documentElement.scrollHeight);
                    const boite = document.querySelector('.oeuvre-du-plateau').getBoundingClientRect();
                    return window.scrollY > 0 && boite.top >= 0 && boite.bottom <= window.innerHeight;
                }""");
    }

    private static double basDuPlateau(Page page) {
        return ((Number) page.evaluate("""
                (plateau) => Math.max(...[...document.querySelectorAll(plateau)]
                    .map((e) => e.getBoundingClientRect().bottom + window.scrollY))""", Ordres.PLATEAU)).doubleValue();
    }

    /** E10 et M2n : l'écran de fin, avec tous les plateaux à revoir. */
    @Test
    void lEcranDeFinDesPlateauxNEstNiCoupeNiSuperpose() {
        var defauts = new ArrayList<String>();
        try (var playwright = Playwright.create()) {
            var page = playwright.chromium().launch().newPage(new Browser.NewPageOptions()
                    .setReducedMotion(ReducedMotion.REDUCE).setDeviceScaleFactor(Fenetre.ECHELLE));
            for (var jeu : catalogue.jeux()) {
                if (!jeu.mecanique().enPlateaux()) {
                    continue;
                }
                for (var fenetre : FENETRES) {
                    fenetre.appliquer(page);
                    naviguer(page, "http://localhost:" + port + "/controle/" + jeu.id() + "/fin", 30_000);
                    page.evaluate("document.fonts.ready.then(() => true)");
                    page.locator("summary").all().forEach(repli -> repli.click());
                    fenetre.defauts(page).forEach(d -> defauts.add(jeu.id() + " " + fenetre.largeur + " : " + d));
                }
            }
        }
        assertEquals(List.of(), defauts);
    }
}
