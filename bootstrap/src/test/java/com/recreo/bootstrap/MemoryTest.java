package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Locator;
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
import com.recreo.domain.mechanic.Mecanique;
import com.recreo.domain.mechanic.PlateauMemory;
import com.recreo.domain.mechanic.PlateauMemory.Paire;
import jakarta.servlet.Filter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

/** M3 sur de vraies parties : quatre paires, « alfaN » va avec « omegaN ». */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Import(MemoryTest.Jeux.class)
class MemoryTest {

    private static final int PAIRES = 4;

    /** Les cartes reçues par le serveur, sa lenteur et sa panne. */
    static final List<Integer> RECUES = new CopyOnWriteArrayList<>();
    static final AtomicInteger DELAI = new AtomicInteger();
    static final AtomicBoolean PANNE = new AtomicBoolean();

    @TestConfiguration(proxyBeanMethods = false)
    static class Jeux {

        @Bean
        @Primary
        Catalogue catalogueDeMemory() {
            var paires = IntStream.range(0, PAIRES)
                    .mapToObj(i -> new Paire("alfa" + i, "omega" + i, "lecture" + i)).toList();
            var paquet = new Paquet("memory", new Descripteur("m", Niveau.CP, "d", "c"), List.of(),
                    new ItemsEcrits(List.of(PlateauMemory.de("plateau-0", paires))));
            var jeux = List.of(new Jeu("memory", "Memory", "Retrouve les paires.", Optional.empty(),
                    Mecanique.MEMORY, paquet, 1));
            return () -> jeux;
        }

        @Bean
        Filter serveurLent() {
            return (requete, reponse, chaine) -> {
                var http = (HttpServletRequest) requete;
                if (http.getRequestURI().equals("/partie/carte")) {
                    RECUES.add(Integer.valueOf(http.getParameter("carte")));
                    try {
                        Thread.sleep(DELAI.get());
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    if (PANNE.getAndSet(false)) {
                        ((HttpServletResponse) reponse).setStatus(500);
                        return;
                    }
                }
                chaine.doFilter(requete, reponse);
            };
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
    void ouvrirLaPartie() {
        DELAI.set(0);
        PANNE.set(false);
        page = navigateur.newPage(Fenetre.PAYSAGE.options().setReducedMotion(ReducedMotion.REDUCE));
        page.addInitScript("window.poses = 0; document.addEventListener('htmx:afterSettle', () => window.poses++)");
        nouvellePartie();
    }

    private void nouvellePartie() {
        page.navigate(adresse("/jeux"));
        page.locator("form[action$='/memory'] button").click();
        page.locator("[data-carte]").first().waitFor();
        RECUES.clear();
    }

    @AfterEach
    void fermerLaPage() {
        page.close();
    }

    /** M3f et M3k : à chaque état d'une partie entière, rien de caché dans le HTML servi. */
    @Test
    void niTexteDeCarteCacheeNiLectureDUnePaireNonTrouveeDansLeHtmlServi() {
        verifierLeHtml();
        var textes = apprendre(true);
        for (int i = 0; i < PAIRES; i++) {
            trouver(textes, i);
            verifierLeHtml();
            assertTrue(page.locator(".lectures").innerText().contains("lecture" + i));
        }
        assertEquals(PAIRES, page.locator(".lectures li").count());
    }

    /** P0643 : en paysage, un trait et un écart séparent deux paires trouvées. */
    @Test
    void enPaysageDeuxPairesTrouveesSontSeparees() {
        var textes = apprendre(true);
        trouver(textes, 0);
        trouver(textes, 1);

        var separation = (List<?>) page.evaluate("""
                () => {
                    const [avant, apres] = document.querySelectorAll('.lectures li');
                    const style = getComputedStyle(apres);
                    return [apres.getBoundingClientRect().top - avant.getBoundingClientRect().bottom,
                        parseFloat(style.borderTopWidth), parseFloat(style.paddingTop)];
                }""");

        assertTrue(separation.stream().allMatch(n -> ((Number) n).doubleValue() >= 2), separation::toString);
    }

    /** M3b, M3c, M3j : les deux cartes restent jusqu'à l'appui suivant, et aucune ne bouge. */
    @Test
    void lesCartesNeBougentPasEtDeuxDifferentesRestentVisibles() {
        var textes = apprendreSansTrouver();
        var depart = boites();
        var differentes = manquer(textes);
        assertEquals("Appuie sur une carte pour continuer.", page.locator(".bandeau p").innerText().strip());
        for (int rang : differentes) {
            assertEquals(textes.get(rang), carte(rang).innerText().strip());
        }
        assertEquals(depart, boites());

        retourner(textes.indexOf("alfa0"));
        assertEquals(1, page.locator("[data-carte][aria-disabled]").count());

        retourner(textes.indexOf("omega0"));
        assertEquals("lecture0", page.locator(".lecture").textContent());
        assertEquals("alfa0, trouvée", carte(textes.indexOf("alfa0")).getAttribute("aria-label"));
        assertEquals(depart, boites());
    }

    /** M3d et M3l : l'aide vient au sixième essai sans paire, et montre une paire. */
    @Test
    void apresSixEssaisSansPaireUnBoutonEnMontreUne() {
        // Apprendre les quatre paires en a manqué quatre.
        var textes = apprendreSansTrouver();
        manquer(textes);
        assertEquals(0, page.getByText("Montrer une paire").count());
        manquer(textes);
        poser(() -> {
            page.waitForSelector("#ecran[data-pret]");
            page.getByText("Montrer une paire").click();
        });

        assertEquals(2, page.locator(".memory-carte--TROUVEE").count());
        assertEquals(0, page.locator(".memory-carte--RETOURNEE").count());
        assertEquals(1, page.locator(".lectures li").count());
        assertEquals(0, page.getByText("Montrer une paire").count());
    }

    /** M3m : au clavier, le focus reste sur la carte retournée, qui porte son texte. */
    @Test
    void auClavierLeFocusResteSurLaCarteRetournee() {
        carte(3).focus();
        poser(() -> page.keyboard().press("Enter"));

        assertEquals("3", page.evaluate("document.activeElement.dataset.carte"));
        assertEquals("true", carte(3).getAttribute("aria-disabled"));
        assertEquals(null, carte(3).getAttribute("disabled"));
        assertEquals(carte(3).innerText().strip(), carte(3).getAttribute("aria-label"));
        assertEquals("Carte 5, cachée", carte(4).getAttribute("aria-label"));
    }

    /** B10 : des appuis rapides sur des cartes sont tous envoyés, une fois chacun et dans l'ordre. */
    @Test
    void desAppuisRapidesSontTousJouesUneFoisChacun() {
        DELAI.set(150);
        appuyer(1, 4, 4, 2);
        page.waitForFunction("window.poses === 4");

        assertEquals(List.of(1, 4, 4, 2), RECUES);
        assertEquals("true", carte(2).getAttribute("aria-disabled"));
        boolean paire = carte(1).getAttribute("class").contains("TROUVEE");
        assertEquals(paire ? 3 : 1, page.locator("[data-carte][aria-disabled]").count());
        var affiche = page.locator("[data-carte]").allInnerTexts();
        page.reload();
        assertEquals(affiche, page.locator("[data-carte]").allInnerTexts(), "la page montre l'état du serveur");
    }

    /** La file se vide si l'envoi échoue. */
    @Test
    void unEnvoiEnEchecVideLaFile() {
        DELAI.set(150);
        PANNE.set(true);
        appuyer(0, 1);
        page.waitForTimeout(600);
        assertEquals(List.of(0), RECUES);

        DELAI.set(0);
        retourner(3);
        assertEquals(List.of(0, 3), RECUES);
    }

    /** M3d, E9 et ADR-0008 : « Continuer », un écran de fin sans compte, des envois répétés sans effet. */
    @Test
    void laFinDitSeulementQueToutesLesPairesSontTrouvees() {
        assertEquals(0, page.locator(".coeurs, .avancement").count());
        var valeurs = page.locator("#ecran").getAttribute("hx-vals");
        var partie = valeurs.substring(valeurs.indexOf(":\"") + 2, valeurs.lastIndexOf('"'));
        // Un envoi destiné à l'autre forme de partie réaffiche l'écran en cours.
        var autre = envoyer("/partie/reponse", FormData.create().set("partie", partie).set("question", 1)
                .set("essais", 0).set("reponse", "x"));
        assertTrue(autre.contains("data-carte"));
        envoyer("/partie/fin", FormData.create().set("partie", partie));
        assertTrue(envoyer("/partie/carte", FormData.create().set("partie", "autre").set("carte", 0))
                .contains("Carte 1, cachée"));

        var textes = apprendre(false);
        for (int i = 0; i < PAIRES; i++) {
            trouver(textes, i);
        }
        assertEquals(PAIRES * 2, page.locator("[data-carte]").count());
        page.waitForSelector("#ecran[data-pret]");
        poser(() -> page.getByText("Continuer").click());

        assertEquals("La partie est finie", page.locator("h1").textContent());
        assertEquals("Tu as trouvé toutes les paires.", page.locator(".fin > p").textContent());
        assertEquals("/", page.locator(".fin").getByText("Les jeux").getAttribute("href"));
        page.getByText("Rejouer").click();
        page.locator("[data-carte]").first().waitFor();
        assertEquals(PAIRES * 2, page.locator("[data-carte]:not([aria-disabled])").count());
    }

    /** E11 au memory : quitter se confirme, et une session perdue mène aux jeux. */
    @Test
    void quitterSeConfirmeEtUneSessionPerdueMeneAuxJeux() {
        retourner(2);
        var texte = carte(2).innerText().strip();

        page.getByText("Quitter").click();
        page.getByText("Continuer à jouer").click();
        assertEquals(texte, carte(2).innerText().strip());

        page.getByText("Quitter").click();
        page.locator("button", new Page.LocatorOptions().setHasText("Arrêter la partie")).click();
        assertEquals("recreo", page.locator("h1").textContent());
        page.navigate(adresse("/partie"));
        page.getByText("La partie s'est arrêtée.").waitFor();

        nouvellePartie();
        page.context().clearCookies();
        carte(0).click();
        page.getByText("La partie s'est arrêtée.").waitFor();
    }

    /** Les textes des cartes par rang, lus en les retournant deux par deux : une paire peut être trouvée au passage. */
    private List<String> apprendre(boolean verifier) {
        var textes = new ArrayList<String>();
        for (int i = 0; i < PAIRES * 2; i++) {
            retourner(i);
            textes.add(carte(i).innerText().strip());
            if (verifier) {
                verifierLeHtml();
            }
        }
        return textes;
    }

    /** Recommence tant qu'une paire se trouve au passage : environ une partie sur deux n'en trouve aucune. */
    private List<String> apprendreSansTrouver() {
        for (int partie = 0; partie < 40; partie++) {
            var textes = apprendre(false);
            if (page.locator(".memory-carte--TROUVEE").count() == 0) {
                return textes;
            }
            nouvellePartie();
        }
        throw new AssertionError("chaque partie a trouvé une paire");
    }

    /** Deux cartes cachées de deux paires autres que la paire 0, d'où un essai sans paire. */
    private int[] manquer(List<String> textes) {
        var cachees = IntStream.range(0, textes.size())
                .filter(rang -> carte(rang).getAttribute("aria-disabled") == null && !textes.get(rang).endsWith("0"))
                .boxed().toList();
        int premiere = cachees.getFirst();
        int seconde = cachees.stream()
                .filter(rang -> textes.get(rang).charAt(textes.get(rang).length() - 1)
                        != textes.get(premiere).charAt(textes.get(premiere).length() - 1))
                .findFirst().orElseThrow();
        retourner(premiere);
        retourner(seconde);
        return new int[] {premiere, seconde};
    }

    /** Deux fois au besoin : la première carte peut être l'une de deux différentes, restée visible. */
    private void trouver(List<String> textes, int paire) {
        int alfa = textes.indexOf("alfa" + paire);
        int omega = textes.indexOf("omega" + paire);
        for (int essai = 0; essai < 2 && !trouvee(alfa); essai++) {
            retourner(alfa);
            retourner(omega);
        }
        assertTrue(trouvee(alfa), "paire " + paire);
    }

    private void verifierLeHtml() {
        var html = page.request().get(adresse("/partie")).text();
        int visibles = 0;
        for (int i = 0; i < PAIRES; i++) {
            boolean alfa = html.contains("alfa" + i);
            boolean omega = html.contains("omega" + i);
            visibles += (alfa ? 1 : 0) + (omega ? 1 : 0);
            if (html.contains("lecture" + i)) {
                assertTrue(alfa && omega, "lecture" + i + " sans ses cartes");
            }
        }
        assertEquals(page.locator("[data-carte][aria-disabled]").count(), visibles, "textes servis");
    }

    private boolean trouvee(int rang) {
        return carte(rang).getAttribute("class").contains("TROUVEE");
    }

    /** Une carte déjà visible reste comme elle est, et l'envoi a lieu quand même. */
    private void retourner(int rang) {
        poser(() -> carte(rang).click(new Locator.ClickOptions().setForce(true)));
    }

    private void poser(Runnable geste) {
        var avant = ((Number) page.evaluate("window.poses")).intValue();
        geste.run();
        page.waitForFunction("window.poses > " + avant);
    }

    /** Des appuis au doigt à 30 ms d'écart, sans attendre le serveur. */
    private void appuyer(int... rangs) {
        var centres = IntStream.of(rangs).mapToObj(rang -> carte(rang).boundingBox()).toList();
        for (var boite : centres) {
            page.mouse().click(boite.x + boite.width / 2, boite.y + boite.height / 2);
            page.waitForTimeout(30);
        }
    }

    private String boites() {
        return (String) page.evaluate("""
                () => JSON.stringify([...document.querySelectorAll('[data-carte]')]
                    .map((c) => c.getBoundingClientRect()).map((b) => [b.x, b.y, b.width, b.height]))""");
    }

    private Locator carte(int rang) {
        return page.locator("[data-carte='" + rang + "']");
    }

    private String envoyer(String chemin, FormData formulaire) {
        return page.request().post(adresse(chemin), RequestOptions.create().setForm(formulaire)).text();
    }

    private String adresse(String chemin) {
        return "http://localhost:" + port + chemin;
    }
}
