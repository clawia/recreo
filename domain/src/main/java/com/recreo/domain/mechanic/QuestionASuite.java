package com.recreo.domain.mechanic;

import java.util.List;
import java.util.Optional;

/** Les règles communes à l'ordre et au puzzle. Une réponse est au format de {@link Suite}. */
public interface QuestionASuite extends Question {

    Suite suite();

    /** La consigne du jeu suffit, sauf définition. */
    @Override
    default String enonce() {
        return "";
    }

    /** Au format d'une réponse. Ne s'affiche jamais. */
    @Override
    default String bonneReponse() {
        return suite().bonneReponse();
    }

    @Override
    default Optional<String> reponseAPlacer() {
        return Optional.empty();
    }

    @Override
    default boolean recevable(String reponse, List<String> erreurs) {
        return suite().recevable(reponse, erreurs);
    }

    @Override
    default boolean juste(String reponse) {
        return suite().juste(reponse);
    }

    /** G4. Sous 4 textes différents, les places refusées rendent la troisième erreur impossible (P0503). */
    @Override
    default int erreursAvantRevelation() {
        return ERREURS_AU_PLUS;
    }
}
