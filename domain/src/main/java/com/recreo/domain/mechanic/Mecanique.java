package com.recreo.domain.mechanic;

import java.util.Arrays;

/** Les façons de jouer. {@code id} est la valeur de {@code mecanique} dans le catalogue. */
public enum Mecanique {
    CHOIX("choix", Famille.CHOISIR, QuestionAChoix.class),
    DESIGNATION("designation", Famille.DESIGNER, QuestionADesignation.class),
    SAISIE("saisie", Famille.ECRIRE, QuestionASaisir.class),
    ASSOCIER("associer", Famille.CLASSER, QuestionAAssocier.class),
    MEMORY("memory", Famille.MEMORISER, PlateauMemory.class),
    GLISSER_DEPOSER("glisser-deposer", Famille.ORDONNER, QuestionAOrdonner.class),
    PUZZLE("puzzle", Famille.COMPOSER, QuestionAComposer.class),
    TEXTE_A_TROU("texte-a-trou", Famille.CHOISIR, QuestionAChoix.class),
    DENOMBRER("denombrer", Famille.CHOISIR, QuestionADenombrer.class),
    DROITE_GRADUEE("droite-graduee", Famille.SITUER, QuestionASituer.class);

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

    /** Une manche est un plateau où l'on place des éléments puis valide (E9, M2n). */
    public boolean enPlateaux() {
        return this == ASSOCIER || this == GLISSER_DEPOSER || this == PUZZLE;
    }

    /** Le type de manche que cette mécanique sait jouer. */
    public Class<? extends Manche> manche() {
        return manche;
    }
}
