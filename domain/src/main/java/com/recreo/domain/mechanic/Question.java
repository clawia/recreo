package com.recreo.domain.mechanic;

import java.util.List;
import java.util.Optional;
import java.util.random.RandomGenerator;

/**
 * Ce qu'une mécanique reçoit du contenu : les textes communs à tous les écrans et de quoi juger une réponse.
 * Une réponse est toujours un texte : une proposition, un mot écrit ou l'identifiant d'une zone.
 */
public interface Question {

    /** E3 : la réponse est révélée au plus tard à cette erreur. */
    int ERREURS_AU_PLUS = 3;

    String id();

    String enonce();

    /** Vide quand le paquet n'a pas d'indice à montrer. */
    Optional<String> indice();

    Optional<String> explication();

    /** E12 : lu par l'adulte, à afficher séparément avec la mention "Adulte". */
    Optional<String> texteAVoixHaute();

    /** La réponse à montrer à la révélation. */
    String bonneReponse();

    /** Faux pour une réponse qui ne coûte rien (V7) : ce n'en est pas une, ou elle est déjà dans {@code erreurs}. */
    boolean recevable(String reponse, List<String> erreurs);

    boolean juste(String reponse);

    int erreursAvantRevelation();

    /** La même question avec tout ce que son écran tire au hasard. L'affichage ne tire plus rien ensuite. */
    Question melangee(RandomGenerator hasard);
}
