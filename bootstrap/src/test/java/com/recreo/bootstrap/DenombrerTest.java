package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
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
import com.recreo.domain.mechanic.QuestionADenombrer;
import java.util.List;
import java.util.Map;
import java.util.Optional;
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

/** Les gestes d'ADR-0014, M11b à M11m, sur de vraies parties au doigt et au clavier. */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Import(DenombrerTest.Jeux.class)
class DenombrerTest {

    /** Le nombre de la collection, qu'aucun texte ne dit : le test le retrouve en comptant les objets. */
    private static final Map<Integer, List<Integer>> COLLECTIONS =
            Map.of(61, List.of(62, 51), 34, List.of(43, 35), 35, List.of(53, 25));

    @TestConfiguration(proxyBeanMethods = false)
    static class Jeux {

        @Bean
        @Primary
        Catalogue catalogueADenombrer() {
            var collections = COLLECTIONS.entrySet().stream()
                    .map(c -> QuestionADenombrer.ecrite("collection-" + c.getKey(), c.getKey(), c.getValue(),
                            Optional.of("Compte les paquets par dix.")))
                    .toList();
            var paquet = new Paquet("collections", new Descripteur("m", Niveau.CP, "d", "c"), List.of(),
                    new ItemsEcrits(collections));
            var jeu = new Jeu("collections", "Collections", "Fais des paquets de dix, puis choisis le nombre.",
                    Optional.empty(), Mecanique.DENOMBRER, paquet, 3);
            return () -> List.of(jeu);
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
    void unAppuiMarqueUnSecondDemarqueEtLeFocusReste() {
        jouer();
        objet(0).click();
        assertEquals("true", objet(0).getAttribute("aria-pressed"));
        assertTrue(objet(0).locator(".jeton-marque").isVisible());
        assertEquals("0", page.evaluate("document.activeElement.dataset.objet"));

        attendre();
        objet(0).click();
        assertEquals("false", objet(0).getAttribute("aria-pressed"));
        assertFalse(objet(0).locator(".jeton-marque").isVisible());
    }

    /** M11c et T12 : sans dix marques, rien ne bouge et la phrase reste jusqu'au geste suivant. */
    @Test
    void unPaquetSansDixObjetsEstRefuseSansRienCouter() {
        jouer();
        marquer(0, 9);
        grouper().click();

        assertTrue(refus().isVisible());
        assertFalse(attente().isVisible());
        assertEquals(9, marques());
        assertEquals(0, paquetsVisibles().size());
        objet(9).click();
        assertFalse(refus().isVisible());
        assertTrue(attente().isVisible());

        attendre();
        marquer(10, 11);
        grouper().click();
        assertTrue(refus().isVisible(), "onze marques");
        assertEquals(3, page.locator(".coeur--plein").count());
    }

    /** T12, M11f et M11g : grouper, défaire, et les nombres. */
    @Test
    void grouperPuisDefaireUnPaquet() {
        jouer();
        marquer(0, 10);
        var voisin = objet(10).boundingBox();
        grouper().click();

        assertEquals(10, page.locator("[data-objet].objet--groupe[data-emplacement='0']").count());
        assertFalse(objet(0).isVisible());
        assertEquals("dashed", objet(0).evaluate("o => getComputedStyle(o.parentElement).borderStyle"));
        assertEquals(0, marques());
        assertEquals(List.of("0"), paquetsVisibles());
        assertEquals(10, paquet(0).locator("circle").count());
        assertEquals("", page.evaluate("document.activeElement.dataset.grouper"));
        assertEquals(voisin.x, objet(10).boundingBox().x);
        assertEquals(voisin.y, objet(10).boundingBox().y);

        objet(12).click();
        paquet(0).click();
        assertEquals(11, marques(), "les objets rendus reviennent marqués, en plus des autres");
        assertEquals(List.of(), paquetsVisibles());
        assertEquals("0", page.evaluate("document.activeElement.dataset.objet"));
    }

    @Test
    void lesNombresSActiventQuandLesPaquetsSontFinis() {
        jouer();
        assertEquals(0, page.locator("[data-nombre]:enabled").count());
        assertTrue(attente().isVisible());

        finirLesPaquets();

        assertEquals(3, page.locator("[data-nombre]:enabled").count());
        assertFalse(attente().isVisible());
        paquet(0).click();
        assertEquals(0, page.locator("[data-nombre]:enabled").count());
        assertTrue(attente().isVisible());
    }

    /** D8 et M11l : tout se joue au clavier. */
    @Test
    void uneCollectionSeJoueAuClavier() {
        jouer();
        int nombre = nombre();
        for (int paquet = 0; paquet < nombre / 10; paquet++) {
            for (int i = paquet * 10; i < paquet * 10 + 10; i++) {
                objet(i).focus();
                page.keyboard().press("Space");
                assertEquals(String.valueOf(i), page.evaluate("document.activeElement.dataset.objet"));
            }
            grouper().focus();
            page.keyboard().press("Enter");
        }
        paquet(0).focus();
        page.keyboard().press("Enter");
        assertEquals("0", page.evaluate("document.activeElement.dataset.objet"));
        grouper().focus();
        page.keyboard().press("Enter");
        nombreBouton(nombre).focus();
        page.keyboard().press("Enter");

        page.locator(".verdict--juste").waitFor();
    }

    /** M11l : deux appuis rapides sur deux objets à 8 px l'un de l'autre comptent. Sur le même, un seul. */
    @Test
    void deuxAppuisRapidesAuDoigtSurDeuxObjetsComptentTousLesDeux() {
        var contexte = navigateur.newContext(new Browser.NewContextOptions()
                .setViewportSize(640, 1024).setHasTouch(true).setReducedMotion(ReducedMotion.REDUCE));
        page = contexte.newPage();
        demarrer();
        var a = objet(0).boundingBox();
        var b = objet(1).boundingBox();
        assertEquals(8, b.x - a.x - a.width, 0.5);

        page.touchscreen().tap(a.x + a.width - 2, a.y + a.height / 2);
        page.touchscreen().tap(b.x + 2, b.y + b.height / 2);
        assertEquals(2, marques());
        page.touchscreen().tap(b.x + 2, b.y + b.height / 2);
        assertEquals(2, marques(), "double appui sur le même objet");

        attendre();
        marquer(2, 10);
        grouper().tap();
        attendre();
        paquet(0).tap();
        assertEquals(10, marques());
    }

    /** M11d : « Ligne 2, place 5 » suit le nombre de colonnes affiché. */
    @Test
    void unObjetSAnnonceParSaLigneEtSaPlace() {
        jouer();
        assertEquals("Ligne 1, place 12", objet(11).getAttribute("aria-label"));
        assertEquals("Ligne 2, place 1", objet(12).getAttribute("aria-label"));

        Fenetre.PORTRAIT_ETROIT.appliquer(page);
        page.waitForFunction("() => document.querySelector(\"[data-objet='11']\")"
                + ".getAttribute('aria-label') === 'Ligne 2, place 1'");
    }

    /** M11d : avant la fin, ni total ni compte dans un texte ou un nom accessible, hors des trois nombres. */
    @Test
    void rienNeCompteALaPlaceDeLEnfant() {
        jouer();
        rienNeCompte();
        var servi = page.request().get(adresse("/partie"));
        assertEquals(200, servi.status());
        assertFalse(servi.text().contains("<!--"), "commentaire servi");

        marquer(0, 3);
        grouper().click();
        rienNeCompte();
        attendre();
        finirLesPaquets();
        rienNeCompte();
        repondre(COLLECTIONS.get(nombre()).getFirst());
        page.locator(".verdict--faux").waitFor();
        rienNeCompte();
    }

    /**
     * M11i, E1, E2 et E3 : les paquets restent aux mêmes emplacements, la deuxième erreur révèle. Les gestes ne
     * laissent pas d'emplacement vide quand les paquets sont finis (P0860) : la réponse envoyée ici en a un.
     */
    @Test
    void apresUneErreurLesPaquetsRestentEtLaSecondeRevele() {
        jouer();
        int nombre = nombre();
        finirLesPaquets();
        var faux = COLLECTIONS.get(nombre);
        // Le paquet de l'emplacement 1 est envoyé à l'emplacement 6, sauf s'il y en a déjà 7.
        var envoyee = nombreBouton(faux.get(0)).getAttribute("value").replaceAll(" 1(?= |$)", " 6");
        var avant = envoyee.substring(envoyee.indexOf(' ') + 1);
        nombreBouton(faux.get(0)).evaluate("(bouton, valeur) => bouton.value = valeur", envoyee);
        repondre(faux.get(0));
        page.locator(".verdict--faux").waitFor();

        assertEquals(avant, emplacements());
        assertEquals("Compte les paquets par dix.", page.locator(".indice").textContent());
        assertTrue(nombreBouton(faux.get(0)).isDisabled());
        assertEquals(faux.get(0) + ", déjà essayé", nombreBouton(faux.get(0)).getAttribute("aria-label"));
        assertTrue(nombreBouton(nombre).isEnabled());
        assertEquals(3, page.locator(".coeur--plein").count());

        attendre();
        // Un geste après l'erreur ne rouvre pas le nombre essayé.
        objet(nombre - 1).click();
        assertTrue(nombreBouton(faux.get(0)).isDisabled());
        repondre(faux.get(1));
        page.locator(".verdict--revele").waitFor();

        assertEquals(avant, emplacements());
        assertEquals(phrase(nombre), page.locator(".explication").textContent());
        assertEquals(0, page.locator("[data-objet]:enabled, [data-paquet]:enabled, [data-grouper]:enabled").count());
        assertEquals(nombre + ", la bonne réponse", nombreBouton(nombre).getAttribute("aria-label"));
        assertEquals(2, page.locator(".coeur--plein").count());
    }

    /** E9, E10 et M11j : la partie compte ses collections, et la fin relit les paquets. */
    @Test
    void unePartieSeFinitEtRelitLesCollectionsRevelees() {
        jouer();
        var revelee = 0;
        for (int rang = 1; rang <= 3; rang++) {
            assertEquals("Collection " + rang + " sur 3", page.locator(".avancement").textContent());
            int nombre = nombre();
            finirLesPaquets();
            if (rang == 1) {
                revelee = nombre;
                for (int faux : COLLECTIONS.get(nombre)) {
                    repondre(faux);
                    attendre();
                }
                page.locator(".verdict--revele").waitFor();
            } else {
                repondre(nombre);
                page.locator(".verdict--juste").waitFor();
                assertEquals(phrase(nombre), page.locator(".explication").textContent());
            }
            attendre();
            page.locator(".verdict button").click();
            attendre();
        }

        assertEquals("Tu as trouvé 2 collections du premier coup.", page.locator(".trouvees").textContent());
        assertEquals("Tu as joué 3 collections.", page.locator(".jouees").textContent());
        assertEquals(revelee / 10, page.locator(".revisions .paquet-revu").count());
        assertEquals(revelee % 10, page.locator(".revisions .seul-revu").count());
        assertEquals(phrase(revelee), page.locator(".revisions p").textContent());
    }

    /** M11m. */
    @Test
    void quitterPuisContinuerRendLesPaquets() {
        jouer();
        deuxPaquetsSepares();
        var avant = emplacements();
        var adresse = page.url();

        page.locator(".quitter").click();
        page.getByText("Continuer à jouer").click();
        assertEquals(avant, emplacements());
        assertEquals(adresse, page.url());
        assertEquals("Quitter", page.evaluate("document.activeElement.textContent.trim()"));

        attendre();
        page.locator(".quitter").click();
        page.locator("[data-quitter][open]").waitFor();
        page.keyboard().press("Escape");
        assertFalse(page.locator("[data-quitter]").isVisible());
        assertEquals(avant, emplacements());

        page.locator(".quitter").click();
        page.locator("[data-quitter] button.bouton--bleu").click();
        page.waitForURL("http://localhost:" + port + "/");
    }

    /** Cas fautif : sans {@code showModal()}, le lien est suivi et les paquets sont perdus. */
    @Test
    void sansDialogueLesPaquetsSontPerdus() {
        page = navigateur.newPage(Fenetre.PAYSAGE.options().setReducedMotion(ReducedMotion.REDUCE));
        page.addInitScript("delete HTMLDialogElement.prototype.showModal;");
        demarrer();
        deuxPaquetsSepares();

        page.locator(".quitter").click();
        page.waitForURL("**/partie/quitter");
        page.getByText("Continuer à jouer").click();
        page.locator("[data-plateau]").waitFor();

        assertEquals(List.of(), paquetsVisibles());
    }

    private void rienNeCompte() {
        var lus = (String) page.evaluate("""
                () => {
                    const jeu = document.querySelector('.jeu--denombrer').cloneNode(true);
                    jeu.querySelectorAll('[data-nombre]').forEach((n) => n.remove());
                    const noms = [...jeu.querySelectorAll('[aria-label], [alt], [title]')]
                        .map((e) => e.getAttribute('aria-label') ?? e.getAttribute('alt') ?? e.getAttribute('title'))
                        .filter((nom) => !/^Ligne \\d+, place \\d+$/.test(nom));
                    return [jeu.textContent, ...noms].join(' ');
                }""");
        assertFalse(lus.matches("(?s).*\\d.*"), lus);
    }

    /** Les emplacements 0 et 2 pleins, le 1 vide : trois paquets, puis celui du milieu défait. */
    private void deuxPaquetsSepares() {
        for (int paquet = 0; paquet < 3; paquet++) {
            attendre();
            marquer(paquet * 10, paquet * 10 + 10);
            grouper().click();
        }
        paquet(1).click();
        assertEquals(List.of("0", "2"), paquetsVisibles());
    }

    private String emplacements() {
        return (String) page.evaluate("() => [...document.querySelectorAll('[data-objet]')]"
                + ".map((o) => o.dataset.emplacement ?? '-').join(' ')");
    }

    private static String phrase(int nombre) {
        return nombre / 10 + " paquets de dix" + (nombre % 10 == 0 ? "" : " et " + nombre % 10) + "\u00a0: " + nombre;
    }

    private void jouer() {
        page = navigateur.newPage(Fenetre.PAYSAGE.options().setReducedMotion(ReducedMotion.REDUCE));
        demarrer();
    }

    private void demarrer() {
        page.navigate(adresse("/jeux"));
        page.locator("form[action$='/collections'] button").click();
        page.locator("[data-plateau]").waitFor();
        attendre();
    }

    private String adresse(String chemin) {
        return "http://localhost:" + port + chemin;
    }

    /** La page accepte les appuis, et le même bouton peut être appuyé de nouveau. */
    private void attendre() {
        page.waitForTimeout(550);
        // P0844 : après un envoi, le nouvel écran peut arriver plus tard que ce délai.
        page.locator("#ecran[data-pret]").waitFor();
    }

    private int nombre() {
        return page.locator("[data-objet]").count();
    }

    /** Marque les objets de {@code de} à {@code a} exclu, tous différents. */
    private void marquer(int de, int a) {
        IntStream.range(de, a).forEach(i -> objet(i).click());
    }

    private void finirLesPaquets() {
        var seuls = page.locator("[data-objet]:not(.objet--groupe)");
        while (seuls.count() >= 10) {
            attendre();
            var libres = page.locator("[data-objet]:not(.objet--groupe)[aria-pressed=false]").all().stream()
                    .map(objet -> objet.getAttribute("data-objet")).limit(10 - marques()).toList();
            libres.forEach(k -> objet(Integer.parseInt(k)).click());
            grouper().click();
        }
    }

    private void repondre(int nombre) {
        nombreBouton(nombre).click();
    }

    private int marques() {
        return page.locator("[data-objet][aria-pressed=true]").count();
    }

    private List<String> paquetsVisibles() {
        return page.locator("[data-paquet]:not(.invisible)").all().stream()
                .map(p -> p.getAttribute("data-paquet")).toList();
    }

    private Locator objet(int k) {
        return page.locator("[data-objet='" + k + "']");
    }

    private Locator paquet(int emplacement) {
        return page.locator("[data-paquet='" + emplacement + "']");
    }

    private Locator grouper() {
        return page.locator("[data-grouper]");
    }

    private Locator nombreBouton(int nombre) {
        return page.locator("[data-nombre='" + nombre + "']");
    }

    private Locator refus() {
        return page.locator("[data-message=refus]");
    }

    private Locator attente() {
        return page.locator("[data-message=attente]");
    }
}
