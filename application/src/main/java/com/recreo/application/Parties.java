package com.recreo.application;

import com.recreo.domain.game.Partie;
import java.util.Optional;
import java.util.random.RandomGenerator;

/** Ouvre les parties et en tire ce que les écrans affichent. */
public final class Parties {

    private final Catalogue catalogue;
    private final RandomGenerator hasard;

    public Parties(Catalogue catalogue, RandomGenerator hasard) {
        this.catalogue = catalogue;
        this.hasard = hasard;
    }

    /** Vide quand le catalogue ne sert pas ce jeu. */
    public Optional<Partie> demarrer(String jeuId) {
        return catalogue.jeux().stream()
                .filter(jeu -> jeu.id().equals(jeuId))
                .findFirst()
                .map(jeu -> Partie.nouvelle(jeu, hasard));
    }

    public static Ecran ecran(Partie partie) {
        return new Ecran(partie.jeu(), partie.numero(), partie.total(), partie.coeurs(), partie.question());
    }

    public static Bilan bilan(Partie partie) {
        return new Bilan(partie.jeu(), partie.trouveesDuPremierCoup(), partie.jouees(), partie.revelees());
    }
}
