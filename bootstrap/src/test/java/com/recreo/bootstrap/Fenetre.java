package com.recreo.bootstrap;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/** Les tailles de contrôle d'ADR-0009. "Visible sans défiler" : le bas de l'élément ne dépasse pas basLimite. */
enum Fenetre {
    PORTRAIT_ETROIT(640, 1024, 1024),
    PORTRAIT(744, 1133, 1133),
    /** F1 : les barres du navigateur laissent 551 px. */
    PAYSAGE(1024, 640, 551),
    /** F2 : saisie seulement. */
    CLAVIER(1024, 360, 360);

    /** P0881 : à l'échelle 1, l'encre s'arrondit à la rangée entière et cache un écart de 0,5 px. */
    static final int ECHELLE = 2;

    final int largeur;
    final int hauteur;
    final int basLimite;

    Fenetre(int largeur, int hauteur, int basLimite) {
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.basLimite = basLimite;
    }

    Browser.NewPageOptions options() {
        return new Browser.NewPageOptions().setViewportSize(largeur, hauteur).setDeviceScaleFactor(ECHELLE);
    }

    void appliquer(Page page) {
        page.setViewportSize(largeur, hauteur);
    }

    /** Les défauts que controle-ecran.js lit sur la page, puis ceux qui ne se voient qu'aux pixels. */
    List<?> defauts(Page page) {
        var defauts = new ArrayList<Object>((List<?>) page.evaluate(SCRIPT, basLimite));
        defauts.addAll(Encre.defauts(page));
        return defauts;
    }

    static final String SCRIPT = lire();

    private static String lire() {
        try (var flux = Fenetre.class.getResourceAsStream("/controle-ecran.js")) {
            return new String(flux.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
