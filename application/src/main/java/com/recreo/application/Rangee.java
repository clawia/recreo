package com.recreo.application;

import com.recreo.application.Plateau.Marque;
import com.recreo.domain.mechanic.QuestionAComposer;
import com.recreo.domain.mechanic.QuestionAOrdonner;
import com.recreo.domain.mechanic.QuestionEnCours;
import com.recreo.domain.mechanic.QuestionEnCours.Etat;
import com.recreo.domain.mechanic.QuestionASuite;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Un plateau à ordonner ou à composer tel qu'il s'affiche entre deux envois (ADR-0013). Le texte attendu d'une place non acquise
 * n'y figure qu'à la fin du plateau.
 *
 * @param reserve les tuiles à placer, dans l'ordre du tirage
 */
public record Rangee(QuestionASuite question, List<Place> places, List<Pion> reserve, boolean fini) {

    /** Jusqu'à cette longueur, les éléments d'un rangement tiennent sur une ligne. */
    private static final int ELEMENT_D_UN_RANG_AU_PLUS = 5;

    /** Au-delà, un élément est une phrase (M2l). */
    private static final int ELEMENT_COURT_AU_PLUS = 20;

    public enum Forme { RANG, COLONNE, PHRASE, MOT }

    /** @param refusees les places refusées à cette tuile, séparées par une espace (G6) */
    public record Pion(int rang, String texte, Marque marque, String refusees) {
    }

    /** @param pion la tuile verrouillée à cette place */
    public record Place(int rang, Optional<Pion> pion) {
    }

    static Rangee de(QuestionEnCours encours) {
        var question = (QuestionASuite) encours.question();
        var suite = question.suite();
        var erreurs = encours.erreurs();
        var etat = encours.etat();
        boolean fini = etat != Etat.A_REPONDRE;
        var acquises = suite.acquises(erreurs);
        var posees = suite.disposees(erreurs, fini);
        var rendues = erreurs.isEmpty() ? List.<String>of() : List.of(erreurs.getLast().split(" "));
        var places = IntStream.range(0, suite.attendue().size())
                .mapToObj(place -> new Place(place, Optional.ofNullable(posees.get(place))
                        .map(rang -> new Pion(rang, suite.tuiles().get(rang),
                                etat == Etat.TROUVEE || acquises.contains(place) ? Marque.JUSTE : Marque.REPONSE,
                                ""))))
                .toList();
        var reserve = IntStream.range(0, suite.tuiles().size())
                .filter(rang -> !fini && !posees.containsValue(rang))
                .mapToObj(rang -> new Pion(rang, suite.tuiles().get(rang),
                        rendues.contains(String.valueOf(rang)) ? Marque.A_REPLACER : Marque.AUCUNE,
                        suite.refusees(rang, erreurs).stream().sorted().map(String::valueOf)
                                .collect(Collectors.joining(" "))))
                .toList();
        return new Rangee(question, places, reserve, fini);
    }

    /** Déduite du contenu, jamais écrite au paquet. */
    public Forme forme() {
        if (question instanceof QuestionAComposer) {
            return Forme.MOT;
        }
        if (question instanceof QuestionAOrdonner ordre && ordre.type() == QuestionAOrdonner.Type.PHRASE) {
            return Forme.PHRASE;
        }
        return textes().stream().allMatch(t -> t.length() <= ELEMENT_D_UN_RANG_AU_PLUS) ? Forme.RANG : Forme.COLONNE;
    }

    /** M5b : le bout écrit avant les places, pour un rangement seulement. */
    public Optional<String> debut() {
        return question instanceof QuestionAOrdonner ordre ? ordre.debut() : Optional.empty();
    }

    public Optional<String> boutDeFin() {
        return question instanceof QuestionAOrdonner ordre ? ordre.fin() : Optional.empty();
    }

    /** Vrai quand une place porte cette marque : la légende d'un mot en dépend (T4). */
    public boolean montre(String marque) {
        return places.stream().anyMatch(place -> place.pion()
                .map(pion -> pion.marque().name().equals(marque)).orElse(false));
    }

    /** Les textes de toutes les tuiles : chaque place a la taille de la plus grande (ADR-0013). */
    public List<String> textes() {
        return question.suite().tuiles();
    }

    /** T1 : sur un plateau qui a un élément long, défiler est admis, donc on ne glisse pas. */
    public boolean glisser() {
        return textes().stream().allMatch(t -> t.length() <= ELEMENT_COURT_AU_PLUS);
    }

    public int aRemplir() {
        return (int) places.stream().filter(place -> place.pion().isEmpty()).count();
    }

    public int enTrop() {
        return textes().size() - places.size();
    }
}
