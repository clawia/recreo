package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.ReducedMotion;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Import;

/** D3 à D6 et E7 sur le gabarit commun, aux trois fenêtres d'ADR-0009. */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Import(EssaiEcrans.class)
class EcranTest {

    static Playwright playwright;
    static Browser navigateur;

    @LocalServerPort
    int port;

    Page page;
    Fenetre fenetre;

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

    static Stream<Arguments> ecrans() {
        return aux("carte", "rouleaux-ligne", "rouleaux-colonne", "erreur", "revelation", "juste", "support",
                "saisie", "zones", "fin", "quitter", "jeux");
    }

    static Stream<Arguments> questionsSansSupport() {
        return aux("carte", "rouleaux-ligne", "rouleaux-colonne");
    }

    static Stream<Arguments> verdicts() {
        return aux("erreur", "revelation", "juste");
    }

    private static Stream<Arguments> aux(String... cas) {
        return Stream.of(cas).flatMap(c -> Stream.of(Fenetre.PORTRAIT_ETROIT, Fenetre.PORTRAIT, Fenetre.PAYSAGE)
                .map(f -> Arguments.of(c, f)));
    }

    @ParameterizedTest
    @MethodSource("ecrans")
    void rienNEstCoupeNiSuperpose(String cas, Fenetre taille) {
        ouvrir(cas, taille);
        assertEquals(List.of(), defauts());
        var replis = page.locator("summary").all();
        replis.forEach(repli -> repli.click());
        assertEquals(List.of(), defauts(), "details ouverts");
    }

    @ParameterizedTest
    @MethodSource("questionsSansSupport")
    void laQuestionEtSesPropositionsSontVisiblesSansDefiler(String cas, Fenetre taille) {
        ouvrir(cas, taille);
        assertEquals(80, page.locator(".enonce").textContent().length());
        assertEquals(3, page.locator(".proposition").count());
        assertTrue(bas(".enonce-carte") <= taille.basLimite && bas(".jeu-reponses") <= taille.basLimite,
                () -> bas(".enonce-carte") + " et " + bas(".jeu-reponses"));
    }

    @ParameterizedTest
    @MethodSource("verdicts")
    void leVerdictEtSonBoutonSontVisiblesSansDefiler(String cas, Fenetre taille) {
        ouvrir(cas, taille);
        assertTrue(bas(".verdict") <= taille.basLimite, () -> "bas du verdict a " + bas(".verdict"));
    }

    private static final String NEUF_PIXELS =
            "data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' width='9' height='9'/>";

    /** Une marque collée sous son mot : son accent arrive sur la rangée qui suit la jambe du "j". */
    private static String marqueSous(String mot) {
        return "<div class='element' style='width:120px'><div class='element-texte' style='font-size:28px;"
                + "line-height:1'>" + mot + "</div><div class='marque' style='font-size:20px;line-height:1;"
                + "margin-top:-3px'>À replacer</div></div>";
    }

    /** Deux encres rectangulaires, à un écart connu : la police n'y est pour rien. Le rectangle du mot s'arrête avant
     * le bas de son dessin de 20 px, la marque est collée dessous. */
    private static String encresEcartees(String hauteurDuMot) {
        var encre = "<svg width='40' height='20' style='display:block'><title>%s</title>"
                + "<rect width='40' height='%s' fill='currentColor'/></svg>";
        return "<div class='element' style='width:120px'><div class='element-texte'>"
                + encre.formatted("bloc", hauteurDuMot) + "</div><div class='marque'>" + encre.formatted("", "20")
                + "</div></div>";
    }

    /** P0881 : 1 px vide suffit. */
    @Test
    void unPixelVideEntreLesEncresSuffit() {
        fenetre = Fenetre.PAYSAGE;
        page = navigateur.newPage(fenetre.options());
        page.setContent("<body style='margin:0'>" + encresEcartees("19"));
        assertEquals(List.of(), Encre.defauts(page));
    }

    static Stream<Arguments> fautes() {
        return Stream.of(
                Arguments.of("cible de", "<button style='width:40px;height:48px'></button>"),
                Arguments.of("cibles trop proches", "<button style='width:60px;height:60px'>a</button>"
                        + "<button style='width:60px;height:60px;margin-left:4px'>b</button>"),
                Arguments.of("defilement horizontal", "<div style='width:1100px;height:9px'>a</div>"),
                Arguments.of("mot coupe", "<p style='width:40px;overflow-wrap:anywhere'>anticonstitution</p>"),
                Arguments.of("contenu masque", "<p style='height:10px;overflow:hidden'>un<br>deux</p>"),
                Arguments.of("texte sorti de son bloc", "<p style='width:40px;white-space:nowrap'>une longue phrase</p>"),
                // La coupure permise à la réponse tapée ne s'étend pas à ce qui l'entoure.
                Arguments.of("mot coupe", "<p style='width:40px;overflow-wrap:anywhere'>"
                        + "<s data-coupure-permise>aa</s> anticonstitution</p>"),
                Arguments.of("contenu masque", "<input style='width:60px;height:48px' value='une longue reponse'>"),
                Arguments.of("cible de", "<input style='width:200px;height:40px'>"),
                Arguments.of("image absente", "<img src='data:,' alt='x' style='width:60px;height:60px'>"),
                Arguments.of("superposition", "<p>dessus</p><p style='margin-top:-40px'>dessous</p>"),
                // ADR-0019 : la classe ne suffit pas, ni le découpage sans la classe.
                Arguments.of("superposition", "<p><span class='vocal' style='position:absolute'>va avec</span>"
                        + "<span>cible</span></p>"),
                Arguments.of("contenu masque", vocal("vocal", "none")),
                Arguments.of("contenu masque", vocal("", "inset(50%)")),
                Arguments.of("texte de 15", "<p style='font-size:15px'>petit</p>"),
                Arguments.of("texte de 24 px, 28 attendus",
                        "<div class='jeu'><p class='enonce' style='font-size:24px'>a</p></div>"),
                Arguments.of("texte de 22 px, 24 attendus",
                        "<div class='jeu'><p class='enonce enonce--longue' style='font-size:22px'>a</p></div>"),
                Arguments.of("texte de 22 px, 24 attendus",
                        "<div class='jeu'><p class='consigne' style='font-size:22px'><span>a</span></p></div>"),
                Arguments.of("texte de 24 px, 28 attendus",
                        "<span class='proposition-texte' style='font-size:24px'>loup</span>"),
                Arguments.of("texte de 24 px, 28 attendus",
                        "<span class='element-texte' style='font-size:24px'>loup</span>"),
                Arguments.of("texte de 24 px, 28 attendus",
                        "<span class='cible-nom' style='font-size:24px'>loup</span>"),
                Arguments.of("texte de 22 px, 24 attendus",
                        "<span class='categorie-nom' style='font-size:22px'>loup</span>"),
                Arguments.of("texte de 19",
                        "<span class='element-texte' style='font-size:19px'>plus de vingt lettres ici</span>"),
                Arguments.of("oeuvre de 100 px de large",
                        "<span data-element='0'><img src='/oeuvres/a.jpg' style='width:100px;height:60px'></span>"),
                // Le cadre fait 148 px, l'image dessinée dedans 99.
                Arguments.of("oeuvre de 99 px de large", "<span data-element='0'><img src=\"data:image/svg+xml,"
                        + "<svg xmlns='http://www.w3.org/2000/svg' width='200' height='300'><!--/oeuvres/--></svg>\""
                        + " style='width:148px;height:148px;object-fit:contain'></span>"),
                Arguments.of("signe seul en debut de ligne", "<p style='width:70px'>abcdef ?</p>"),
                Arguments.of("signe seul en debut de ligne", "<p style='width:70px'>abcd « efgh</p>"),
                Arguments.of("marque qui touche le mot", "<div class='element'><div class='element-texte' "
                        + "style='font-size:28px;line-height:1'>gp</div><div class='marque' "
                        + "style='font-size:20px;line-height:1;margin-top:-8px'>À replacer</div></div>"),
                // P0881 : les métriques ne se recouvrent pas, les pixels se touchent.
                Arguments.of("marque qui touche le mot : jeudi", marqueSous("jeudi")),
                Arguments.of("marque qui touche le mot : j", marqueSous("j")),
                Arguments.of("marque qui touche le mot : bloc", encresEcartees("19.5")),
                // P0893 : bordure de 5 px sur une tuile dimensionnée pour son texte.
                Arguments.of("tuile serree : trom", "<div class='suite--mot'><div class='element' style='display:inline-block;"
                        + "border:5px solid;font-size:28px'><span class='element-texte'>trom</span></div></div>"),
                // P1161 : la tuile révélée porte le contour plein des tuiles justes.
                Arguments.of("tuile revelee au contour d'une juste", "<div class='element element--REPONSE' "
                        + "style='border:3px solid transparent;outline:5px solid green'>a</div>"),
                // P1160 : les retours à la ligne du gabarit s'affichent.
                Arguments.of("lignes vides dans le support",
                        "<div class='support' style='white-space:pre-line'>\n<p>one</p>\n</div>"),
                // P1101 : à la révélation, une image au choix passe sous le bas limite en paysage.
                Arguments.of("image au choix a ", "<p class='verdict--revele'>r</p><div class='choix oeuvres'><div "
                        + "style='margin-top:400px'><img src=\"" + NEUF_PIXELS + "\" style='height:180px'></div></div>"),
                Arguments.of("images collees", "<ul class='rangement' style='list-style:none'><li><img src=\"" + NEUF_PIXELS
                        + "\" style='display:block'></li><li><img src=\"" + NEUF_PIXELS
                        + "\" style='display:block'></li></ul>"),
                Arguments.of("texte de 24 px, 28 attendus",
                        "<span class='carte-texte' style='font-size:24px'>loup</span>"),
                // AC12 et P1164 : un titre sur trois lignes, un libellé plus large que sa tuile.
                Arguments.of("nom sur 3 lignes", "<span class='nom' style='font-size:24px'>un<br>deux<br>trois</span>"),
                Arguments.of("texte sorti de son bloc", "<a href='/' style='display:block;width:170px;height:60px;"
                        + "font-size:24px;font-weight:700;white-space:nowrap'>Histoire-géographie et plus</a>"),
                Arguments.of("carte sur 3 lignes",
                        "<span class='carte-texte' style='font-size:28px'>un<br>deux<br>trois</span>"),
                Arguments.of("carte a ", "<button data-carte='0' style='margin-top:520px;width:60px;height:60px'>"
                        + "</button>"),
                // Entre le bas limite du paysage (551) et la hauteur de sa fenêtre (640).
                Arguments.of("verdict a ", "<div data-verdict style='margin-top:560px'>bas</div>"),
                // U7 et P1080 : en paysage, la seconde ligne d'images passe sous le bas limite.
                Arguments.of("image au choix a ", "<div class='choix oeuvres'><div style='margin-top:400px'>"
                        + "<img src=\"" + NEUF_PIXELS + "\" style='height:180px'></div></div>"),
                // A6 : la boîte fait 200 px, le dessin carré dedans 120.
                Arguments.of("dessin au choix de 120 px de large", "<div class='choix oeuvres'><div><img src=\""
                        + "data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' width='9' height='9'>"
                        + "<!--/illustrations/--></svg>\" style='width:200px;height:120px;object-fit:contain'></div></div>"),
                // Droite graduée : une colonne étroite, un bouton trop près de la bande, deux repères superposés.
                Arguments.of("cible de 40", "<form data-droite><label data-graduation='0' style='display:block;"
                        + "width:40px;height:96px'><input type='radio' style='width:40px;height:96px;margin:0'>"
                        + "</label></form>"),
                Arguments.of("cibles trop proches", "<form data-droite><label data-graduation='0' style='display:block;"
                        + "width:56px;height:96px'><input type='radio' style='width:56px;height:96px;margin:0'>"
                        + "</label><button style='width:60px;height:60px;margin-top:4px'>a</button></form>"),
                Arguments.of("superposition", "<div class='droite'><span>1 000 000</span>"
                        + "<span style='margin-left:-20px'>900 000</span></div>"),
                Arguments.of("graduations inegales", "<div class='droite'><p data-graduation='0' style='width:50px'>"
                        + "</p><p data-graduation='1' style='width:60px'></p></div>"),
                Arguments.of("nombre non centre : 0", "<div class='droite'><p data-graduation='0' style='width:100px;"
                        + "height:9px'></p><p data-sous='0' style='width:104px'>0</p></div>"),
                Arguments.of("croix entourees : 2", "<div class='droite'><span class='croix croix--entouree'>a</span>"
                        + " <span class='croix croix--entouree'>b</span></div>"),
                Arguments.of("droite a ", "<form data-droite><button data-valider style='margin-top:520px;width:96px;"
                        + "height:56px'>Valider</button></form>"),
                // U11 : la question sous un texte support.
                Arguments.of("question a ", "<div class='jeu'><div class='jeu-question'><p class='support' "
                        + "style='height:520px'>Un texte.</p><div class='enonce-carte'>Question</div></div></div>"));
    }

    @ParameterizedTest
    @MethodSource("fautes")
    void leControleDetecteUneFaute(String attendu, String html) {
        fenetre = Fenetre.PAYSAGE;
        page = navigateur.newPage(fenetre.options());
        page.setContent("<body style='margin:0;font:20px sans-serif'>" + html);
        var lus = defauts();
        assertTrue(lus.stream().anyMatch(d -> d.startsWith(attendu)), lus::toString);
    }

    /** ADR-0019, P1624 : le texte réservé au lecteur d'écran n'est pas un défaut. */
    @Test
    void unTextePourLeLecteurDEcranEstSansDefaut() {
        fenetre = Fenetre.PAYSAGE;
        page = navigateur.newPage(fenetre.options());
        page.setContent("<body style='margin:0;font:20px sans-serif'>" + vocal("vocal", "inset(50%)"));
        assertEquals(List.of(), defauts());
    }

    private static String vocal(String classe, String decoupe) {
        return "<p><span class='" + classe + "' style='position:absolute;width:1px;height:1px;overflow:hidden;"
                + "white-space:nowrap;clip-path:" + decoupe + "'>va avec</span>cible</p>";
    }

    /** ADR-0016 : les boutons radio d'une même droite se touchent et recouvrent leur colonne. */
    @Test
    void lesColonnesDUneDroiteSeTouchentSansDefaut() {
        fenetre = Fenetre.PAYSAGE;
        page = navigateur.newPage(fenetre.options());
        var colonne = "<label data-graduation='0' style='position:relative;width:56px;height:96px'><input type='radio' "
                + "style='position:absolute;inset:0;width:56px;height:96px;margin:0'><span></span></label>";
        page.setContent("<body style='margin:0'><form data-droite style='display:flex'>" + colonne.repeat(2)
                + "</form>");
        assertEquals(List.of(), defauts());
    }

    /** P0502 : sous 700 px, deux colonnes sont refusées et trois acceptées. */
    @ParameterizedTest
    @CsvSource({"2, true", "3, false"})
    void sous700PixelsTroisImagesAuChoixSontSurUneLigne(int colonnes, boolean refuse) {
        fenetre = Fenetre.PORTRAIT_ETROIT;
        page = navigateur.newPage(fenetre.options());
        var proposition = "<div><img src=\"" + NEUF_PIXELS + "\"></div>";
        page.setContent("<body style='margin:0'><div class='choix oeuvres' style='display:grid;gap:8px;"
                + "grid-template-columns:repeat(" + colonnes + ",1fr)'>" + proposition.repeat(3) + "</div>");
        assertEquals(refuse, defauts().contains("images au choix sur 2 lignes"), () -> defauts().toString());
    }

    /** P0611 : l'ordre servi tient, un autre ordre dépasse. Les deux cibles hautes sont d'abord sur la même ligne. */
    @Test
    void lOrdreLePlusHautDesCiblesEstMesure() {
        fenetre = Fenetre.PAYSAGE;
        page = navigateur.newPage(fenetre.options());
        page.setContent("<body style='margin:0;font:20px sans-serif'><div class='cibles' style='display:grid;"
                + "grid-template-columns:1fr 1fr;padding-top:200px'>"
                + "<div data-cible style='height:300px'>a</div><div data-cible style='height:300px'>b</div>"
                + "<div data-cible>c</div><div data-cible>d</div></div>");
        double servi = bas(".cibles");

        var ordres = Ordres.mesurer(page, fenetre);

        assertTrue(servi <= fenetre.basLimite, () -> "ordre servi a " + servi);
        assertEquals(24, ordres.ordres());
        assertTrue(ordres.bas() > fenetre.basLimite, () -> "ordre le plus haut a " + ordres.bas());
        assertEquals(servi, bas(".cibles"), "ordre servi remis");
    }

    private void ouvrir(String cas, Fenetre taille) {
        fenetre = taille;
        page = navigateur.newPage(taille.options()
                .setReducedMotion(ReducedMotion.REDUCE));
        assertEquals(200, page.navigate("http://localhost:" + port + "/essai/" + cas).status());
        page.evaluate("document.fonts.ready.then(() => true)");
    }

    private List<String> defauts() {
        var lus = new ArrayList<String>();
        fenetre.defauts(page).forEach(d -> lus.add((String) d));
        return lus;
    }

    private double bas(String selecteur) {
        var boite = page.locator(selecteur).boundingBox();
        return boite.y + boite.height;
    }
}
