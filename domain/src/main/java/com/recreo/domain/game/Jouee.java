package com.recreo.domain.game;

import com.recreo.domain.content.Jeu;

/** La partie d'une session, de l'une ou l'autre forme (ADR-0008). */
public sealed interface Jouee permits Partie, PartieMemory {

    Jeu jeu();

    boolean finie();
}
