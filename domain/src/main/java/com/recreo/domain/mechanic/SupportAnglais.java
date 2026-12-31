package com.recreo.domain.mechanic;

import java.util.HashSet;
import java.util.List;

/** Un support en anglais et les mots traduits sous lui (M8f, AN2). */
public record SupportAnglais(String texte, List<Traduction> traductions) {

    private static final int TRADUCTIONS_AU_PLUS = 5;

    public record Traduction(String mot, String traduction) {
    }

    public SupportAnglais {
        traductions = List.copyOf(traductions);
        if (traductions.size() > TRADUCTIONS_AU_PLUS) {
            throw new IllegalArgumentException("AN2 : " + TRADUCTIONS_AU_PLUS + " mots traduits au plus");
        }
        var mots = new HashSet<String>();
        for (var traduction : traductions) {
            if (!mots.add(Mots.simplifier(traduction.mot()))) {
                throw new IllegalArgumentException("AN2 : le mot '" + traduction.mot() + "' est traduit deux fois");
            }
            if (!Mots.contient(texte, traduction.mot())) {
                throw new IllegalArgumentException("AN2 : le mot '" + traduction.mot() + "' n'est pas dans le texte");
            }
        }
    }
}
