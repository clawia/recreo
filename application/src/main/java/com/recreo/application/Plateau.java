package com.recreo.application;

import com.recreo.domain.mechanic.QuestionAAssocier;
import com.recreo.domain.mechanic.QuestionAAssocier.Element;
import com.recreo.domain.mechanic.QuestionAAssocier.Forme;
import com.recreo.domain.mechanic.QuestionEnCours;
import com.recreo.domain.mechanic.QuestionEnCours.Etat;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Un plateau à associer tel qu'il s'affiche entre deux envois. La cible juste d'un élément non acquis n'y
 * figure qu'à la fin du plateau.
 *
 * @param reserve les éléments à placer, dans l'ordre du tirage
 */
public record Plateau(QuestionAAssocier question, List<Cible> cibles, List<Pion> reserve, boolean fini) {

    /** La longueur au-delà de laquelle un élément est une phrase (M2l). */
    private static final int ELEMENT_COURT_AU_PLUS = 20;

    /** Ce qu'un élément dit de lui après une validation. */
    public enum Marque { AUCUNE, JUSTE, REPONSE, A_REPLACER }

    /** @param refusees les rangs des cibles refusées à cet élément, séparés par une espace (M2g) */
    public record Pion(int rang, Element element, Marque marque, String refusees) {
    }

    /**
     * @param places les éléments verrouillés dans cette cible
     * @param enTrop la cible sans élément, dite à la fin du plateau seulement (M2j)
     */
    public record Cible(int rang, String nom, List<Pion> places, boolean enTrop) {
    }

    static Plateau de(QuestionEnCours encours) {
        var question = (QuestionAAssocier) encours.question();
        var erreurs = encours.erreurs();
        var etat = encours.etat();
        boolean fini = etat != Etat.A_REPONDRE;
        var acquis = question.acquis(erreurs);
        var pions = IntStream.range(0, question.elements().size())
                .mapToObj(i -> new Pion(i, question.elements().get(i),
                        marque(etat, acquis, i, erreurs.isEmpty()),
                        question.ciblesRefusees(i, erreurs).stream().sorted().map(String::valueOf)
                                .collect(Collectors.joining(" "))))
                .toList();
        var cibles = IntStream.range(0, question.cibles().size())
                .mapToObj(j -> new Cible(j, question.cibles().get(j),
                        pions.stream()
                                .filter(p -> (fini || acquis.contains(p.rang()))
                                        && question.solution().get(p.rang()) == j)
                                .toList(),
                        fini && !question.solution().contains(j)))
                .toList();
        var reserve = fini ? List.<Pion>of() : pions.stream().filter(p -> !acquis.contains(p.rang())).toList();
        return new Plateau(question, cibles, reserve, fini);
    }

    private static Marque marque(Etat etat, Set<Integer> acquis, int rang, boolean sansErreur) {
        if (etat == Etat.TROUVEE || acquis.contains(rang)) {
            return Marque.JUSTE;
        }
        if (etat == Etat.REVELEE) {
            return Marque.REPONSE;
        }
        return sansErreur ? Marque.AUCUNE : Marque.A_REPLACER;
    }

    public boolean relier() {
        return question.forme() == Forme.RELIER;
    }

    /** M2e. */
    public int aReplacer() {
        return reserve.size();
    }

    public boolean phrases() {
        return question.elements().stream()
                .anyMatch(e -> e.image().isEmpty() && e.texte().length() > ELEMENT_COURT_AU_PLUS);
    }

    public boolean avecSupport() {
        return !question.support().isEmpty() || question.illustration().isPresent();
    }
}
