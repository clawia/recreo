package com.recreo.domain.game;

import com.recreo.domain.content.Jeu;
import com.recreo.domain.content.Niveau;
import com.recreo.domain.mechanic.Question;
import com.recreo.domain.mechanic.QuestionEnCours;
import com.recreo.domain.mechanic.QuestionEnCours.Etat;
import java.util.ArrayList;
import java.util.List;
import java.util.random.RandomGenerator;

/** Les questions d'une partie, les cœurs et ce qu'il faut pour l'écran de fin. Immuable. */
public final class Partie implements Jouee {

    /** V1. */
    public static final int COEURS_AU_PLUS = 3;

    /** E9. */
    public static final int QUESTIONS_AU_PLUS = 10;

    /** V3 et V4 : ce qui change avec le niveau (V9). */
    private record RegleDesVies(boolean rendUnCoeur, boolean sArreteSansCoeur) {

        static RegleDesVies de(Niveau niveau) {
            return switch (niveau) {
                case CP -> new RegleDesVies(true, false);
                case CM1, CM2 -> new RegleDesVies(false, true);
            };
        }
    }

    private final Jeu jeu;
    private final List<Question> questions;
    private final int rang;
    private final QuestionEnCours question;
    private final int coeurs;
    private final int trouveesDuPremierCoup;
    private final List<Question> revelees;
    private final boolean finie;

    private Partie(Jeu jeu, List<Question> questions, int rang, QuestionEnCours question, int coeurs,
            int trouveesDuPremierCoup, List<Question> revelees, boolean finie) {
        this.jeu = jeu;
        this.questions = questions;
        this.rang = rang;
        this.question = question;
        this.coeurs = coeurs;
        this.trouveesDuPremierCoup = trouveesDuPremierCoup;
        this.revelees = List.copyOf(revelees);
        this.finie = finie;
    }

    public static Partie nouvelle(Jeu jeu, RandomGenerator hasard) {
        int nombre = Math.min(jeu.nombreDeManches(), QUESTIONS_AU_PLUS);
        // Une partie ne joue que des questions : le memory a la sienne (ADR-0008).
        var questions = jeu.paquet().source().tirer(nombre, hasard).stream().map(Question.class::cast).toList();
        return new Partie(jeu, questions, 0, QuestionEnCours.nouvelle(questions.getFirst()), COEURS_AU_PLUS, 0,
                List.of(), false);
    }

    /** Rend la même partie quand la réponse ne compte pas (V7). */
    public Partie repondre(String reponse) {
        var suivante = question.repondre(reponse);
        if (finie || suivante == question) {
            return this;
        }
        var regle = RegleDesVies.de(jeu.paquet().descripteur().niveau());
        int restants = coeurs;
        int premierCoup = trouveesDuPremierCoup;
        var aRevoir = new ArrayList<>(revelees);
        if (suivante.etat() == Etat.REVELEE) {
            restants = Math.max(0, coeurs - 1);
            aRevoir.add(suivante.question());
        } else if (suivante.trouveeDuPremierCoup()) {
            premierCoup++;
            if (regle.rendUnCoeur()) {
                restants = Math.min(COEURS_AU_PLUS, coeurs + 1);
            }
        }
        return new Partie(jeu, questions, rang, suivante, restants, premierCoup, aRevoir, false);
    }

    /** Passe à la question suivante ou à la fin. Sans effet tant que la question attend une réponse. */
    public Partie continuer() {
        if (finie || question.etat() == Etat.A_REPONDRE) {
            return this;
        }
        var regle = RegleDesVies.de(jeu.paquet().descripteur().niveau());
        boolean derniere = rang == questions.size() - 1 || (regle.sArreteSansCoeur() && coeurs == 0);
        int prochain = derniere ? rang : rang + 1;
        var prochaine = derniere ? question : QuestionEnCours.nouvelle(questions.get(prochain));
        return new Partie(jeu, questions, prochain, prochaine, coeurs, trouveesDuPremierCoup, revelees, derniere);
    }

    public Jeu jeu() {
        return jeu;
    }

    /** Rang de la question en cours, à partir de 1. */
    public int numero() {
        return rang + 1;
    }

    public int total() {
        return questions.size();
    }

    public int coeurs() {
        return coeurs;
    }

    public QuestionEnCours question() {
        return question;
    }

    public boolean finie() {
        return finie;
    }

    public int trouveesDuPremierCoup() {
        return trouveesDuPremierCoup;
    }

    /** Les questions trouvées ou révélées. */
    public int jouees() {
        return question.etat() == Etat.A_REPONDRE ? rang : rang + 1;
    }

    /** Les questions révélées, dans l'ordre de la partie (E10). */
    public List<Question> revelees() {
        return revelees;
    }
}
