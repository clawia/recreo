package com.recreo.bootstrap;

import com.microsoft.playwright.Page;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.imageio.ImageIO;

/**
 * P0881 : au moins 1 px CSS vide entre l'encre d'un mot et celle de sa marque, mesuré à l'échelle 2. Les métriques de police ne
 * voient pas ce contact : l'écran est photographié avec et sans les mots, puis sans les marques.
 */
final class Encre {

    private Encre() {
    }

    /** Les marques posées sous leur mot. Côte à côte, ils ne se rejoignent pas. */
    private static final String PAIRES = """
            () => [...document.querySelectorAll('.element')].flatMap((element) => {
                const mot = element.querySelector('.element-texte');
                const boite = element.getBoundingClientRect();
                const sous = mot && [...element.querySelectorAll('.marque')].some((marque) => {
                    const m = marque.getBoundingClientRect();
                    const t = mot.getBoundingClientRect();
                    return marque.checkVisibility({visibilityProperty: true}) && m.top > t.top + 5
                        && Math.min(m.right, t.right) > Math.max(m.left, t.left);
                });
                return sous ? [{mot: mot.textContent.trim(), x: boite.left + window.scrollX,
                    y: boite.top + window.scrollY, l: boite.width, h: boite.height}] : [];
            })""";

    /** Les bords arrondis ne se rendent pas au pixel près d'une photo à l'autre : ils sont effacés des trois. */
    private static final String FOND_UNI = ".element { background: #fff !important; border-color: transparent !important;"
            + " border-radius: 0 !important; box-shadow: none !important; outline: none !important; }";

    static List<String> defauts(Page page) {
        var paires = (List<?>) page.evaluate(PAIRES);
        if (paires.isEmpty()) {
            return List.of();
        }
        int echelle = ((Number) page.evaluate("devicePixelRatio")).intValue();
        if (echelle < Fenetre.ECHELLE) {
            throw new IllegalStateException("page à l'échelle " + echelle + " : l'encre se mesure à l'échelle "
                    + Fenetre.ECHELLE);
        }
        var tout = photo(page, FOND_UNI);
        var sansMots = photo(page, FOND_UNI + ".element-texte { color: transparent !important; }");
        var sansMarques = photo(page, FOND_UNI + ".element .marque { visibility: hidden !important; }");
        var defauts = new ArrayList<String>();
        for (var lue : paires) {
            var paire = (Map<?, ?>) lue;
            int gauche = (int) Math.floor(nombre(paire, "x") * echelle);
            int haut = (int) Math.floor(nombre(paire, "y") * echelle);
            int droite = Math.min(tout.getWidth(), (int) Math.ceil((nombre(paire, "x") + nombre(paire, "l")) * echelle));
            int bas = Math.min(tout.getHeight(), (int) Math.ceil((nombre(paire, "y") + nombre(paire, "h")) * echelle));
            int basDuMot = -1;
            int hautDeLaMarque = Integer.MAX_VALUE;
            for (int y = Math.max(0, haut); y < bas; y++) {
                for (int x = Math.max(0, gauche); x < droite; x++) {
                    if (differe(tout.getRGB(x, y), sansMots.getRGB(x, y))) {
                        basDuMot = y;
                    }
                    if (differe(tout.getRGB(x, y), sansMarques.getRGB(x, y))) {
                        hautDeLaMarque = Math.min(hautDeLaMarque, y);
                    }
                }
            }
            if (basDuMot >= 0 && hautDeLaMarque - basDuMot - 1 < echelle) {
                defauts.add("marque qui touche le mot : " + paire.get("mot"));
                System.out.println("ENCRE " + (hautDeLaMarque - basDuMot) + " " + page.url().replaceAll(".*controle.", "") + " " + paire.get("mot") + " " + tout.getWidth());
            }
        }
        return defauts;
    }

    /** Au-delà du bruit de rendu d'une photo à l'autre. */
    private static boolean differe(int a, int b) {
        for (int decalage = 0; decalage <= 16; decalage += 8) {
            if (Math.abs((a >> decalage & 0xff) - (b >> decalage & 0xff)) > 8) {
                return true;
            }
        }
        return false;
    }

    private static double nombre(Map<?, ?> paire, String cle) {
        return ((Number) paire.get(cle)).doubleValue();
    }

    private static BufferedImage photo(Page page, String style) {
        var options = new Page.ScreenshotOptions().setFullPage(true).setStyle(style);
        try {
            return ImageIO.read(new ByteArrayInputStream(page.screenshot(options)));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
