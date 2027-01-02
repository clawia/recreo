package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.CDPSession;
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
import com.recreo.domain.mechanic.QuestionAAssocier;
import com.recreo.domain.mechanic.QuestionAAssocier.Element;
import com.recreo.domain.mechanic.QuestionAAssocier.Forme;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.IntStream;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

/** G1, G2, D8 et M2 sur de vraies parties. Les trois plateaux sont identiques : le tirage n'y change rien. */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Import(AssocierTest.Jeux.class)
class AssocierTest {

    private static final List<String> ANIMAUX = List.of("chat", "loup", "merle", "pie", "carpe", "truite");
    private static final List<String> CLASSES = List.of("Poils", "Plumes", "Écailles", "Coquille");

    private static final List<String> PHRASES = List.of("Le lion dévore sa proie.", "Le chat ronfle.",
            "Le loup détale.");
    private static final String SENS = "manger avec une très grande avidité";

    /** La catégorie juste de chaque élément. */
    private static final Map<String, String> RANGEMENT = Map.of("chat", "Poils", "loup", "Poils",
            "merle", "Plumes", "pie", "Plumes", "carpe", "Écailles", "truite", "Coquille");

    private static final Map<String, String> PAIRES = Map.of("1", "un", "2", "deux", "3", "trois");

    @TestConfiguration(proxyBeanMethods = false)
    static class Jeux {

        @Bean
        @Primary
        Catalogue catalogueAAssocier() {
            var classer = plateaux(Forme.CLASSER, ANIMAUX, CLASSES, List.of(0, 0, 1, 1, 2, 3));
            var relier = plateaux(Forme.RELIER, List.of("1", "2", "3"), List.of("un", "deux", "trois", "sept"),
                    List.of(0, 1, 2));
            var phrases = plateaux(Forme.RELIER, PHRASES, List.of(SENS, "dormir", "courir", "chanter"),
                    List.of(0, 1, 2));
            var jeux = List.of(jeu("classer", classer), jeu("relier", relier), jeu("phrases", phrases));
            return () -> jeux;
        }

        private static List<QuestionAAssocier> plateaux(Forme forme, List<String> elements, List<String> cibles,
                List<Integer> solution) {
            return IntStream.range(0, 3)
                    .mapToObj(i -> new QuestionAAssocier("plateau-" + i, forme, List.of(), Optional.empty(),
                            elements.stream().map(Element::ecrit).toList(), cibles, solution,
                            Optional.of("Un indice."), Optional.of("Une explication.")))
                    .toList();
        }

        private static Jeu jeu(String id, List<QuestionAAssocier> plateaux) {
            var paquet = new Paquet(id, new Descripteur("m", Niveau.CM1, "d", "c"), List.of(),
                    new ItemsEcrits(plateaux));
            return new Jeu(id, id, "Range.", Optional.empty(), Mecanique.ASSOCIER, paquet, 3);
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
        page = navigateur.newPage(Fenetre.PAYSAGE.options().setReducedMotion(ReducedMotion.REDUCE));
    }

    @AfterEach
    void fermerLaPage() {
        page.close();
    }

    @Test
    void deuxAppuisPlacentUnElementEtUnTroisiemeLeReprend() {
        jouer("classer");
        assertEquals("Il reste 6 éléments à placer.", page.locator(".restants").textContent());
        assertTrue(valider().isDisabled());

        element("chat").click();
        assertEquals("true", element("chat").getAttribute("aria-pressed"));
        assertTrue(element("chat").innerText().contains("Choisi"));
        cible("Plumes").click();

        assertEquals("chat, dans Plumes", element("chat").getAttribute("aria-label"));
        assertEquals(1, cible("Plumes").locator("[data-element]").count());
        assertEquals("Il reste 5 éléments à placer.", page.locator(".restants").textContent());

        attendre();
        element("chat").click();
        assertEquals(0, cible("Plumes").locator("[data-element]").count());
        assertEquals("chat", element("chat").getAttribute("aria-label"));
        assertEquals("Il reste 6 éléments à placer.", page.locator(".restants").textContent());
    }

    /** B8 : un appui sur l'élément choisi annule, un appui sur un élément posé place l'élément choisi. */
    @Test
    void lAppuiSurLElementChoisiAnnuleEtLAppuiSurUnElementPoseYPlace() {
        jouer("classer");
        element("chat").click();
        attendre();
        element("chat").click();
        assertEquals(0, page.locator("[aria-pressed]").count());

        placer("chat", "Poils");
        element("loup").click();
        element("chat").click();

        assertEquals(2, cible("Poils").locator("[data-element]").count());
    }

    /** B8 : sans ce délai, le second appui tombe sur l'élément posé et le renvoie. */
    @Test
    void unDoubleAppuiNeRenvoiePasLElement() {
        jouer("classer");
        element("chat").click();
        var depot = cible("Poils").locator("[data-depot]").boundingBox();
        page.mouse().dblclick(depot.x + depot.width / 2, depot.y + depot.height / 2);

        assertEquals(1, cible("Poils").locator("[data-element]").count());
    }

    /** G2 : un appui à côté ne déplace rien et ne coûte rien. */
    @Test
    void unGesteManqueNeChangeRien() {
        jouer("classer");
        element("chat").click();
        page.locator(".consigne").click();

        assertEquals(1, reserve("chat").count());
        assertEquals("true", element("chat").getAttribute("aria-pressed"));
        assertEquals("Il reste 6 éléments à placer.", page.locator(".restants").textContent());
    }

    /** M2e, M2g, E1, E8 : les justes restent, les autres reviennent, leur cible refusée est inactive. */
    @Test
    void apresUneErreurLesJustesRestentEtLaCibleRefuseeEstInactive() {
        jouer("classer");
        ANIMAUX.forEach(animal -> placer(animal, "Poils"));
        valider().click();
        page.locator(".verdict--faux").waitFor();

        assertEquals("Ce n'est pas ça. Il reste 4 éléments à replacer.",
                page.locator(".verdict-phrase").innerText().strip());
        assertEquals("Un indice.", page.locator(".indice").textContent());
        assertTrue(element("chat").isDisabled());
        assertEquals("chat, dans Poils, juste", element("chat").getAttribute("aria-label"));
        assertEquals("merle, à replacer", element("merle").getAttribute("aria-label"));
        assertEquals(1, reserve("merle").count());
        assertEquals(3, page.locator(".coeur--plein").count());

        attendre();
        element("merle").click();
        var refusee = cible("Poils");
        assertTrue(refusee.getAttribute("class").contains("cible--refusee"));
        assertTrue(refusee.locator("[data-placer]").isDisabled());
        refusee.click();
        assertEquals(1, reserve("merle").count());
        attendre();
        element("chat").click(new Locator.ClickOptions().setForce(true));
        assertEquals("true", element("merle").getAttribute("aria-pressed"), "un verrou ne réagit pas");
    }

    /** E3, E4, M2i, E9, E10 : révélation à la troisième erreur, puis l'écran de fin compte des plateaux. */
    @Test
    void laTroisiemeErreurReveleEtLaFinRelitLesPlateauxRanges() {
        jouer("classer");
        for (int plateau = 1; plateau <= 3; plateau++) {
            assertEquals("Plateau " + plateau + " sur 3", page.locator(".avancement").textContent());
            for (int essai = 0; essai < 3; essai++) {
                ranger();
                valider().click();
                attendre();
            }
            page.locator(".verdict--revele").waitFor();
            assertEquals("Une explication.", page.locator(".explication").textContent());
            assertTrue(element("truite").innerText().contains("Réponse"));
            assertEquals(0, page.locator(".reserve, .envoi").count());
            assertEquals(3 - plateau, page.locator(".coeur--plein").count());
            page.locator(".verdict button").click();
            attendre();
        }
        assertEquals("Tu n’as trouvé aucun plateau du premier coup.", page.locator(".trouvees").textContent());
        assertEquals("Tu as joué 3 plateaux.", page.locator(".jouees").textContent());
        assertEquals(3, page.locator(".rangement").count());
        assertTrue(lignes().contains("carpe va avec Écailles"), () -> lignes().toString());
    }

    /** P1443, P1450, ES1 à ES3 : une flèche dessinée à la place du deux-points, jamais seule en fin de ligne. */
    @Test
    void laFinRelieParUneFlecheEtPasParUnDeuxPoints() {
        var cibles = List.of(SENS, "dormir", "courir", "chanter");
        jouer("phrases");
        for (int plateau = 1; plateau <= 3; plateau++) {
            // Trois erreurs : chaque phrase passe par les trois cibles qui ne sont pas la sienne.
            for (int decalage = 1; decalage <= 3; decalage++) {
                for (int i = 0; i < PHRASES.size(); i++) {
                    placer(PHRASES.get(i), cibles.get((i + decalage) % cibles.size()));
                }
                valider().click();
                attendre();
            }
            page.locator(".verdict--revele").waitFor();
            page.locator(".verdict button").click();
            attendre();
        }
        page.locator(".revisions").waitFor();

        assertEquals(List.of("Le chat ronfle. va avec dormir", "Le lion dévore sa proie. va avec " + SENS,
                "Le loup détale. va avec courir"), lignes().stream().distinct().sorted().toList());
        var fleches = page.locator(".rangement .lien > svg.icone--droite");
        assertEquals(9, fleches.count());
        assertEquals("true", fleches.first().getAttribute("aria-hidden"));
        for (int largeur = 280; largeur <= 640; largeur += 8) {
            page.setViewportSize(largeur, 800);
            var coupes = (Number) page.evaluate(
                    "() => [...document.querySelectorAll('.lien')].filter(l => l.getClientRects().length > 1).length");
            assertEquals(0, coupes.intValue(), "flèche séparée du premier mot à " + largeur);
        }
    }

    private List<String> lignes() {
        return page.locator(".rangement li").allTextContents().stream()
                .map(ligne -> ligne.replaceAll("\\s+", " ").strip()).toList();
    }

    /** M2b, M2j : une cible reçoit un élément, l'ancien revient, et la case qui reste est annoncée. */
    @Test
    void relierRendLAncienElementEtAnnonceLaCaseVide() {
        jouer("relier");
        assertEquals("Il restera une case vide.", page.locator(".case-vide").textContent());
        placer("1", "un");
        placer("2", "un");

        assertEquals(1, reserve("1").count());
        assertEquals("2, dans un", element("2").getAttribute("aria-label"));

        attendre();
        element("2").click();
        PAIRES.forEach(this::placer);
        valider().click();

        page.locator(".verdict--juste").waitFor();
        assertEquals("C'est juste !", page.locator(".verdict-phrase").innerText().strip().replace('\u00a0', ' '));
        assertEquals("En trop", page.locator(".en-trop").textContent());
    }

    /** D8 : tout se joue au clavier, et le focus suit la pose. */
    @Test
    void unPlateauSeJoueAuClavier() {
        jouer("relier");
        for (int i = 0; i < 3; i++) {
            var element = page.locator("[data-place] > [data-element]").first();
            var nom = element.getAttribute("data-nom");
            element.focus();
            page.keyboard().press("Enter");
            cible(PAIRES.get(nom)).locator("[data-placer]").focus();
            page.keyboard().press("Space");
        }
        assertEquals("Valider", page.evaluate("document.activeElement.textContent"));
        page.keyboard().press("Enter");

        page.locator(".verdict--juste").waitFor();
    }

    /** P0612 : sous le "p" de « À replacer » et de « Réponse », un écart avec la bordure, aux trois fenêtres. */
    @ParameterizedTest
    @EnumSource(value = Fenetre.class, names = "CLAVIER", mode = EnumSource.Mode.EXCLUDE)
    void lesMarquesNeTouchentPasLeBordDUnElement(Fenetre fenetre) {
        fenetre.appliquer(page);
        jouer("classer");
        for (var marque : List.of("À replacer", "Réponse")) {
            ranger();
            valider().click();
            attendre();
            if (marque.equals("Réponse")) {
                ranger();
                valider().click();
                attendre();
            }
            page.locator(".marque--etat:visible").filter(new Locator.FilterOptions().setHasText(marque))
                    .first().waitFor();
            var ecarts = (List<?>) page.evaluate("""
                    () => [...document.querySelectorAll('.element .marque--etat')]
                        .filter((m) => m.checkVisibility({visibilityProperty: true}))
                        .map((m) => {
                            const bouton = m.closest('.element');
                            // La marque est en flex : la ligne de base se lit dans un span qui entoure le mot.
                            const noeud = [...m.childNodes].filter((n) => n.nodeType === Node.TEXT_NODE
                                && n.textContent.trim()).pop();
                            const texte = noeud.textContent.trim();
                            const mot = document.createElement('span');
                            const ligneDeBase = document.createElement('span');
                            ligneDeBase.style.display = 'inline-block';
                            mot.append(texte, ligneDeBase);
                            noeud.replaceWith(mot);
                            const pinceau = document.createElement('canvas').getContext('2d');
                            pinceau.font = getComputedStyle(mot).font;
                            const basDeLEncre = ligneDeBase.getBoundingClientRect().top
                                + pinceau.measureText(texte).actualBoundingBoxDescent;
                            return bouton.getBoundingClientRect().bottom
                                - parseFloat(getComputedStyle(bouton).borderBottomWidth) - basDeLEncre;
                        })""");
            assertTrue(!ecarts.isEmpty() && ecarts.stream().allMatch(e -> ((Number) e).doubleValue() >= 2),
                    () -> marque + " : " + ecarts);
        }
    }

    /**
     * P0642 : l'encre du mot et celle de sa marque ne se rejoignent pas. Le bas le plus bas du mot, jambes comprises,
     * reste au-dessus du haut le plus haut de la marque, accent compris. Le mot reste à 2 px de la bordure du haut.
     */
    @ParameterizedTest
    @EnumSource(value = Fenetre.class, names = "CLAVIER", mode = EnumSource.Mode.EXCLUDE)
    void lEncreDUneMarqueNeToucheCelleDeSonMot(Fenetre fenetre) {
        fenetre.appliquer(page);
        jouer("classer");
        for (var mot : ANIMAUX) {
            element(mot).click();
            verifierLEncre(".marque--choisi", 1);
            attendre();
            element(mot).click();
            attendre();
        }
        ranger();
        valider().click();
        attendre();
        verifierLEncre(".marque--etat", ANIMAUX.size());
    }

    private void verifierLEncre(String marques, int attendues) {
        var ecarts = (List<?>) page.evaluate("""
                (marques) => [...document.querySelectorAll('.element ' + marques)]
                    .filter((m) => m.checkVisibility({visibilityProperty: true}))
                    .map((m) => {
                        const encre = (conteneur) => {
                            const noeud = [...conteneur.childNodes].filter((n) => n.nodeType === Node.TEXT_NODE
                                && n.textContent.trim()).pop();
                            const texte = noeud.textContent.trim();
                            const mot = document.createElement('span');
                            const base = document.createElement('span');
                            base.style.display = 'inline-block';
                            mot.append(texte, base);
                            noeud.replaceWith(mot);
                            const pinceau = document.createElement('canvas').getContext('2d');
                            pinceau.font = getComputedStyle(mot).font;
                            const mesure = pinceau.measureText(texte);
                            const y = base.getBoundingClientRect().top;
                            const lu = {haut: y - mesure.actualBoundingBoxAscent,
                                bas: y + mesure.actualBoundingBoxDescent};
                            mot.replaceWith(noeud);
                            return lu;
                        };
                        const bouton = m.closest('.element');
                        const marque = encre(m);
                        const mot = encre(bouton.querySelector('.element-texte'));
                        const style = getComputedStyle(bouton);
                        const boite = bouton.getBoundingClientRect();
                        return [marque.haut - mot.bas,
                            mot.haut - boite.top - parseFloat(style.borderTopWidth),
                            boite.bottom - parseFloat(style.borderBottomWidth) - marque.bas];
                    })""", marques);

        assertEquals(attendues, ecarts.size());
        for (var lus : ecarts) {
            var mesures = ((List<?>) lus).stream().map(n -> ((Number) n).doubleValue()).toList();
            assertTrue(mesures.get(0) > 0 && mesures.get(1) >= 2 && mesures.get(2) >= 2,
                    () -> marques + " mot-marque, haut, bas : " + mesures);
        }
    }

    /** G1 et G2 au doigt : deux appuis placent, un appui reprend, un défilement sur un élément ne fait rien. */
    @Test
    void auDoigtDeuxAppuisPlacentEtUnDefilementNeChangeRien() {
        page.close();
        var contexte = navigateur.newContext(new Browser.NewContextOptions()
                .setViewportSize(640, 360).setHasTouch(true).setReducedMotion(ReducedMotion.REDUCE));
        page = contexte.newPage();
        jouer("classer");

        element("chat").evaluate("e => e.scrollIntoView({block: 'center'})");
        double depart = defilement();
        var boite = element("chat").boundingBox();
        var cdp = contexte.newCDPSession(page);
        double x = boite.x + boite.width / 2;
        double y = boite.y + boite.height / 2;
        toucher(cdp, "touchStart", x, y);
        for (int i = 1; i <= 10; i++) {
            toucher(cdp, "touchMove", x, y + 15 * i);
        }
        toucher(cdp, "touchEnd", x, y);
        page.waitForCondition(() -> defilement() < depart - 50);
        assertEquals(0, page.locator("[aria-pressed]").count());
        assertEquals(1, reserve("chat").count());

        attendre();
        element("chat").tap();
        attendre();
        cible("Plumes").locator("[data-placer]").tap();
        assertEquals(1, cible("Plumes").locator("[data-element]").count());

        attendre();
        element("chat").tap();
        assertEquals(1, reserve("chat").count());
        assertEquals("Il reste 6 éléments à placer.", page.locator(".restants").textContent());
    }

    /** E5 et M2k : le plateau juste est confirmé sur place, et une catégorie n'annonce que son nom. */
    @Test
    void unPlateauJusteEstConfirmeSurPlaceAvantLeSuivant() {
        jouer("classer");
        assertEquals(CLASSES, page.locator("[data-cible] [data-placer]").allInnerTexts().stream()
                .map(String::strip).toList());
        RANGEMENT.forEach(this::placer);
        valider().click();
        page.locator(".verdict--juste").waitFor();

        assertEquals("Une explication.", page.locator(".explication").textContent());
        assertEquals("Plateau 1 sur 3", page.locator(".avancement").textContent());
        assertEquals("chat, dans Poils, juste", element("chat").getAttribute("aria-label"));
        attendre();
        page.locator(".verdict button").click();
        page.getByText("Plateau 2 sur 3").waitFor();
        assertEquals(6, page.locator("[data-place] > [data-element]").count());
    }

    /** M2i : à la révélation, seuls les éléments non trouvés portent « Réponse ». */
    @Test
    void aLaRevelationUnElementTrouveNePortePasLaMarqueDeReponse() {
        jouer("classer");
        placer("chat", "Poils");
        for (int essai = 0; essai < 3; essai++) {
            ranger();
            valider().click();
            attendre();
        }
        page.locator(".verdict--revele").waitFor();

        assertEquals("chat, dans Poils, juste", element("chat").getAttribute("aria-label"));
        assertTrue(!element("chat").innerText().contains("Réponse"), () -> element("chat").innerText());
        assertEquals("merle, dans Plumes, réponse", element("merle").getAttribute("aria-label"));
    }

    /** E11 sur un plateau : quitter se confirme, et une session perdue mène aux jeux. */
    @Test
    void quitterSeConfirmeEtUneSessionPerdueMeneAuxJeux() {
        jouer("classer");
        ANIMAUX.forEach(animal -> placer(animal, "Poils"));
        valider().click();
        page.locator(".verdict--faux").waitFor();

        page.getByText("Quitter").click();
        page.getByText("Continuer à jouer").click();
        assertEquals("chat, dans Poils, juste", element("chat").getAttribute("aria-label"));

        page.getByText("Quitter").click();
        page.locator("button", new Page.LocatorOptions().setHasText("Arrêter la partie")).click();
        assertEquals("recreo", page.locator("h1").textContent());
        page.navigate("http://localhost:" + port + "/partie");
        page.getByText("La partie s'est arrêtée.").waitFor();

        jouer("classer");
        page.context().clearCookies();
        RANGEMENT.forEach(this::placer);
        valider().click();
        page.getByText("La partie s'est arrêtée.").waitFor();
    }

    private double defilement() {
        return ((Number) page.evaluate("window.scrollY")).doubleValue();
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

    private void jouer(String jeu) {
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

    private Locator element(String nom) {
        return page.locator("[data-element][data-nom='" + nom + "']");
    }

    private Locator reserve(String nom) {
        return page.locator("[data-place] > [data-element][data-nom='" + nom + "']");
    }

    private Locator cible(String nom) {
        return page.locator("[data-cible]").filter(new Locator.FilterOptions()
                .setHas(page.locator("[data-placer] span:text-is('" + nom + "')")));
    }

    private Locator valider() {
        return page.locator("[data-valider]");
    }

    private void placer(String nom, String cible) {
        attendre();
        element(nom).click();
        attendre();
        cible(cible).locator("[data-placer]").click();
    }

    /** Pose tout ce qui reste dans une catégorie fausse et pas encore refusée. */
    private void ranger() {
        page.locator("[data-plateau]").waitFor();
        attendre();
        for (var element : page.locator("[data-place] > [data-element]").all().stream()
                .map(e -> e.getAttribute("data-nom")).toList()) {
            element(element).click();
            var refusees = String.valueOf(element(element).getAttribute("data-refusees"));
            var fausse = CLASSES.stream()
                    .filter(c -> !c.equals(RANGEMENT.get(element)))
                    .filter(c -> !refusees.contains(String.valueOf(CLASSES.indexOf(c))))
                    .findFirst().orElseThrow();
            cible(fausse).locator("[data-placer]").dispatchEvent("click");
        }
    }
}
