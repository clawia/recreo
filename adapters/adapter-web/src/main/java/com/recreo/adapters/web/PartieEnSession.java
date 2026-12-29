package com.recreo.adapters.web;

import com.recreo.domain.game.Jouee;
import com.recreo.domain.game.Partie;
import com.recreo.domain.game.PartieMemory;
import java.util.UUID;

/**
 * La partie d'une session. Un envoi qui ne correspond plus à la question et au nombre d'essais en cours est
 * ignoré : un double appui ne coûte rien (V7). Un envoi destiné à l'autre forme de partie est sans effet.
 */
final class PartieEnSession {

    private final String id = UUID.randomUUID().toString();
    private Jouee partie;

    PartieEnSession(Jouee partie) {
        this.partie = partie;
    }

    String id() {
        return id;
    }

    synchronized Jouee partie() {
        return partie;
    }

    /** Vrai quand l'envoi vient de l'écran en cours et n'a rien changé. */
    synchronized boolean repondre(int question, int essais, String reponse) {
        if (!(partie instanceof Partie questions) || questions.numero() != question
                || questions.question().erreurs().size() != essais) {
            return false;
        }
        partie = questions.repondre(reponse);
        return partie == questions;
    }

    synchronized void continuer(int question) {
        if (partie instanceof Partie questions && questions.numero() == question) {
            partie = questions.continuer();
        }
    }

    synchronized void retourner(int carte) {
        if (partie instanceof PartieMemory memory) {
            partie = memory.retourner(carte);
        }
    }

    synchronized void montrerUnePaire() {
        if (partie instanceof PartieMemory memory) {
            partie = memory.montrerUnePaire();
        }
    }

    synchronized void finir() {
        if (partie instanceof PartieMemory memory) {
            partie = memory.continuer();
        }
    }
}
