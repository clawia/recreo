package com.recreo.adapters.web;

import com.recreo.domain.game.Partie;
import java.util.UUID;

/**
 * La partie d'une session. Un envoi qui ne correspond plus à la question et au nombre d'essais en cours est
 * ignoré : un double appui ne coûte rien (V7).
 */
final class PartieEnSession {

    private final String id = UUID.randomUUID().toString();
    private Partie partie;

    PartieEnSession(Partie partie) {
        this.partie = partie;
    }

    String id() {
        return id;
    }

    synchronized Partie partie() {
        return partie;
    }

    synchronized void repondre(int question, int essais, String reponse) {
        if (partie.numero() == question && partie.question().erreurs().size() == essais) {
            partie = partie.repondre(reponse);
        }
    }

    synchronized void continuer(int question) {
        if (partie.numero() == question) {
            partie = partie.continuer();
        }
    }
}
