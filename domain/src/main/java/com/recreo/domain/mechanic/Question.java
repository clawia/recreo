package com.recreo.domain.mechanic;

import java.util.List;
import java.util.Optional;
import java.util.random.RandomGenerator;

/**
 * Ce qu'une mécanique reçoit du contenu : les textes communs à tous les écrans et de quoi juger une réponse.
 * Une réponse est toujours un texte : une proposition, un mot écrit ou l'identifiant d'une zone.
 */
public interface Question extends Manche {

    /** E3 : la réponse est révélée au plus tard à cette erreur. */
    int ERREURS_AU_PLUS = 3;

    String enonce();

    /** Vide quand le paquet n'a pas d'indice à montrer. */
    Optional<String> indice();

    /** L'indice d'après les réponses fausses déjà données. {@link QuestionEnCours} décide quand il se montre. */
    default Optional<String> indice(List<String> erreurs) {
        return indice();
    }

    Optional<String> explication();

    /** E12 : lu par l'adulte, à afficher séparément avec la mention "Adulte". */
    Optional<String> texteAVoixHaute();

    /** La réponse à montrer à la révélation. */
    String bonneReponse();

    /** La partie de l'énoncé à mettre en évidence. */
    default Optional<String> partDesignee() {
        return Optional.empty();
    }

    /** La réponse qui peut s'écrire dans l'énoncé une fois la question finie. */
    default Optional<String> reponseAPlacer() {
        return Optional.of(bonneReponse());
    }

    /** L'énoncé à afficher, avec {@code reponse} à sa place quand elle est donnée. */
    default List<Segment> segments(Optional<String> reponse) {
        return Segment.decouper(enonce(), partDesignee(), reponse);
    }

    /** L'énoncé à relire à la fin : le mot désigné, sans la réponse. */
    default List<Segment> segmentsSansReponse() {
        return segments(Optional.empty());
    }

    /** L'énoncé à relire à la fin, avec la réponse quand la mécanique la demande. */
    default List<Segment> segmentsARevoir() {
        return segmentsSansReponse();
    }

    /** Les supports d'un item, vides pour une mécanique qui n'en a pas : l'écran de fin les demande à toutes. */
    default boolean propositionsEnImages() {
        return false;
    }

    default Optional<String> texteSupport() {
        return Optional.empty();
    }

    default Optional<Illustration> illustration() {
        return Optional.empty();
    }

    default Optional<Tableau> tableau() {
        return Optional.empty();
    }

    default Optional<SupportAnglais> supportAnglais() {
        return Optional.empty();
    }

    /** Faux pour une réponse qui ne coûte rien (V7) : ce n'en est pas une, ou elle est déjà dans {@code erreurs}. */
    boolean recevable(String reponse, List<String> erreurs);

    boolean juste(String reponse);

    int erreursAvantRevelation();

    @Override
    Question melangee(RandomGenerator hasard);
}
