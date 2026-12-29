package com.recreo.domain.content;

import com.recreo.domain.mechanic.PlateauMemory;
import com.recreo.domain.mechanic.QuestionAAssocier;
import java.util.List;
import java.util.Random;

public record Paquet(String id, Descripteur descripteur, List<String> lignesDeReferentiel, Source source) {

    /** Les bornes d'un plateau changent avec le niveau, que la mécanique ignore (ADR-0008). */
    public Paquet {
        boolean cp = descripteur.niveau() == Niveau.CP;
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
            }
        }
    }

    private static void borner(String quoi, int nombre, int auMoins, int auPlus) {
        if (nombre < auMoins || nombre > auPlus) {
            throw new IllegalArgumentException(quoi + " : " + nombre + ", il en faut " + auMoins + " à " + auPlus);
        }
    }
}
