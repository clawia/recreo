package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Route;
import com.recreo.application.Catalogue;
import com.recreo.application.Matiere;
import com.recreo.application.Rayons;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class AccueilTest {

    static Playwright playwright;
    static Browser navigateur;

    @LocalServerPort
    int port;

    @Autowired
    Catalogue catalogue;

    @Autowired
    Rayons rayons;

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
        page.close();
    }

    @ParameterizedTest
    @ValueSource(ints = {640, 744, 1024})
    void lAccueilTientDansLaLargeur(int largeur) {
        ouvrirUnePage(largeur);
        assertEquals(200, page.navigate(accueil()).status());
        assertEquals("recreo", page.locator("h1").textContent());
        assertEquals(0, debordementHorizontal());
    }

    @ParameterizedTest
    @ValueSource(ints = {640, 744, 1024})
    void unePageTropLargeEstDetectee(int largeur) {
        ouvrirUnePage(largeur);
        page.setContent("<body style='margin:0'><div style='width:" + (largeur + 1) + "px'>trop large</div>");
        assertEquals(1, debordementHorizontal());
    }

    /** La CI cherche cette chaîne, telle quelle, sur le jar démarré. */
    @Test
    void leHtmlServiPorteLeTitreExact() {
        ouvrirUnePage(640);
        var html = page.request().get(accueil()).text();
        assertTrue(html.contains("<h1>recreo</h1>"), html);
    }

    @Test
    void htmxEstServiParRecreo() {
        ouvrirUnePage(640);
        var adresses = new ArrayList<String>();
        page.onRequest(requete -> adresses.add(requete.url()));
        page.navigate(accueil());
        assertEquals("2.0.11", page.evaluate("htmx.version"));
        assertTrue(adresses.stream().allMatch(adresse -> adresse.startsWith(accueil())), adresses::toString);
    }

    @Test
    void unHtmxModifieEstRefuse() {
        ouvrirUnePage(640);
        page.route("**/htmx.min.js", route -> {
            var original = route.fetch();
            route.fulfill(new Route.FulfillOptions().setResponse(original).setBody(original.text() + "\n"));
        });
        page.navigate(accueil());
        assertEquals("undefined", page.evaluate("typeof htmx"));
    }

    /** A-1 : chacun des trois parcours mène de l'accueil à la première question d'un jeu, au doigt. */
    @Test
    void leParcoursParClasseMeneAUnJeu() {
        toucherDepuisLAccueil("Par classe");
        toucher(".tuile");
        toucher(".tuile");
        toucher(".jeux button");
        unJeuEstOuvert();
    }

    @Test
    void leParcoursParMatiereMeneAUnJeu() {
        toucherDepuisLAccueil("Par matière");
        toucher("summary");
        toucher(".jeux button:visible");
        unJeuEstOuvert();
    }

    @Test
    void leParcoursParLaListeEntiereMeneAUnJeu() {
        toucherDepuisLAccueil("Tous les jeux");
        toucher(".jeux button");
        unJeuEstOuvert();
    }

    /** A-2 à l'écran : chaque liste filtrée montre ses jeux et eux seuls, la liste entière tout le catalogue. */
    @Test
    void chaqueListeServieMontreSesJeuxEtEuxSeuls() {
        ouvrirUnePage(744);
        var couples = new HashMap<String, List<String>>();
        var parMatiere = new HashMap<String, List<String>>();
        for (var jeu : catalogue.jeux()) {
            var descripteur = jeu.paquet().descripteur();
            var segment = rayons.matieres().stream().filter(m -> m.nom().equals(descripteur.matiere()))
                    .findFirst().orElseThrow().segment();
            couples.computeIfAbsent("/classes/" + descripteur.niveau() + "/" + segment, a -> new ArrayList<>())
                    .add("/jeux/" + jeu.id());
            parMatiere.computeIfAbsent(segment, a -> new ArrayList<>()).add("/jeux/" + jeu.id());
        }
        couples.put("/jeux", catalogue.jeux().stream().map(jeu -> "/jeux/" + jeu.id()).toList());
        couples.forEach((adresse, attendus) -> {
            assertEquals(200, aller(adresse), adresse);
            var affiches = page.locator(".jeux form").all().stream().map(jeu -> jeu.getAttribute("action"));
            assertEquals(attendus.stream().sorted().toList(), affiches.sorted().toList(), adresse);
        });
        aller("/matieres");
        assertEquals(parMatiere.size(), page.locator("details").count());
        parMatiere.forEach((segment, attendus) -> {
            var affiches = accordeon(segment).locator(".jeux form").all().stream()
                    .map(jeu -> jeu.getAttribute("action"));
            assertEquals(attendus.stream().sorted().toList(), affiches.sorted().toList(), segment);
        });
    }

    /** Les accordéons sont fermés à l'arrivée ; un clic ouvre le sien et montre ses jeux, un second le referme. */
    @Test
    void chaqueMatiereEstUnAccordeonFerme() {
        ouvrirUnePage(744);
        aller("/matieres");
        assertEquals(rayons.matieres().size(), page.locator("details").count());
        assertEquals(0, page.locator("details[open]").count());
        assertEquals(0, page.locator(".jeux button:visible").count());
        var maths = accordeon("maths");
        maths.locator("summary").click();
        assertEquals(1, page.locator("details[open]").count());
        assertEquals(maths.locator(".jeux button").count(), page.locator(".jeux button:visible").count());
        maths.locator("summary").click();
        assertEquals(0, page.locator(".jeux button:visible").count());
    }

    /** A-3 : tout jeu du catalogue est atteignable par la classe et par la matière. */
    @Test
    void toutJeuEstAtteignableParLesDeuxParcours() {
        var tous = catalogue.jeux().stream().map(jeu -> "/jeux/" + jeu.id()).collect(Collectors.toSet());
        ouvrirUnePage(744);
        assertEquals(tous, atteints("/classes"));
        assertEquals(tous, atteints("/matieres"));
    }

    /** A-5, AC10 et W4 : « Tous les jeux » et « Retour » sur chaque écran de choix, le retour à l'écran précédent. */
    @Test
    void chaqueEcranDeChoixRamene() {
        ouvrirUnePage(744);
        for (var ecran : ecransDeChoix()) {
            aller(ecran);
            var parent = ecran.lastIndexOf('/') == 0 ? "/" : ecran.substring(0, ecran.lastIndexOf('/'));
            assertEquals(parent, page.locator(".barre .retour").getAttribute("href"), ecran);
            assertEquals("Retour", page.locator(".barre .retour").innerText().strip(), ecran);
            page.locator(".barre .tous").click();
            assertEquals("Tous les jeux", page.locator("h1").textContent(), ecran);
            assertEquals(0, page.locator(".barre .tous").count(), ecran);
            assertEquals(ecran, page.locator(".barre .retour").getAttribute("href"), ecran);
        }
        for (var adresse : List.of("/jeux", "/jeux?depuis=/matieres/maths", "/jeux?depuis=https://example.org/", "/jeux?depuis=//example.org",
                "/jeux?depuis=/partie")) {
            aller(adresse);
            assertEquals("/", page.locator(".barre .retour").getAttribute("href"), adresse);
        }
    }

    /** AC2, AC7, AC8 et AC13 : les titres, les groupes de la liste entière, le pictogramme muet. */
    @Test
    void lesEcransDisentCeQuiEstChoisi() {
        ouvrirUnePage(744);
        aller("/classes");
        assertEquals("Choisis ta classe", page.locator("h1").textContent());
        aller("/classes/CP");
        assertEquals("CP\u00a0: choisis une matière", page.locator("h1").textContent());
        aller("/classes/CP/maths");
        assertEquals("CP", page.locator("h1").textContent());
        assertEquals("Maths", page.locator(".rayon h2").textContent());
        aller("/matieres");
        assertEquals("Choisis une matière", page.locator("h1").textContent());
        assertTrue(page.locator("summary img").all().stream().allMatch(image -> image.getAttribute("alt").isEmpty()));
        assertEquals(rayons.matieres().stream().map(Matiere::libelle).toList(),
                page.locator("summary .nom").allTextContents());
        for (var matiere : rayons.matieres()) {
            var classes = catalogue.jeux().stream().map(jeu -> jeu.paquet().descripteur())
                    .filter(descripteur -> descripteur.matiere().equals(matiere.nom()))
                    .map(descripteur -> descripteur.niveau()).distinct().sorted().map(Enum::name).toList();
            assertEquals(classes, accordeon(matiere.segment()).locator("h2").allTextContents(), matiere.nom());
        }

        aller("/jeux");
        assertEquals(rayons.matieres().stream().map(Matiere::libelle).toList(),
                page.locator(".rayon h2").allTextContents());
        assertEquals(rayons.parMatiere().values().stream().flatMap(List::stream)
                        .map(jeu -> jeu.paquet().descripteur().niveau().name()).toList(),
                page.locator(".jeux .pastille").allTextContents());
    }

    /** S7-9 : le CM2 vient après le CM1 dans les parcours par classe et par matière. */
    @Test
    void leCm2VientApresLeCm1() {
        var ordre = List.of("CP", "CM1", "CM2");
        ouvrirUnePage(744);
        aller("/classes");
        assertEquals(ordre.stream().map(classe -> "/classes/" + classe).toList(), liens());
        aller("/matieres");
        var avecCm2 = 0;
        for (var matiere : page.locator("details").all()) {
            var classes = matiere.locator("h2").allTextContents();
            assertEquals(ordre.stream().filter(classes::contains).toList(), classes);
            avecCm2 += classes.contains("CM2") ? 1 : 0;
        }
        aller("/jeux");
        var rayonsAvecCm2 = 0;
        for (var rayon : page.locator("ul.jeux").all()) {
            var classes = rayon.locator(".pastille").allTextContents();
            assertEquals(classes.stream().sorted(Comparator.comparingInt(ordre::indexOf)).toList(), classes);
            rayonsAvecCm2 += classes.contains("CM2") ? 1 : 0;
        }
        // Sans CM2 servi, les comparaisons ci-dessus ne jugeraient rien.
        assertTrue(avecCm2 > 0, "aucune matière avec du CM2");
        assertEquals(avecCm2, rayonsAvecCm2);
    }

    @ParameterizedTest
    @ValueSource(strings = {"/classes/CE2", "/classes/CP/inconnue", "/matieres/maths"})
    void unChoixInconnuNExistePas(String adresse) {
        ouvrirUnePage(744);
        assertEquals(404, aller(adresse));
    }

    /** A-7, AC12 : chaque écran de choix, aux trois fenêtres d'ADR-0009. */
    @ParameterizedTest
    @EnumSource(value = Fenetre.class, names = {"PORTRAIT_ETROIT", "PORTRAIT", "PAYSAGE"})
    void aucunEcranDeChoixNEstCoupeNiSuperpose(Fenetre fenetre) {
        page = navigateur.newPage(fenetre.options());
        var ecrans = new ArrayList<>(ecransDeChoix());
        ecrans.add("/");
        ecrans.add("/jeux");
        var defauts = new ArrayList<String>();
        for (var ecran : ecrans) {
            aller(ecran);
            fenetre.defauts(page).forEach(defaut -> defauts.add(ecran + " : " + defaut));
        }
        aller("/matieres");
        ouvrirLesAccordeons();
        fenetre.defauts(page).forEach(defaut -> defauts.add("/matieres ouverts : " + defaut));
        assertEquals(List.of(), defauts);
    }

    /** AC1 et AC3 : les trois entrées, puis les classes, sans défiler. */
    @ParameterizedTest
    @EnumSource(value = Fenetre.class, names = {"PORTRAIT_ETROIT", "PORTRAIT", "PAYSAGE"})
    void lesEntreesEtLesClassesSontVisiblesSansDefiler(Fenetre fenetre) {
        page = navigateur.newPage(fenetre.options());
        for (var ecran : List.of("/", "/classes")) {
            aller(ecran);
            for (var lien : page.locator(".entree, .tuile").all()) {
                var boite = lien.boundingBox();
                assertTrue(boite.y + boite.height <= fenetre.basLimite, ecran);
            }
        }
    }

    private void toucherDepuisLAccueil(String entree) {
        page = navigateur.newPage(Fenetre.PORTRAIT.options().setHasTouch(true));
        aller("/");
        page.getByText(entree).tap();
    }

    private void toucher(String selecteur) {
        page.locator(selecteur).first().tap();
    }

    private void unJeuEstOuvert() {
        page.locator("#ecran .quitter").waitFor();
    }

    private int aller(String adresse) {
        return page.navigate("http://localhost:" + port + adresse).status();
    }

    private List<String> liens() {
        return page.locator("a.tuile").all().stream().map(lien -> lien.getAttribute("href")).toList();
    }

    private Locator accordeon(String segment) {
        return page.locator("details:has(> summary.matiere--" + segment + ")");
    }

    private void ouvrirLesAccordeons() {
        page.locator("summary").all().forEach(Locator::click);
    }

    /** Les envois de jeu visibles sur tous les écrans qu'on atteint en ouvrant les accordéons et en suivant les tuiles. */
    private Set<String> atteints(String depart) {
        aller(depart);
        ouvrirLesAccordeons();
        var envois = page.locator(".jeux form:visible").all().stream().map(jeu -> jeu.getAttribute("action"))
                .collect(Collectors.toCollection(HashSet::new));
        for (var suite : liens()) {
            envois.addAll(atteints(suite));
        }
        return envois;
    }

    /** Tous les écrans de choix entre l'accueil et la liste entière, trouvés en suivant les tuiles. */
    private List<String> ecransDeChoix() {
        var ecrans = new ArrayList<>(List.of("/classes", "/matieres"));
        for (int rang = 0; rang < ecrans.size(); rang++) {
            aller(ecrans.get(rang));
            ecrans.addAll(liens());
        }
        return ecrans;
    }

    private void ouvrirUnePage(int largeur) {
        page = navigateur.newPage(new Browser.NewPageOptions().setViewportSize(largeur, 800));
    }

    private String accueil() {
        return "http://localhost:" + port + "/";
    }

    private int debordementHorizontal() {
        return (int) page.evaluate(
                "document.documentElement.scrollWidth - document.documentElement.clientWidth");
    }
}
