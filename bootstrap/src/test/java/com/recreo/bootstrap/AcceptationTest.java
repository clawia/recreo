package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.BoundingBox;
import com.microsoft.playwright.options.ReducedMotion;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.recreo.adapters.content.CatalogueYaml;
import com.recreo.domain.content.Jeu;
import com.recreo.domain.content.Niveau;
import com.recreo.domain.mechanic.Mecanique;
import com.recreo.domain.mechanic.Question;
import com.recreo.domain.mechanic.QuestionAAssocier;
import com.recreo.domain.mechanic.QuestionAChoix;
import com.recreo.domain.mechanic.QuestionASituer;
import com.recreo.domain.mechanic.SupportAnglais;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;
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
import org.springframework.boot.test.web.server.LocalServerPort;
import org.yaml.snakeyaml.Yaml;

/**
 * Acceptation de S4-1, S4-3 et S4-4 : les jeux servis se jouent en entier, au doigt aux trois fenêtres puis au
 * clavier. Les jeux sont choisis par leur mécanique et leur forme, jamais par leur paquet.
 */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class AcceptationTest {

    private static final List<Jeu> SERVIS = new CatalogueYaml("").jeux();

    static Playwright playwright;
    static Browser navigateur;

    @LocalServerPort
    int port;

    BrowserContext contexte;
    Page page;
    Fenetre fenetre;
    boolean clavier;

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
        if (contexte != null) {
            contexte.close();
            contexte = null;
        }
    }

    static Stream<Jeu> droites() {
        return SERVIS.stream().filter(jeu -> jeu.mecanique() == Mecanique.DROITE_GRADUEE);
    }

    static Stream<Jeu> motsEnImages() {
        return SERVIS.stream().filter(jeu -> jeu.mecanique() == Mecanique.CHOIX
                && questions(jeu).stream().anyMatch(q -> q instanceof QuestionAChoix choix
                        && choix.propositionsEnImages() && !choix.bonneReponse().startsWith("oeuvre-")));
    }

    static Stream<Jeu> supports() {
        return SERVIS.stream().filter(jeu -> jeu.mecanique() == Mecanique.CHOIX
                && questions(jeu).stream().anyMatch(q -> q instanceof QuestionAChoix choix
                        && (choix.texteSupport().isPresent() || choix.supportAnglais().isPresent())));
    }

    static Stream<Jeu> scenes() {
        return SERVIS.stream().filter(jeu -> jeu.mecanique() == Mecanique.ASSOCIER
                && questions(jeu).stream().anyMatch(q -> q instanceof QuestionAAssocier plateau
                        && plateau.illustration().filter(i -> !i.id().startsWith("oeuvre-")).isPresent()));
    }

    static Stream<Arguments> droitesAuDoigt() {
        return auDoigt(droites());
    }

    static Stream<Arguments> motsAuDoigt() {
        return auDoigt(motsEnImages());
    }

    static Stream<Arguments> supportsAuDoigt() {
        return auDoigt(supports());
    }

    static Stream<Arguments> scenesAuDoigt() {
        return auDoigt(scenes());
    }

    private static Stream<Arguments> auDoigt(Stream<Jeu> jeux) {
        return jeux.flatMap(jeu -> Stream.of(Fenetre.PORTRAIT_ETROIT, Fenetre.PORTRAIT, Fenetre.PAYSAGE)
                .map(f -> Arguments.of(jeu, f)));
    }

    /** Sans ceci, une sélection vide ne jouerait rien et resterait verte. */
    @Test
    void lesJeuxDuSprintSontServis() {
        var avecDroite = droites().map(AcceptationTest::niveau).collect(Collectors.toSet());
        assertTrue(avecDroite.containsAll(List.of(Niveau.CP, Niveau.CM1, Niveau.CM2)), avecDroite::toString);
        assertTrue(motsEnImages().anyMatch(jeu -> niveau(jeu) == Niveau.CP), "aucun mot en images au CP");
        var avecSupport = Stream.concat(supports(), scenes())
                .map(jeu -> niveau(jeu) + " " + jeu.paquet().descripteur().matiere())
                .collect(Collectors.toSet());
        assertTrue(avecSupport.containsAll(List.of("CP Enseignement moral et civique", "CP Questionner le monde",
                "CM1 Français", "CM1 Langues vivantes (anglais)")), avecSupport::toString);
    }

    /** S4-1, M7c et D8 au doigt : un appui pose le curseur, un autre le corrige, « Valider » juge. */
    @ParameterizedTest
    @MethodSource("droitesAuDoigt")
    void uneDroiteSeJoueAuDoigt(Jeu jeu, Fenetre f) {
        jouerUneDroite(jeu, f, false);
    }

    /** S4-1, M7c et M7n au clavier. */
    @ParameterizedTest
    @MethodSource("droites")
    void uneDroiteSeJoueAuClavier(Jeu jeu) {
        jouerUneDroite(jeu, Fenetre.PAYSAGE, true);
    }

    /** S4-3 au doigt : A6, A8, et la partie jusqu'à la fin. */
    @ParameterizedTest
    @MethodSource("motsAuDoigt")
    void unMotSeLitEtSonImageSeToucheAuDoigt(Jeu jeu, Fenetre f) {
        jouerUnChoix(jeu, f, false);
    }

    @ParameterizedTest
    @MethodSource("motsEnImages")
    void unMotEtSesImagesSeJouentAuClavier(Jeu jeu) {
        jouerUnChoix(jeu, Fenetre.PAYSAGE, true);
    }

    /** S4-4, M8b au doigt : le support reste après une erreur et à la révélation. */
    @ParameterizedTest
    @MethodSource("supportsAuDoigt")
    void uneQuestionAvecSupportSeJoueAuDoigt(Jeu jeu, Fenetre f) {
        jouerUnChoix(jeu, f, false);
    }

    @ParameterizedTest
    @MethodSource("supports")
    void uneQuestionAvecSupportSeJoueAuClavier(Jeu jeu) {
        jouerUnChoix(jeu, Fenetre.PAYSAGE, true);
    }

    /** S4-4, PO1 et PO6 : tous les plateaux sont joués, la scène reste entière à chaque pose. */
    @ParameterizedTest
    @MethodSource("scenesAuDoigt")
    void uneSceneSeRangeAuDoigt(Jeu jeu, Fenetre f) {
        jouerUneScene(jeu, f, false);
    }

    @ParameterizedTest
    @MethodSource("scenes")
    void uneSceneSeRangeAuClavier(Jeu jeu) {
        jouerUneScene(jeu, Fenetre.PAYSAGE, true);
    }

    private void jouerUneDroite(Jeu jeu, Fenetre f, boolean auClavier) {
        ouvrir(jeu, f, auClavier);
        for (int manche = 0; manche < jeu.nombreDeManches(); manche++) {
            var question = droiteAffichee(jeu);
            int juste = Integer.parseInt(question.bonneReponse());
            var rangs = new ArrayList<Integer>();
            if (manche == 0) {
                rangs.add(juste == 0 ? 1 : juste - 1);
            }
            rangs.add(juste);
            for (int rang : rangs) {
                assertEquals(0, page.locator("input[type=radio]:checked").count(), jeu.id());
                assertTrue(page.locator("[data-valider]").isDisabled(), "M7g " + jeu.id());
                if (auClavier) {
                    cocherAuClavier(rang);
                } else {
                    // Un premier appui à côté, puis la correction.
                    page.locator("[data-droite] .graduation:has(input:enabled):not([data-graduation='" + rang + "'])")
                            .first().tap();
                    colonne(rang).tap();
                }
                assertEquals(String.valueOf(rang),
                        page.locator("input[type=radio]:checked").getAttribute("value"), jeu.id());
                if (auClavier) {
                    page.keyboard().press("Enter");
                } else {
                    page.locator("[data-valider]").tap();
                }
                verdict(rang == juste);
                pasDeDefilementHorizontal(jeu);
            }
            continuer();
        }
        finie(jeu);
    }

    private void jouerUnChoix(Jeu jeu, Fenetre f, boolean auClavier) {
        ouvrir(jeu, f, auClavier);
        var vues = new HashSet<String>();
        for (int manche = 0; manche < jeu.nombreDeManches(); manche++) {
            var question = choixAffiche(jeu);
            assertTrue(vues.add(question.id()), "question répétée " + jeu.id() + " " + question.id());
            boolean enImages = question.propositionsEnImages() && !question.bonneReponse().startsWith("oeuvre-");
            if (enImages) {
                controlerLesImages(jeu, question);
            }
            var reponses = new ArrayList<String>();
            if (manche == 0) {
                reponses.add(question.propositions().stream().filter(p -> !question.juste(p)).findFirst()
                        .orElseThrow());
            }
            reponses.add(question.bonneReponse());
            for (var reponse : reponses) {
                supportVisible(question);
                var bouton = proposition(reponse);
                if (auClavier) {
                    tabJusqua(bouton);
                    page.keyboard().press("Enter");
                } else {
                    bouton.tap();
                }
                verdict(question.juste(reponse));
                supportVisible(question);
                pasDeDefilementHorizontal(jeu);
            }
            continuer();
        }
        finie(jeu);
    }

    private void jouerUneScene(Jeu jeu, Fenetre f, boolean auClavier) {
        ouvrir(jeu, f, auClavier);
        var scenes = new HashSet<String>();
        for (int manche = 0; manche < jeu.nombreDeManches(); manche++) {
            var plateau = plateauAffiche(jeu);
            assertTrue(scenes.add(plateau.id()), "plateau répété " + plateau.id());
            sceneEntiere(jeu);
            var solution = new LinkedHashMap<String, String>();
            for (int i = 0; i < plateau.elements().size(); i++) {
                solution.put(plateau.elements().get(i).texte(), plateau.cibles().get(plateau.solution().get(i)));
            }
            if (manche == 0) {
                // Deux éléments de cibles différentes échangés, le reste à sa place.
                var fausse = new LinkedHashMap<>(solution);
                var premier = solution.keySet().iterator().next();
                var autre = solution.keySet().stream()
                        .filter(e -> !solution.get(e).equals(solution.get(premier))).findFirst().orElseThrow();
                fausse.put(premier, solution.get(autre));
                fausse.put(autre, solution.get(premier));
                ranger(jeu, fausse);
                verdict(false);
                sceneEntiere(jeu);
            }
            ranger(jeu, solution);
            verdict(true);
            continuer();
        }
        finie(jeu);
    }

    /** Par les noms : l'ordre des éléments et des cibles est tiré à chaque partie. */
    private void ranger(Jeu jeu, Map<String, String> solution) {
        solution.forEach((nom, categorie) -> {
            var element = page.locator("[data-element][data-nom=\"" + nom + "\"]");
            var cible = page.locator("[data-cible]").filter(new Locator.FilterOptions()
                    .setHas(page.locator("[data-placer] span").getByText(categorie, new Locator.GetByTextOptions()
                            .setExact(true))));
            if (element.isDisabled() || cible.locator(element).count() == 1) {
                return;
            }
            if (page.locator("[data-cible]").locator(element).count() == 1) {
                activer(element);
            }
            activer(element);
            sceneEntiere(jeu);
            activer(cible.locator("[data-placer]"));
            assertEquals(1, cible.locator(element).count(), jeu.id() + " " + nom);
            sceneEntiere(jeu);
        });
        activer(page.locator("[data-valider]"));
    }

    private void activer(Locator cible) {
        if (clavier) {
            tabJusqua(cible);
            page.keyboard().press("Enter");
        } else {
            cible.tap();
        }
    }

    private void controlerLesImages(Jeu jeu, QuestionAChoix question) {
        String ou = jeu.id() + " " + question.enonce() + " " + fenetre;
        var images = page.locator(".oeuvres .proposition img").all();
        assertEquals(question.propositions().size(), images.size(), ou);
        for (var image : images) {
            var boite = image.boundingBox();
            assertTrue(boite.width >= 148, ou + " : largeur " + boite.width);
            assertTrue(boite.y + boite.height <= fenetre.basLimite, ou + " : bas " + (boite.y + boite.height));
        }
        var mot = page.locator("[data-enonce] .enonce").boundingBox();
        assertTrue(mot.y >= 0 && mot.y + mot.height <= fenetre.basLimite, ou + " : mot hors de la fenêtre");
        var html = page.content();
        for (var nom : nomsDesFausses(jeu, question.enonce())) {
            assertFalse(html.contains(nom), "A8 " + ou + " : " + nom);
        }
    }

    @SuppressWarnings("unchecked")
    private static List<String> nomsDesFausses(Jeu jeu, String mot) {
        try (var flux = AcceptationTest.class.getResourceAsStream("/contenu/" + jeu.paquet().id() + ".yaml")) {
            Map<String, Object> paquet = new Yaml().load(flux);
            return ((List<Map<String, Object>>) paquet.get("items")).stream()
                    .filter(item -> mot.equals(item.get("mot")))
                    .flatMap(item -> ((List<Map<String, String>>) item.get("distracteurs")).stream())
                    .map(faux -> faux.get("nom"))
                    .toList();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private void supportVisible(QuestionAChoix question) {
        if (question.texteSupport().isPresent() || question.supportAnglais().isPresent()) {
            assertTrue(page.locator(".jeu-question > .support").isVisible(), "M8b " + question.id());
        }
    }

    private void sceneEntiere(Jeu jeu) {
        BoundingBox scene = page.locator(".plateau-support img").boundingBox();
        assertTrue(scene.y >= -1 && scene.y + scene.height <= fenetre.basLimite + 1,
                () -> "PO6 " + jeu.id() + " " + fenetre + " : scène de " + scene.y + " à " + (scene.y + scene.height));
    }

    private void ouvrir(Jeu jeu, Fenetre f, boolean auClavier) {
        fenetre = f;
        clavier = auClavier;
        contexte = navigateur.newContext(new Browser.NewContextOptions()
                .setViewportSize(f.largeur, f.hauteur).setHasTouch(!auClavier).setReducedMotion(ReducedMotion.REDUCE));
        contexte.addInitScript(PartieTest.SANS_DELAI_A2);
        page = contexte.newPage();
        page.navigate("http://localhost:" + port + "/jeux");
        page.locator("form[action$='/jeux/" + jeu.id() + "'] button").click();
        pret();
    }

    private void pret() {
        page.locator("#ecran[data-pret]").waitFor();
    }

    private void verdict(boolean juste) {
        page.locator(juste ? ".verdict--juste" : ".verdict--faux").waitFor();
        pret();
    }

    private void continuer() {
        var bouton = page.locator("[data-verdict] button[type=submit]");
        activer(bouton);
        page.locator(".verdict--juste").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.DETACHED));
        pret();
    }

    private void finie(Jeu jeu) {
        assertTrue(page.getByText("La partie est finie").isVisible(), jeu.id());
    }

    /** D8 : la cible s'atteint à la tabulation et son focus se voit. */
    private void tabJusqua(Locator cible) {
        for (int i = 0; i < 40; i++) {
            if ((boolean) cible.evaluate("e => e === document.activeElement")) {
                focusVisible();
                return;
            }
            page.keyboard().press("Tab");
        }
        throw new AssertionError("hors d'atteinte au clavier : " + cible);
    }

    private void cocherAuClavier(int rang) {
        var radios = page.locator("[data-droite] input[type=radio]");
        for (int i = 0; i < 40; i++) {
            if ((boolean) page.evaluate("document.activeElement.type === 'radio'")) {
                break;
            }
            page.keyboard().press("Tab");
        }
        // M7n : la première flèche coche la graduation qui a le focus, le navigateur cocherait la suivante (P0905).
        var focalisee = (String) page.evaluate("document.activeElement.value");
        page.keyboard().press("ArrowRight");
        assertEquals(focalisee, page.locator("input[type=radio]:checked").getAttribute("value"), "M7n");
        focusVisible();
        for (int i = 0; i < 2 * radios.count(); i++) {
            var coche = Integer.parseInt(page.locator("input[type=radio]:checked").getAttribute("value"));
            if (coche == rang) {
                focusVisible();
                return;
            }
            page.keyboard().press(coche < rang ? "ArrowRight" : "ArrowLeft");
        }
        throw new AssertionError("graduation hors d'atteinte au clavier : " + rang);
    }

    private void focusVisible() {
        var contour = (String) page.evaluate("""
                () => {
                    const actif = document.activeElement;
                    const vu = actif.type === 'radio' ? actif.closest('label') : actif;
                    const style = getComputedStyle(vu);
                    return style.outlineStyle !== 'none' && parseFloat(style.outlineWidth) >= 2
                            ? '' : vu.outerHTML.slice(0, 200);
                }""");
        assertEquals("", contour, "D8 : focus invisible");
    }

    private void pasDeDefilementHorizontal(Jeu jeu) {
        assertTrue((boolean) page.evaluate(
                "document.documentElement.scrollWidth <= document.documentElement.clientWidth"), jeu.id());
    }

    private Locator colonne(int rang) {
        return page.locator("[data-droite] [data-graduation='" + rang + "']");
    }

    private Locator proposition(String valeur) {
        return page.locator("button.proposition[value=\"" + valeur.replace("\"", "\\\"") + "\"]");
    }

    private QuestionASituer droiteAffichee(Jeu jeu) {
        var nombre = lu("[data-enonce] .enonce");
        var reperes = page.locator(".ecrits > .repere").allTextContents().stream().map(AcceptationTest::net).toList();
        return trouvee(jeu, questions(jeu).stream()
                .map(QuestionASituer.class::cast)
                .filter(q -> net(q.enonce()).equals(nombre)
                        && q.reperes().stream().map(AcceptationTest::net).toList().equals(reperes)));
    }

    private QuestionAChoix choixAffiche(Jeu jeu) {
        var enonce = lu("[data-enonce] .enonce");
        var support = page.locator(".jeu-question > .support").count() == 0 ? "" : lu(".jeu-question > .support");
        return trouvee(jeu, questions(jeu).stream()
                .map(QuestionAChoix.class::cast)
                .filter(q -> net(q.enonce()).equals(enonce)
                        && q.texteSupport().or(() -> q.supportAnglais().map(SupportAnglais::texte))
                                .map(texte -> support.startsWith(net(texte))).orElse(true)));
    }

    private QuestionAAssocier plateauAffiche(Jeu jeu) {
        var image = page.locator(".plateau-support img").getAttribute("src");
        return trouvee(jeu, questions(jeu).stream()
                .map(QuestionAAssocier.class::cast)
                .filter(q -> image.endsWith("/" + q.illustration().orElseThrow().id() + ".svg")));
    }

    private static <T> T trouvee(Jeu jeu, Stream<T> questions) {
        return questions.findFirst()
                .orElseThrow(() -> new AssertionError("question affichée introuvable : " + jeu.id()));
    }

    private String lu(String selecteur) {
        return net(page.locator(selecteur).textContent());
    }

    private static String net(String texte) {
        return texte.replaceAll("[\\s\\u00a0\\u202f]+", " ").strip();
    }

    private static Niveau niveau(Jeu jeu) {
        return jeu.paquet().descripteur().niveau();
    }

    private static List<Question> questions(Jeu jeu) {
        return jeu.paquet().source().questions(new Random(1));
    }
}
