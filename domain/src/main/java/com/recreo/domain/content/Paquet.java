package com.recreo.domain.content;

import com.recreo.domain.mechanic.PlateauMemory;
import com.recreo.domain.mechanic.QuestionAAssocier;
import com.recreo.domain.mechanic.QuestionAComposer;
import com.recreo.domain.mechanic.QuestionADenombrer;
import com.recreo.domain.mechanic.QuestionAOrdonner;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public record Paquet(String id, Descripteur descripteur, List<String> lignesDeReferentiel, Source source) {

    /** Les bornes d'un plateau changent avec le niveau, que la mécanique ignore (ADR-0008). */
    public Paquet {
        boolean cp = descripteur.niveau() == Niveau.CP;
        var collections = new ArrayList<QuestionADenombrer>();
        for (var manche : source.toutes(new Random(0))) {
            String ou = id + " " + manche.id() + " : ";
            if (manche instanceof QuestionAAssocier plateau) {
                if (plateau.forme() == QuestionAAssocier.Forme.CLASSER) {
                    // M2a
                    borner(ou + "catégories", plateau.cibles().size(), 2, cp ? 3 : 4);
                    borner(ou + "éléments à classer", plateau.elements().size(), cp ? 4 : 6, cp ? 6 : 8);
                } else {
                    // M2b
                    borner(ou + "paires à relier", plateau.elements().size(), 2, cp ? 4 : 6);
                }
            } else if (manche instanceof PlateauMemory memory) {
                // M3a
                borner(ou + "paires d'un memory", memory.paires().size(), cp ? 4 : 6, cp ? 6 : 8);
            } else if (manche instanceof QuestionAOrdonner ordre) {
                // M5a, l'élément en trop d'une phrase compris.
                int elements = ordre.suite().tuiles().size();
                if (ordre.type() == QuestionAOrdonner.Type.RANGEMENT) {
                    borner(ou + "éléments à ranger", elements, cp ? 3 : 4, cp ? 5 : 6);
                } else {
                    borner(ou + "éléments d'une phrase", elements, cp ? 3 : 4, cp ? 6 : 7);
                    borner(ou + "élément en trop", elements - ordre.suite().attendue().size(), 0, 1);
                }
            } else if (manche instanceof QuestionAComposer puzzle) {
                verifierLePuzzle(ou, puzzle, cp);
            } else if (manche instanceof QuestionADenombrer collection) {
                collections.add(collection);
            }
        }
        if (!collections.isEmpty()) {
            verifierLesCollections(id + " : ", collections, cp);
        }
    }

    /** M11a et M11h sur tout le paquet. */
    private static void verifierLesCollections(String ou, List<QuestionADenombrer> collections, boolean cp) {
        if (!cp) {
            throw new IllegalArgumentException(ou + "on ne dénombre qu'au CP");
        }
        borner(ou + "collections", collections.size(), 3, 4);
        borner(ou + "collections au-delà de 60",
                (int) collections.stream().filter(c -> c.nombre() > 60).count(), 1, 2);
        borner(ou + "objets en tout", collections.stream().mapToInt(QuestionADenombrer::nombre).sum(), 0, 200);
        var visees = collections.stream()
                .flatMap(c -> c.propositions().stream().filter(p -> p != c.nombre())
                        .map(p -> QuestionADenombrer.erreur(c.nombre(), p)))
                .distinct().count();
        if (visees != QuestionADenombrer.Erreur.values().length) {
            throw new IllegalArgumentException(ou + "chaque erreur de comptage sert au moins une fois");
        }
    }

    /** M4a, M4b et M4e. */
    private static void verifierLePuzzle(String ou, QuestionAComposer puzzle, boolean cp) {
        int aPlacer = puzzle.suite().attendue().size();
        int tuiles = puzzle.suite().tuiles().size();
        borner(ou + "tuiles en trop", tuiles - aPlacer, cp ? 0 : 1, cp ? 1 : 2);
        borner(ou + "tuiles du mot", cp ? tuiles : aPlacer, cp ? 2 : 3, cp ? 5 : 8);
        if (cp) {
            // P0760 : avec une seule, l'enfant choisit un graphème, il n'écrit pas un mot.
            borner(ou + "tuiles à placer", aPlacer, 2, tuiles);
        }
        if (cp && puzzle.illustration().isEmpty() && puzzle.texteAVoixHaute().isEmpty()) {
            throw new IllegalArgumentException(ou + "le mot est donné par une image ou par texteAVoixHaute");
        }
        if (!cp && puzzle.definition().isEmpty()) {
            throw new IllegalArgumentException(ou + "le mot est donné par un énoncé");
        }
    }

    private static void borner(String quoi, int nombre, int auMoins, int auPlus) {
        if (nombre < auMoins || nombre > auPlus) {
            throw new IllegalArgumentException(quoi + " : " + nombre + ", il en faut " + auMoins + " à " + auPlus);
        }
    }
}
