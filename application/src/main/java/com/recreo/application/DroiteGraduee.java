package com.recreo.application;

import com.recreo.domain.mechanic.QuestionASituer;
import com.recreo.domain.mechanic.QuestionEnCours;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

/**
 * La droite à afficher (ADR-0016). Avant la fin de la question, seuls les repères sont écrits et aucune
 * graduation n'est désignée comme juste (M7e).
 */
public record DroiteGraduee(List<Graduation> graduations, boolean finie) {

    public enum Marque { AUCUNE, ESSAYEE, JUSTE, REPONSE }

    /** @param derniere la dernière réponse fausse, d'où part l'indice (U4, M7m) */
    public record Graduation(int rang, Optional<String> repere, Optional<String> nombrePlace, Marque marque,
            boolean derniere) {
    }

    static DroiteGraduee de(QuestionEnCours encours) {
        var question = (QuestionASituer) encours.question();
        var etat = encours.etat();
        boolean finie = etat != QuestionEnCours.Etat.A_REPONDRE;
        var derniere = etat == QuestionEnCours.Etat.TROUVEE || encours.erreurs().isEmpty()
                ? Optional.<String>empty() : Optional.of(encours.erreurs().getLast());
        var bonne = etat == QuestionEnCours.Etat.TROUVEE ? Marque.JUSTE : Marque.REPONSE;
        return de(question, finie, bonne, encours.erreurs(), derniere);
    }

    /** M7o : une question révélée, relue à la fin avec le nombre placé. */
    static DroiteGraduee revue(QuestionASituer question) {
        return de(question, true, Marque.REPONSE, List.of(), Optional.empty());
    }

    private static DroiteGraduee de(QuestionASituer question, boolean finie, Marque bonne, List<String> erreurs,
            Optional<String> derniere) {
        var graduations = IntStream.range(0, question.graduations()).mapToObj(rang -> {
            var reponse = String.valueOf(rang);
            boolean placee = finie && question.juste(reponse);
            return new Graduation(rang,
                    question.reperes().stream().filter(repere -> question.rang(repere) == rang).findFirst(),
                    placee ? Optional.of(question.nombre()) : Optional.empty(),
                    placee ? bonne : (erreurs.contains(reponse) ? Marque.ESSAYEE : Marque.AUCUNE),
                    derniere.filter(reponse::equals).isPresent());
        }).toList();
        return new DroiteGraduee(graduations, finie);
    }

    /** La longueur du plus long repère : il déborde de sa colonne, la marge des bouts en dépend (U3). */
    public int chiffres() {
        return graduations.stream().flatMap(g -> g.repere().stream()).mapToInt(String::length).max().orElse(0);
    }
}
