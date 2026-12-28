package com.recreo.domain.mechanic;

import java.util.Arrays;

/** Les façons de jouer. {@code id} est la valeur de {@code mecanique} dans le catalogue. */
public enum Mecanique {
    CHOIX("choix", Famille.CHOISIR, QuestionAChoix.class),
    DESIGNATION("designation", Famille.DESIGNER, QuestionADesignation.class),
    SAISIE("saisie", Famille.ECRIRE, QuestionASaisir.class);

    private final String id;
    private final Famille famille;
    private final Class<? extends Question> question;

    Mecanique(String id, Famille famille, Class<? extends Question> question) {
        this.id = id;
        this.famille = famille;
        this.question = question;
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

    /** Le type de question que cette mécanique sait jouer. */
    public Class<? extends Question> question() {
        return question;
    }
}
