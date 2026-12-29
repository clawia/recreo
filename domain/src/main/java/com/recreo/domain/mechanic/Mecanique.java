package com.recreo.domain.mechanic;

import java.util.Arrays;

/** Les façons de jouer. {@code id} est la valeur de {@code mecanique} dans le catalogue. */
public enum Mecanique {
    CHOIX("choix", Famille.CHOISIR, QuestionAChoix.class),
    DESIGNATION("designation", Famille.DESIGNER, QuestionADesignation.class),
    SAISIE("saisie", Famille.ECRIRE, QuestionASaisir.class),
    ASSOCIER("associer", Famille.CLASSER, QuestionAAssocier.class),
    MEMORY("memory", Famille.MEMORISER, PlateauMemory.class);

    private final String id;
    private final Famille famille;
    private final Class<? extends Manche> manche;

    Mecanique(String id, Famille famille, Class<? extends Manche> manche) {
        this.id = id;
        this.famille = famille;
        this.manche = manche;
    }

    public static Mecanique de(String id) {
        return Arrays.stream(values())
                .filter(mecanique -> mecanique.id.equals(id))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("mécanique inconnue : " + id));
    }

    public String id() {
        return id;
    }

    public Famille famille() {
        return famille;
    }

    /** Le type de manche que cette mécanique sait jouer. */
    public Class<? extends Manche> manche() {
        return manche;
    }
}
