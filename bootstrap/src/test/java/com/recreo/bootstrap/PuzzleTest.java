package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.ReducedMotion;
import com.recreo.application.Catalogue;
import com.recreo.domain.content.Descripteur;
import com.recreo.domain.content.ItemsEcrits;
import com.recreo.domain.content.Jeu;
import com.recreo.domain.content.Niveau;
import com.recreo.domain.content.Paquet;
import com.recreo.domain.mechanic.Mecanique;
import com.recreo.domain.mechanic.QuestionAComposer;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;
import java.util.stream.IntStream;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

/** G1, G2, G5 à G7, G9, D8, M4d, M4e, M4f, M4i, M4j et M9h sur de vraies parties. Plateaux identiques. */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Import(PuzzleTest.Jeux.class)
class PuzzleTest {

    private static final List<String> CHAT = List.of("ch", "a", "t");

    @TestConfiguration(proxyBeanMethods = false)
    static class Jeux {

        @Bean
        @Primary
        Catalogue catalogueAComposer() {
            var jeux = List.of(
                    jeu("chat", Niveau.CM1, Optional.of("Un animal qui miaule."), Optional.empty(), CHAT,
                            List.of("d")),
                    jeu("papa", Niveau.CP, Optional.empty(), Optional.of("Le mot est papa."),
                            List.of("p", "a", "p", "a"), List.of()));
            return () -> jeux;
        }

        private static Jeu jeu(String id, Niveau niveau, Optional<String> definition, Optional<String> voix,
                List<String> tuiles, List<String> enTrop) {
            var plateaux = IntStream.range(0, 3).mapToObj(i -> QuestionAComposer.ecrite("plateau-" + i, definition,
                    Optional.empty(), voix, tuiles, enTrop, Optional.of("Un indice."),
                    Optional.of("Une explication."))).toList();
            var paquet = new Paquet(id, new Descripteur("m", niveau, "d", "c"), List.of(),
                    new ItemsEcrits(plateaux));
            return new Jeu(id, id, "Compose.", Optional.empty(), Mecanique.PUZZLE, paquet, 3);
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

    @AfterEach
    void fermerLaPage() {
        page.context().close();
    }

    @Test
    void deuxAppuisPlacentUneTuileEtUnTroisiemeLaReprend() {
        jouer("chat");
        assertEquals("Un animal qui miaule.", page.locator(".enonce").textContent());
        assertEquals("Il restera 1 tuile.", page.locator(".case-vide").textContent());
        assertEquals("Il reste 3 places à remplir.", restants());
        assertEquals(0, page.locator(".bout").count());
        assertTrue(valider().isDisabled());

        tuile("ch").click();
        attendre();
        place(1).click();
        assertEquals("ch, place 1 sur 3", tuile("ch").getAttribute("aria-label"));
        assertEquals("Il reste 2 places à remplir.", restants());

        attendre();
        tuile("ch").click();
        assertEquals("ch", tuile("ch").getAttribute("aria-label"));
        assertEquals("Il reste 3 places à remplir.", restants());
    }

    /** D8 et G9. La tuile en trop reste en réserve (M4e). */
    @Test
    void unPlateauSeJoueAuClavier() {
        jouer("chat");
        for (int i = 0; i < CHAT.size(); i++) {
            tuile(CHAT.get(i)).focus();
            page.keyboard().press("Enter");
            place(i + 1).focus();
            page.keyboard().press("Space");
        }
        assertEquals("Valider", page.evaluate("document.activeElement.textContent"));
        assertEquals(1, reserve("d").count());
        page.keyboard().press("Enter");

        page.locator(".verdict--juste").waitFor();
        assertEquals("chat", page.locator(".verdict .mot").textContent());
        assertEquals("Une explication.", page.locator(".explication").textContent());
    }

    @Test
    void uneTuileGlisseeSePoseEtLacheeHorsDUnePlaceRevient() {
        jouer("chat");
        glisser(tuile("ch"), casier(2));
        assertEquals("ch, place 2 sur 3", tuile("ch").getAttribute("aria-label"));

        attendre();
        glisser(tuile("a"), page.locator(".consigne"));
        assertEquals(1, reserve("a").count());
        assertEquals(3, page.locator(".coeur--plein").count());
    }

    /** G5, G6 et T4 : la tuile juste reste sans mot dans sa place, la place refusée est inactive. */
    @Test
    void apresUneErreurLaTuileJusteResteEtLaPlaceRefuseeEstInactive() {
        jouer("chat");
        poser("ch", "t", "a");
        valider().click();
        page.locator(".verdict--faux").waitFor();

        assertEquals("Ce n'est pas ça. Il reste 2 places à remplir.",
                page.locator(".verdict-phrase").textContent().strip());
        assertEquals("ch, place 1 sur 3, juste", tuile("ch").getAttribute("aria-label"));
        assertFalse(page.locator(".casier .marque-mot").isVisible());
        assertTrue(page.locator(".casier .marque--etat .icone").isVisible());
        assertEquals("Juste", page.locator(".legende").innerText().strip());
        assertEquals(0, page.locator(".verdict .mot").count());

        attendre();
        tuile("t").click();
        assertTrue(place(2).isDisabled());
        assertFalse(place(3).isDisabled());
    }

    /** E3, E4, G7, T9 et E10 : le mot d'un seul tenant à la révélation puis à la fin de la partie. */
    @Test
    void laTroisiemeErreurRangeLeMotEtLaFinLeRelit() {
        jouer("chat");
        for (int plateau = 1; plateau <= 3; plateau++) {
            // Aucune tuile sur une place déjà refusée. Le « a » juste du troisième envoi reste acquis.
            for (var ordre : List.of(List.of("a", "t", "ch"), List.of("t", "ch", "a"), List.of("d", "a", "t"))) {
                poser(ordre.toArray(String[]::new));
                attendre();
                valider().click();
                attendre();
            }
            page.locator(".verdict--revele").waitFor();
            assertEquals("chat", page.locator(".verdict .mot").textContent());
            assertTrue(page.locator(".legende").innerText().contains("Réponse"));
            assertEquals(CHAT, page.locator(".casier .element-texte").allTextContents());
            page.locator(".verdict button").click();
            attendre();
        }
        assertEquals(List.of("chat", "chat", "chat"), page.locator(".revisions .mot").allTextContents());
    }

    /** M4i : avant la fin du plateau, le mot n'est écrit nulle part hors du bloc « Adulte » replié (M9h). */
    @Test
    void leMotNEstEcritNullePartAvantLaFinDuPlateau() {
        jouer("papa");
        assertLeMotEstAbsent();
        page.locator(".adulte summary").click();
        attendre();
        poser("a", "p", "a", "p");
        attendre();
        valider().click();
        page.locator(".verdict--faux").waitFor();
        assertLeMotEstAbsent();
    }

    private void assertLeMotEstAbsent() {
        var html = (String) page.evaluate("""
                () => {
                    const corps = document.body.cloneNode(true);
                    corps.querySelectorAll('.adulte details').forEach((bloc) => bloc.remove());
                    return corps.innerHTML;
                }""");
        assertFalse(Pattern.compile("(?i)\\bpapa\\b").matcher(html).find(), html);
        assertNull(page.locator(".adulte details").getAttribute("open"));
    }

    /** M4f : deux tuiles de même texte s'échangent. */
    @Test
    void deuxTuilesDeMemeTexteSontInterchangeables() {
        jouer("papa");
        var p = page.locator("[data-place] > [data-element][data-nom='p']");
        var a = page.locator("[data-place] > [data-element][data-nom='a']");
        for (int place = 1; place <= 4; place++) {
            attendre();
            // La dernière d'abord : l'ordre des rangs ne compte pas.
            (place % 2 == 1 ? p : a).last().click();
            attendre();
            place(place).click();
        }
        attendre();
        valider().click();

        page.locator(".verdict--juste").waitFor();
        assertEquals("papa", page.locator(".verdict .mot").textContent());
    }

    private void glisser(Locator depuis, Locator vers) {
        var a = depuis.boundingBox();
        var b = vers.boundingBox();
        page.mouse().move(a.x + a.width / 2, a.y + a.height / 2);
        page.mouse().down();
        page.mouse().move(b.x + b.width / 2, b.y + b.height / 2, new com.microsoft.playwright.Mouse.MoveOptions()
                .setSteps(8));
        page.mouse().up();
    }

    private void jouer(String jeu) {
        page = navigateur.newPage(Fenetre.PAYSAGE.options().setReducedMotion(ReducedMotion.REDUCE));
        page.navigate("http://localhost:" + port + "/jeux");
        page.locator("form[action$='/" + jeu + "'] button").click();
        page.locator("[data-plateau]").waitFor();
        attendre();
    }

    /** A2 et B8 : la page accepte les appuis, et le précédent n'est plus « au même endroit ». */
    private void attendre() {
        page.waitForTimeout(550);
        // P0844 : après un envoi, le nouvel écran peut arriver plus tard que ce délai.
        page.locator("#ecran[data-pret]").waitFor();
    }

    /** Pose les tuiles dans l'ordre des places. Une place acquise garde la sienne. */
    private void poser(String... noms) {
        for (int i = 0; i < noms.length; i++) {
            if (casier(i + 1).locator("[data-element]:disabled").count() == 1) {
                continue;
            }
            attendre();
            reserve(noms[i]).first().click();
            attendre();
            place(i + 1).click();
        }
    }

    private String restants() {
        return page.locator(".restants").textContent();
    }

    private Locator tuile(String nom) {
        return page.locator("[data-element][data-nom='" + nom + "']");
    }

    private Locator reserve(String nom) {
        return page.locator("[data-place] > [data-element][data-nom='" + nom + "']");
    }

    /** La place de rang {@code n}, à partir de 1. */
    private Locator casier(int n) {
        return page.locator("[data-cible='" + (n - 1) + "']");
    }

    private Locator place(int n) {
        return casier(n).locator("[data-placer]");
    }

    private Locator valider() {
        return page.locator("[data-valider]");
    }
}
