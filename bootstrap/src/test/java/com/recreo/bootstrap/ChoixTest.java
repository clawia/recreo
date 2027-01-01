package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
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
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.regex.Pattern;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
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
            var jeux = Stream.of(new CatalogueYaml("/fictif").jeux().stream(), Stream.of(longueurs()),
                            new CatalogueYaml("/fictif-images").jeux().stream()
                                    .filter(jeu -> jeu.mecanique() == Mecanique.CHOIX))
                    .flatMap(flux -> flux)
                    .toList();
            return () -> jeux;
        }

        /** Deux énoncés de part et d'autre du seuil d'enonce--longue (B2). */
        private static Jeu longueurs() {
            var items = IntStream.of(80, 81).<Question>mapToObj(longueur -> new QuestionAChoix("item-" + longueur,
                    "mot ".repeat(21).substring(0, longueur - 1) + "?", List.of("oui", "non"), List.of(), "oui",
                    Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(),
                    Optional.empty(), Optional.empty())).toList();
            var paquet = new Paquet("fictif-longueurs", new Descripteur("m", Niveau.CP, "d", "c"), List.of(),
                    new ItemsEcrits(items));
            return new Jeu("fictif-longueurs", "Longueurs", "Choisis.", Optional.empty(), Mecanique.CHOIX, paquet, 2);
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
        page = navigateur.newPage(Fenetre.PORTRAIT_ETROIT.options()
                .setReducedMotion(ReducedMotion.REDUCE));
    }

    @AfterEach
    void fermerLaPage() {
        page.close();
    }

    @Test
    void lAccueilMeneAuxJeux() {
        aller("/");
        page.getByText("Tous les jeux").click();
        assertEquals("Tous les jeux", page.locator("h1").textContent());
        assertEquals(6, page.locator(".jeux button").count());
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

    /** ADR-0009 : enonce--longue au-delà de 80 caractères. */
    @Test
    void uneQuestionDePlusDe80CaracteresEstMarqueeLongue() {
        var longues = new TreeMap<Integer, Integer>();
        for (int rang = 0; rang < 2; rang++) {
            aller("/controle/fictif-longueurs/" + rang + "/AVANT");
            longues.put(page.locator(".enonce").textContent().length(), page.locator(".enonce--longue").count());
        }
        assertEquals(Map.of(80, 0, 81, 1), longues);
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

    /** P0502 : sous 700 px, les trois images sont sur une ligne. */
    @Test
    void sous700PixelsLesTroisImagesSontSurUneLigne() {
        Fenetre.PORTRAIT_ETROIT.appliquer(page);
        aller("/controle/fictif-cp/3/AVANT");
        var boites = page.locator(".oeuvres .proposition").all().stream().map(choix -> choix.boundingBox()).toList();
        assertEquals(3, boites.size());
        assertEquals(1, boites.stream().map(boite -> boite.y).distinct().count(), "lignes");
    }

    @Test
    void laReponsePrendLaPlaceDuTrouALaRevelation() {
        aller("/controle/fictif-cm1/2/AVANT");
        assertTrue(texte(".enonce").startsWith("___"));
        aller("/controle/fictif-cm1/2/REVELATION");
        assertEquals("Parce que le ciel est couvert de gros nuages gris", texte(".reponse-placee"));
    }

    static Stream<Arguments> fins() {
        return Stream.of("fictif-cp", "fictif-cm1", "fictif-additions", "lecture-fictive", "support-fictif")
                .flatMap(jeu -> Stream.of(Fenetre.PORTRAIT_ETROIT, Fenetre.PORTRAIT, Fenetre.PAYSAGE)
                        .map(f -> Arguments.of(jeu, f)));
    }

    @ParameterizedTest
    @MethodSource("fins")
    void lEcranDeFinNEstNiCoupeNiSuperpose(String jeu, Fenetre fenetre) {
        fenetre.appliquer(page);
        aller("/controle/" + jeu + "/fin");
        assertEquals(List.of(), fenetre.defauts(page));
        page.locator("summary").all().forEach(repli -> repli.click());
        assertEquals(List.of(), fenetre.defauts(page), "details ouverts");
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

    /** D6 sur le gabarit du jeu : sans support ni image, tout tient au-dessus du bas limite. */
    @ParameterizedTest
    @EnumSource(mode = EnumSource.Mode.EXCLUDE, names = "CLAVIER")
    void uneQuestionSansSupportTientDansLaFenetre(Fenetre fenetre) {
        fenetre.appliquer(page);
        aller("/controle/fictif-additions/0/AVANT");
        var boite = page.locator(".jeu-reponses").boundingBox();
        assertTrue(boite.y + boite.height <= fenetre.basLimite, () -> "bas a " + (boite.y + boite.height));
    }

    /**
     * P0413 et B3 : cote a cote, les lettres d'une marque restent a 6 px au moins de la bordure, et le rouleau garde
     * sa hauteur apres la reponse. D6 aux fenetres d'ADR-0009, contre leur bas limite.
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

    /** A3, A8 et U8 : une image s'annonce par sa description, jamais par son nom, avec son état. */
    @Test
    void uneImageAuChoixSAnnonceParSaDescription() {
        for (var etat : List.of("AVANT", "INDICE")) {
            aller("/controle/lecture-fictive/0/" + etat);
            for (var nom : List.of("banane", "canard", "salade", "sandale", "sapin")) {
                assertTrue(!page.content().contains(nom), etat + " : " + nom);
            }
            assertEquals(3, page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions()
                    .setName(Pattern.compile("^Image [123] : (Des planches|Un long fruit|Un oiseau)"))).count(), etat);
        }
        assertTrue(page.locator(".proposition--essayee").getAttribute("aria-label")
                .matches("Image [123] : [^.]+, déjà essayée"));

        aller("/controle/lecture-fictive/0/REVELATION");
        assertEquals("Image " + rangDeLaBonne() + " : Des planches dans les branches d'un arbre, la bonne réponse",
                page.locator(".proposition--juste").getAttribute("aria-label"));

        aller("/controle/fictif-cp/3/AVANT");
        assertEquals("Image 1", page.locator(".oeuvres .proposition").first().getAttribute("aria-label"));
    }

    /** M8f et U12 : l'anglais est marqué sur le texte et les mots, pas sur les traductions, en jeu et à la fin. */
    @Test
    void unSupportAnglaisEstMarqueAnglais() {
        for (var chemin : List.of("/controle/support-fictif/1/AVANT", "/controle/support-fictif/fin")) {
            aller(chemin);
            assertEquals(List.of("The dog is in the house. The cat is in the street.", "in", "street"),
                    page.locator("[lang=en]").allTextContents(), chemin);
            assertEquals(List.of("in\u00a0: dans", "street\u00a0: rue"),
                    page.locator(".traductions li").allTextContents(), chemin);
        }
    }

    /** U11 et P1043 : à partir de 700 px, le texte est seul à gauche de la question et des réponses. */
    @ParameterizedTest
    @EnumSource(mode = EnumSource.Mode.EXCLUDE, names = "CLAVIER")
    void unTexteSupportLaisseLaQuestionAvecSesReponses(Fenetre fenetre) {
        fenetre.appliquer(page);
        for (var rang : List.of(0, 1)) {
            for (var etat : List.of("AVANT", "INDICE")) {
                aller("/controle/support-fictif/" + rang + "/" + etat);
                var texte = page.locator(".jeu-question > .support").boundingBox();
                var question = page.locator(".enonce-carte").boundingBox();
                var reponses = page.locator(".jeu-reponses").boundingBox();
                if (fenetre.largeur >= 700) {
                    assertTrue(texte.x + texte.width <= question.x, "question sous le texte");
                    assertTrue(texte.x + texte.width <= reponses.x, "réponses sur le texte");
                } else {
                    assertTrue(texte.y + texte.height <= question.y, "question avant le texte");
                }
                assertTrue(reponses.y + reponses.height <= fenetre.basLimite,
                        () -> etat + " : " + (reponses.y + reponses.height));
                assertEquals(List.of(), fenetre.defauts(page), etat);
            }
        }
    }

    private int rangDeLaBonne() {
        var bonne = page.locator(".proposition--juste").getAttribute("aria-label");
        return Integer.parseInt(bonne.replaceAll("\\D", ""));
    }

    private String texte(String selecteur) {
        return page.locator(selecteur).textContent().replaceAll("[\\s\\u00a0]+", " ").strip();
    }

    private void aller(String chemin) {
        assertEquals(200, page.navigate("http://localhost:" + port + chemin).status());
        page.evaluate("document.fonts.ready.then(() => true)");
    }
}
