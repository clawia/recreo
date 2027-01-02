package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.CDPSession;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.FormData;
import com.microsoft.playwright.options.ReducedMotion;
import com.microsoft.playwright.options.RequestOptions;
import com.recreo.application.Catalogue;
import com.recreo.domain.content.Descripteur;
import com.recreo.domain.content.ItemsEcrits;
import com.recreo.domain.content.Jeu;
import com.recreo.domain.content.Niveau;
import com.recreo.domain.content.Paquet;
import com.recreo.domain.mechanic.Famille;
import com.recreo.domain.mechanic.Illustration;
import com.recreo.domain.mechanic.Mecanique;
import com.recreo.domain.mechanic.Question;
import com.recreo.domain.mechanic.QuestionAChoix;
import com.recreo.domain.mechanic.QuestionADesignation;
import com.recreo.domain.mechanic.QuestionADesignation.Cadre;
import com.recreo.domain.mechanic.QuestionADesignation.Zone;
import com.recreo.domain.mechanic.QuestionASaisir;
import com.recreo.domain.mechanic.QuestionASituer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

/**
 * V1 à V7, V9 et E9 à E11 en partie jouée, pour chaque mécanique à chaque niveau qui l'ouvre, avec des jeux fictifs ;
 * M10a et M10g sur la désignation.
 */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Import(PartieParMecaniqueTest.Jeux.class)
class PartieParMecaniqueTest {

    /** Les mécaniques à vies (V8 exclut le memory, voir MemoryTest). */
    static final List<Mecanique> AVEC_ECRAN = List.of(Mecanique.CHOIX, Mecanique.SAISIE, Mecanique.DESIGNATION,
            Mecanique.TEXTE_A_TROU, Mecanique.DROITE_GRADUEE);

    /** Sur la droite, le nombre est à la graduation 4 ou plus loin : les erreurs sont à sa gauche. */
    private static final Map<String, String> FAUX_RANGS = Map.of("faux-a", "1", "faux-b", "2", "faux-c", "3");

    /** La saisie d'un mot et la désignation ne sont ouvertes qu'au CP. */
    private static Stream<Niveau> niveaux(Mecanique mecanique) {
        boolean cpSeul = mecanique == Mecanique.SAISIE || mecanique == Mecanique.DESIGNATION;
        return Stream.of(Niveau.values()).filter(niveau -> !cpSeul || niveau == Niveau.CP);
    }

    @TestConfiguration(proxyBeanMethods = false)
    static class Jeux {

        @Bean
        @Primary
        Catalogue catalogueParMecanique() {
            var jeux = AVEC_ECRAN.stream()
                    .flatMap(mecanique -> niveaux(mecanique).map(niveau -> jeu(mecanique, niveau)))
                    .toList();
            return () -> jeux;
        }

        private static Jeu jeu(Mecanique mecanique, Niveau niveau) {
            var id = id(mecanique, niveau);
            var items = IntStream.range(0, 12).mapToObj(i -> question(mecanique, i)).toList();
            var paquet = new Paquet(id, new Descripteur("m", niveau, "d", "c"), List.of(), new ItemsEcrits(items));
            // La droite a 12 valeurs différentes, et ne joue pas plus de manches (M7f).
            int manches = mecanique == Mecanique.DROITE_GRADUEE ? 12 : 20;
            return new Jeu(id, id, "Réponds.", Optional.empty(), mecanique, paquet, manches);
        }

        private static Question question(Mecanique mecanique, int rang) {
            var id = "item-" + rang;
            var enonce = "Énoncé " + rang + (mecanique == Mecanique.TEXTE_A_TROU ? " ___" : "");
            var indice = Optional.of("Un indice.");
            return switch (mecanique) {
                case CHOIX, TEXTE_A_TROU -> new QuestionAChoix(id, enonce, List.of("juste", "faux-a", "faux-b"), List.of(), "juste",
                        indice, Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(),
                        Optional.empty(), Optional.empty());
                case SAISIE -> new QuestionASaisir(id, enonce, "juste", List.of(), indice, Optional.empty(),
                        Optional.empty());
                case DESIGNATION -> new QuestionADesignation(id, enonce,
                        new Illustration("plan-classe", "Un dessin."),
                        List.of(new Zone("juste", "place un", new Cadre(0, 0, 40, 40)),
                                new Zone("faux-a", "place deux", new Cadre(60, 0, 40, 40)),
                                new Zone("faux-b", "place trois", new Cadre(0, 60, 40, 40)),
                                new Zone("faux-c", "place quatre", new Cadre(60, 60, 40, 40))),
                        "juste", indice);
                // Les droites du CP (M7a) : 4 à 9 sur 0 à 10, puis 14 à 19 sur 10 à 20.
                case DROITE_GRADUEE -> new QuestionASituer(id,
                        rang < 6 ? List.of("0", "10") : List.of("10", "20"), "1",
                        String.valueOf(rang < 6 ? 4 + rang : 8 + rang), Optional.empty());
                case ASSOCIER, MEMORY, GLISSER_DEPOSER, PUZZLE, DENOMBRER ->
                        throw new AssertionError("sans écran : " + mecanique);
            };
        }
    }

    private static final Pattern INTERDITS = Pattern.compile("(?i)perdu|game over|plus de c|presque|bravo|dommage");

    static Playwright playwright;
    static Browser navigateur;

    @LocalServerPort
    int port;

    BrowserContext contexte;
    Page page;
    Mecanique mecanique;
    /** La fenêtre dont les défauts sont lus après chaque envoi, sinon null. */
    Fenetre controlee;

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
        contexte.close();
    }

    static Stream<Arguments> jeux() {
        return AVEC_ECRAN.stream().flatMap(mecanique -> niveaux(mecanique)
                .map(niveau -> Arguments.of(mecanique, niveau)));
    }

    static Stream<Arguments> jeuxAuxTroisFenetres() {
        return jeux().flatMap(jeu -> Stream.of(Fenetre.PORTRAIT_ETROIT, Fenetre.PORTRAIT, Fenetre.PAYSAGE)
                .map(f -> Arguments.of(jeu.get()[0], jeu.get()[1], f)));
    }

    @ParameterizedTest
    @MethodSource("jeuxAuxTroisFenetres")
    void unePartieAvecErreursSuitLaRegleDesViesDuNiveau(Mecanique mecanique, Niveau niveau, Fenetre fenetre) {
        ouvrir(fenetre.largeur, fenetre.hauteur, false);
        controlee = fenetre;
        demarrer(mecanique, niveau);
        boolean cp = niveau == Niveau.CP;
        var enonces = new ArrayList<String>();
        coeurs(3);

        // Question 1 : ni le champ vide, ni la réponse déjà essayée, ni l'envoi périmé ne coûtent (V7).
        noter(enonces, 1);
        if (mecanique == Mecanique.SAISIE) {
            repondre("");
            coeurs(3);
            assertEquals(0, page.locator(".refus li").count());
        }
        repondre("faux-a");
        coeurs(3);
        assertEquals(mecanique == Mecanique.DROITE_GRADUEE
                ? "Pars de la croix entourée. Le nombre à placer est plus à droite." : "Un indice.",
                page.locator(".indice").textContent());
        envoyer(1, 0, "faux-b");
        envoyer(1, 1, "faux-a");
        page.reload();
        coeurs(3);
        assertEquals(1, essayees());
        reveler(1);
        coeurs(2);
        continuer();

        // Question 2 : trouvée du premier coup, un cœur revient au CP seulement (V3).
        noter(enonces, 2);
        assertEquals(0, essayees(), "les marques ne passent pas à la question suivante");
        repondre("juste");
        coeurs(cp ? 3 : 2);
        continuer();

        int revelations = cp ? 4 : 2;
        for (int numero = 3; numero < 3 + revelations; numero++) {
            noter(enonces, numero);
            reveler(0);
            coeurs(Math.max(0, (cp ? 5 : 4) - numero));
            continuer();
        }

        if (cp) {
            // V4 : à 0 cœur la partie continue jusqu'à la dixième question.
            noter(enonces, 7);
            coeurs(0);
            repondre("juste");
            coeurs(1);
            continuer();
            noter(enonces, 8);
            repondre("faux-a");
            repondre("juste");
            coeurs(1);
            continuer();
            for (int numero = 9; numero <= 10; numero++) {
                noter(enonces, numero);
                repondre("juste");
                coeurs(numero - 7);
                continuer();
            }
        }

        int jouees = cp ? 10 : 4;
        assertEquals("La partie est finie", page.locator("h1").textContent());
        assertEquals(cp ? "Tu as trouvé 4 questions du premier coup." : "Tu as trouvé 1 question du premier coup.",
                page.locator(".trouvees").textContent());
        assertEquals("Tu as joué " + jouees + " questions.", page.locator(".jouees").textContent());
        assertEquals(jouees, new HashSet<>(enonces).size(), "E9 : aucune répétition");

        // E10 : les questions révélées avec leur réponse, ni points ni fraction.
        var revisions = page.locator(".revisions li");
        var revelees = cp ? List.of(0, 2, 3, 4, 5) : List.of(0, 2, 3);
        assertEquals(revelees.size(), revisions.count());
        for (int i = 0; i < revisions.count(); i++) {
            var texte = revisions.nth(i).textContent().replace('\u00a0', ' ');
            assertTrue(texte.contains(enonces.get(revelees.get(i))), texte);
            assertTrue(texte.contains(switch (mecanique) {
                case DESIGNATION -> "place un";
                case DROITE_GRADUEE -> "Réponse";
                default -> "juste";
            }), texte);
        }
        var ecran = page.locator("#ecran").innerText();
        assertFalse(Pattern.compile("\\d\\s*(/|%|points?)|(?i)\\bnote\\b|score").matcher(ecran).find(), ecran);
        assertEquals("/", page.locator("#ecran").getByText("Les jeux").getAttribute("href"));
        verifier();

        page.getByText("Rejouer").click();
        assertEquals("Question 1 sur 10", page.locator(".avancement").textContent());
        coeurs(3);
    }

    @ParameterizedTest
    @MethodSource("jeux")
    void quitterUnePartieEnCoursDemandeUneConfirmation(Mecanique mecanique, Niveau niveau) {
        ouvrir(640, 1024, false);
        demarrer(mecanique, niveau);
        repondre("faux-a");
        var enonce = enonce();

        page.getByText("Quitter").click();
        assertEquals("Tu veux arrêter la partie ?", page.locator("h1").textContent().replace('\u00a0', ' '));
        page.getByText("Continuer à jouer").click();
        assertEquals(enonce, enonce());
        assertEquals(1, essayees());

        page.getByText("Quitter").click();
        page.locator("button", new Page.LocatorOptions().setHasText("Arrêter la partie")).click();
        assertEquals("recreo", page.locator("h1").textContent());
        page.navigate(adresse("/partie"));
        sessionPerdue();
    }

    @ParameterizedTest
    @MethodSource("jeux")
    void uneSessionPerduePendantUnEnvoiMeneAuxJeux(Mecanique mecanique, Niveau niveau) {
        ouvrir(640, 1024, false);
        demarrer(mecanique, niveau);
        contexte.clearCookies();
        repondre("juste");
        sessionPerdue();

        demarrer(mecanique, niveau);
        repondre("juste");
        contexte.clearCookies();
        continuer();
        sessionPerdue();
        page.getByText("Les jeux").click();
        assertEquals("recreo", page.locator("h1").textContent());
    }

    /** M10a : un défilement au doigt commencé sur une zone ne répond pas. */
    @Test
    void unDefilementCommenceSurUneZoneNeRepondPas() {
        ouvrir(640, 360, true);
        demarrer(Mecanique.DESIGNATION, Niveau.CP);
        pret();
        var envois = new ArrayList<String>();
        page.onRequest(requete -> {
            if (requete.method().equals("POST")) {
                envois.add(requete.url());
            }
        });
        var zone = page.locator("button.zone").first().boundingBox();
        var cdp = contexte.newCDPSession(page);
        double x = zone.x + zone.width / 2;
        double y = zone.y + zone.height / 2;
        toucher(cdp, "touchStart", x, y);
        for (int i = 1; i <= 10; i++) {
            toucher(cdp, "touchMove", x, y - 15 * i);
        }
        toucher(cdp, "touchEnd", x, y);

        page.waitForFunction("window.scrollY > 50");
        assertEquals(List.of(), envois);
        // Le témoin : un appui sur la même zone répond.
        page.locator("button.zone").first().tap();
        page.waitForCondition(() -> envois.size() == 1);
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

    private void ouvrir(int largeur, int hauteur, boolean tactile) {
        controlee = null;
        contexte = navigateur.newContext(new Browser.NewContextOptions()
                .setViewportSize(largeur, hauteur)
                .setDeviceScaleFactor(Fenetre.ECHELLE)
                .setHasTouch(tactile)
                .setReducedMotion(ReducedMotion.REDUCE));
        contexte.addInitScript(PartieTest.SANS_DELAI_A2);
        page = contexte.newPage();
    }

    private void demarrer(Mecanique mecanique, Niveau niveau) {
        this.mecanique = mecanique;
        page.navigate(adresse("/jeux"));
        page.locator("form[action$='/jeux/" + id(mecanique, niveau) + "'] button").click();
        page.locator(".avancement").waitFor();
        page.evaluate("document.fonts.ready.then(() => true)");
    }

    private static String id(Mecanique mecanique, Niveau niveau) {
        return mecanique.id() + "-" + niveau.name().toLowerCase();
    }

    private void pret() {
        page.locator("#ecran[data-pret]").waitFor();
    }

    private void repondre(String reponse) {
        pret();
        if (mecanique == Mecanique.SAISIE) {
            page.locator(".champ").fill(reponse);
            page.getByText("Valider", new Page.GetByTextOptions().setExact(true)).click();
        } else if (mecanique == Mecanique.DROITE_GRADUEE) {
            page.locator("[data-graduation='" + graduation(reponse) + "']").click();
            page.locator("[data-valider]").click();
        } else {
            page.locator("button[value='" + reponse + "']").click();
        }
        // L'envoi retire data-pret : son retour marque le nouvel écran.
        pret();
        verifier();
    }

    /** La graduation à toucher sur la droite affichée. */
    private String graduation(String reponse) {
        return reponse.equals("juste") ? String.valueOf(Integer.parseInt(enonce()) % 10) : FAUX_RANGS.get(reponse);
    }

    /** Les erreurs qui restent jusqu'à la révélation : deux à trois propositions, trois autrement. */
    private void reveler(int dejaFaites) {
        var fausses = mecanique.famille() == Famille.CHOISIR
                ? List.of("faux-a", "faux-b")
                : List.of("faux-a", "faux-b", "faux-c");
        fausses.subList(dejaFaites, fausses.size()).forEach(this::repondre);
        assertEquals("Voici la réponse.", page.locator(".verdict-phrase span").textContent());
    }

    private void continuer() {
        pret();
        page.getByText("Continuer", new Page.GetByTextOptions().setExact(true)).click();
        pret();
        verifier();
    }

    private void noter(List<String> enonces, int numero) {
        assertEquals("Question " + numero + " sur 10", page.locator(".avancement").textContent());
        enonces.add(enonce());
    }

    private String enonce() {
        return page.locator("[data-enonce] .enonce").textContent().strip();
    }

    private int essayees() {
        return page.locator(switch (mecanique) {
            case CHOIX, TEXTE_A_TROU -> ".proposition--essayee";
            case SAISIE -> ".refus li";
            case DESIGNATION -> ".zone--essayee";
            case DROITE_GRADUEE -> ".graduation--ESSAYEE";
            case ASSOCIER, MEMORY, GLISSER_DEPOSER, PUZZLE, DENOMBRER ->
                        throw new AssertionError("sans écran : " + mecanique);
        }).count();
    }

    /** V1, V5 et V6. */
    private void coeurs(int restants) {
        assertEquals(restants + (restants > 1 ? " cœurs" : " cœur") + " sur 3",
                page.locator(".coeurs").getAttribute("aria-label"));
        assertEquals(restants, page.locator(".coeur--plein").count());
        assertEquals(3 - restants, page.locator(".coeur--vide").count());
        var texte = page.locator("body").innerText();
        assertFalse(INTERDITS.matcher(texte).find(), texte);
    }

    private void sessionPerdue() {
        page.getByText("La partie s'est arrêtée.").waitFor();
    }

    private void verifier() {
        if (controlee != null) {
            assertEquals(List.of(), controlee.defauts(page));
        }
    }

    private void envoyer(int question, int essais, String reponse) {
        var valeurs = page.locator("#ecran").getAttribute("hx-vals");
        var partie = valeurs.substring(valeurs.indexOf(":\"") + 2, valeurs.lastIndexOf('"'));
        var formulaire = FormData.create().set("partie", partie).set("question", question)
                .set("essais", essais)
                .set("reponse", mecanique == Mecanique.DROITE_GRADUEE ? graduation(reponse) : reponse);
        assertEquals(200, page.request()
                .post(adresse("/partie/reponse"), RequestOptions.create().setForm(formulaire)).status());
    }

    private String adresse(String chemin) {
        return "http://localhost:" + port + chemin;
    }
}
