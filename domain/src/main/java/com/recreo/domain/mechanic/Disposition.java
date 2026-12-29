package com.recreo.domain.mechanic;

import java.util.List;

/** La présentation d'un jeu à choix. Elle vient de tout le paquet : elle ne change pas d'une question à l'autre. */
public enum Disposition {
    ROULEAUX_EN_LIGNE,
    ROULEAUX_EN_COLONNE,
    CARTE;

    /** M1a. */
    private static final int LONGUEUR_D_UN_ROULEAU_AU_PLUS = 12;

    /** P1 : au-delà, les rouleaux sont l'un sous l'autre. */
    private static final int LONGUEUR_COTE_A_COTE_AU_PLUS = 4;

    /** P1 : quand l'adulte lit tous les items, son bloc ne laisse pas la place aux rouleaux en colonne (D6). */
    private static final int LONGUEUR_COTE_A_COTE_AU_PLUS_SI_LU = 6;

    /** Les propositions en images ne comptent pas : elles se montrent toujours en carte-question. */
    public static Disposition de(List<? extends Question> paquet) {
        int longueur = paquet.stream()
                .filter(question -> question instanceof QuestionAChoix choix && !choix.propositionsEnImages())
                .flatMap(question -> ((QuestionAChoix) question).propositions().stream())
                .mapToInt(String::length)
                .max()
                .orElse(Integer.MAX_VALUE);
        int coteACote = paquet.stream().allMatch(question -> question.texteAVoixHaute().isPresent())
                ? LONGUEUR_COTE_A_COTE_AU_PLUS_SI_LU
                : LONGUEUR_COTE_A_COTE_AU_PLUS;
        if (longueur <= coteACote) {
            return ROULEAUX_EN_LIGNE;
        }
        return longueur <= LONGUEUR_D_UN_ROULEAU_AU_PLUS ? ROULEAUX_EN_COLONNE : CARTE;
    }
}
