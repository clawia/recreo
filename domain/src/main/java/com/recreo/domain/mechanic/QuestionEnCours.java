package com.recreo.domain.mechanic;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Une question et les réponses déjà essayées. Immuable. Un état ne s'obtient qu'en jouant : pas de
 * constructeur public (ADR-0002).
 */
public final class QuestionEnCours {

    public enum Etat { A_REPONDRE, TROUVEE, REVELEE }

    private final Question question;
    private final List<String> erreurs;
    private final boolean trouvee;

    private QuestionEnCours(Question question, List<String> erreurs, boolean trouvee) {
        this.question = question;
        this.erreurs = List.copyOf(erreurs);
        this.trouvee = trouvee;
    }

    public static QuestionEnCours nouvelle(Question question) {
        return new QuestionEnCours(question, List.of(), false);
    }

    /** Rend le même état quand la réponse ne compte pas : non recevable, déjà essayée ou question finie (V7). */
    public QuestionEnCours repondre(String reponse) {
        if (etat() != Etat.A_REPONDRE || !question.recevable(reponse, erreurs)) {
            return this;
        }
        if (question.juste(reponse)) {
            return new QuestionEnCours(question, erreurs, true);
        }
        var suivantes = new ArrayList<>(erreurs);
        suivantes.add(reponse);
        return new QuestionEnCours(question, suivantes, false);
    }

    public Question question() {
        return question;
    }

    /** Les réponses fausses, dans l'ordre des essais. */
    public List<String> erreurs() {
        return erreurs;
    }

    public Etat etat() {
        if (trouvee) {
            return Etat.TROUVEE;
        }
        return erreurs.size() >= question.erreursAvantRevelation() ? Etat.REVELEE : Etat.A_REPONDRE;
    }

    /** L'indice à afficher : aucun avant la première erreur (E1). */
    public Optional<String> indice() {
        return erreurs.isEmpty() ? Optional.empty() : question.indice();
    }

    public boolean trouveeDuPremierCoup() {
        return trouvee && erreurs.isEmpty();
    }
}
