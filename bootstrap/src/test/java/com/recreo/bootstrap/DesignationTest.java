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
import com.recreo.domain.mechanic.Illustration;
import com.recreo.domain.mechanic.Mecanique;
import com.recreo.domain.mechanic.QuestionADesignation;
import com.recreo.domain.mechanic.QuestionADesignation.Cadre;
import com.recreo.domain.mechanic.QuestionADesignation.Zone;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

/** La désignation (M10) : une partie jouée, les cas que le contrôle d'écran refuse, M10f sur les jeux servis. */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Import({DesignationTest.Jeux.class, ControleEcrans.class})
class DesignationTest {

    @TestConfiguration(proxyBeanMethods = false)
    static class Jeux {

        @Bean
        @Primary
        Catalogue catalogueDeDesignation() {
            var jeux = Stream.concat(
                    servis().stream(),
                    Stream.of(
                            fictif("fictif-zones", new Cadre(5, 10, 25, 30), new Cadre(40, 10, 25, 30),
                                    new Cadre(70, 50, 25, 30)),
                            fictif("zones-fautives", new Cadre(5, 10, 8, 8), new Cadre(14, 10, 25, 30),
                                    new Cadre(70, 50, 25, 30))))
                    .toList();
            return () -> jeux;
        }
    }

    private static List<Jeu> servis() {
        return new CatalogueYaml("").jeux().stream().filter(jeu -> jeu.mecanique() == Mecanique.DESIGNATION).toList();
    }

    private static Jeu fictif(String id, Cadre gauche, Cadre milieu, Cadre droite) {
        var question = new QuestionADesignation("item-0", "Montre le milieu.",
                new Illustration("image-fictive", "Un rectangle gris."),
                List.of(new Zone("gauche", "en haut, à gauche", gauche), new Zone("milieu", "en haut, au milieu",
                        milieu), new Zone("droite", "en bas, à droite", droite)),
                "milieu", Optional.of("Cherche entre les deux autres."));
        var paquet = new Paquet(id, new Descripteur("m", Niveau.CP, "d", "c"), List.of(),
                new ItemsEcrits(List.of(question)));
        return new Jeu(id, id, "Montre l'endroit.", Optional.empty(), Mecanique.DESIGNATION, paquet, 1);
    }

    static Playwright playwright;
    static Browser navigateur;

    @LocalServerPort
    int port;

    Page page;
    final List<String> envois = new ArrayList<>();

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
        envois.clear();
        page = navigateur.newPage(new Browser.NewPageOptions()
                .setViewportSize(360, 640)
                .setReducedMotion(ReducedMotion.REDUCE));
        page.onRequest(requete -> {
            if (requete.url().endsWith("/partie/reponse")) {
                envois.add(requete.postData());
            }
        });
    }

    @AfterEach
    void fermerLaPage() {
        page.close();
    }

    @ParameterizedTest
    @CsvSource({"360, 640", "744, 551"})
    void unePartieSeJoueAuClavierJusquALEcranDeFin(int largeur, int hauteur) throws IOException {
        page.setViewportSize(largeur, hauteur);
        aller("/jeux");
        page.getByText("fictif-zones").click();
        pret();
        assertEquals(List.of(), defauts(), "avant");

        // M10d et M10e : même contour partout, rien d'écrit sur le dessin.
        var contours = "z => z.map(e => getComputedStyle(e).border).join('|')";
        var zones = page.locator("button.zone");
        var contour = (String) zones.first().evaluate("e => getComputedStyle(e).border");
        zones.nth(1).hover();
        assertEquals(String.join("|", contour, contour, contour), zones.evaluateAll(contours));
        assertEquals("", page.locator(".dessin").innerText().strip());

        // M10a : un appui hors de toute zone ne fait rien.
        page.locator(".dessin img").click(new com.microsoft.playwright.Locator.ClickOptions()
                .setPosition(3, 3));
        assertEquals(List.of(), envois);

        // M10j : ordre du paquet, Entrée puis Espace.
        page.keyboard().press("Tab");
        assertEquals("en haut, à gauche", page.locator(":focus").getAttribute("aria-label"));
        page.keyboard().press("Enter");
        pret();
        var essayee = page.locator(".zone--essayee");
        assertEquals("en haut, à gauche, déjà essayée", essayee.getAttribute("aria-label"));
        assertTrue(essayee.isDisabled());
        assertEquals(1, essayee.locator("svg").count());
        assertEquals("Cherche entre les deux autres.", page.locator(".indice").textContent());
        assertEquals(0, page.locator(".libelle").count());
        assertEquals(List.of(), defauts(), "après une erreur");

        page.getByLabel("en bas, à droite").press("Space");
        pret();
        assertEquals("en haut, au milieu", page.locator(".libelle").textContent());
        assertEquals("en haut, au milieu, la bonne réponse",
                page.locator(".zone--juste").getAttribute("aria-label"));
        assertEquals(3, page.locator("button.zone:disabled").count());
        assertFalse(page.locator(".details").textContent().contains("La réponse"));
        assertEquals(List.of(), defauts(), "révélation");

        page.getByText("Continuer").click();
        page.locator(".revisions .zone--juste").waitFor();
        assertEquals("en haut, au milieu", page.locator(".revisions .libelle").textContent());
        assertEquals(List.of(), defauts(), "fin");
    }

    /** ADR-0007 : les cas fautifs de la mécanique. L'exception du dessin ne couvre pas deux zones entre elles. */
    @Test
    void leControleRefuseDesZonesPetitesProchesOuSuperposees() throws IOException {
        aller("/controle/zones-fautives/0/AVANT");
        var defauts = defauts().toString();
        assertTrue(defauts.contains("cible de 27 x "), defauts);
        assertTrue(defauts.contains("cibles trop proches"), defauts);

        aller("/controle/fictif-zones/0/AVANT");
        page.locator("button.zone").first().evaluate("e => e.style.left = '35%'");
        var superposees = defauts().toString();
        assertTrue(superposees.contains("superposition : button.zone"), superposees);
    }

    /** M10f : l'énoncé et le dessin entier sont visibles ensemble à l'arrivée. */
    @ParameterizedTest
    @CsvSource({"360, 640", "744, 551"})
    void lEnonceEtLeDessinEntierTiennentDansLaFenetre(int largeur, int hauteur) {
        page.setViewportSize(largeur, hauteur);
        assertFalse(servis().isEmpty());
        for (var jeu : servis()) {
            for (int rang = 0; rang < ControleEcrans.questions(jeu).size(); rang++) {
                aller("/controle/" + jeu.id() + "/" + rang + "/AVANT");
                var enonce = page.locator(".enonce").boundingBox();
                var dessin = page.locator(".dessin").boundingBox();
                String ou = jeu.id() + " " + rang + " bas du dessin " + (dessin.y + dessin.height);
                assertTrue(enonce.y >= 0 && dessin.y + dessin.height <= hauteur, ou);
            }
        }
    }

    /** P0421 : après la réponse, page en haut, le libellé et "Continuer" se voient en entier aux deux fenêtres. */
    @ParameterizedTest
    @CsvSource({"360, 640", "744, 551"})
    void apresLaReponseLeLibelleEtContinuerTiennentDansLaFenetre(int largeur, int hauteur) {
        page.setViewportSize(largeur, hauteur);
        var mesures = new ArrayList<String>();
        var coupes = new ArrayList<String>();
        for (var jeu : servis()) {
            for (int rang = 0; rang < ControleEcrans.questions(jeu).size(); rang++) {
                aller("/controle/" + jeu.id() + "/" + rang + "/REVELATION");
                var libelle = page.locator(".libelle").boundingBox();
                var suite = page.getByText("Continuer").boundingBox();
                double basLibelle = libelle.y + libelle.height;
                double bas = suite.y + suite.height;
                var mesure = jeu.id() + " " + rang + " libelle " + Math.round(libelle.y) + "-" + Math.round(basLibelle)
                        + " Continuer " + Math.round(suite.y) + "-" + Math.round(bas);
                mesures.add(mesure);
                if (basLibelle > hauteur || bas > hauteur) {
                    coupes.add(mesure);
                }
            }
        }
        System.out.println("P0421" + System.lineSeparator() + String.join(System.lineSeparator(), mesures));
        assertEquals(List.of(), coupes);
    }

    private List<?> defauts() throws IOException {
        page.evaluate("document.fonts.ready.then(() => true)");
        try (var flux = getClass().getResourceAsStream("/controle-ecran.js")) {
            return (List<?>) page.evaluate(new String(flux.readAllBytes(), StandardCharsets.UTF_8));
        }
    }

    private void aller(String chemin) {
        assertEquals(200, page.navigate("http://localhost:" + port + chemin).status());
        page.evaluate("document.fonts.ready.then(() => true)");
    }

    private void pret() {
        page.locator("#ecran[data-pret]").waitFor();
    }
}
