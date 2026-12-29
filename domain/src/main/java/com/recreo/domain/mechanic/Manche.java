package com.recreo.domain.mechanic;

import java.util.random.RandomGenerator;

/** Ce qu'un paquet donne à jouer en une fois : une question ou un plateau. */
public interface Manche {

    String id();

    /** La même manche avec tout ce que son écran tire au hasard. L'affichage ne tire plus rien ensuite. */
    Manche melangee(RandomGenerator hasard);
}
