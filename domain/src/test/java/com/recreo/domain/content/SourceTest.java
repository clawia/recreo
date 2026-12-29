package com.recreo.domain.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.recreo.domain.mechanic.Mecanique;
import com.recreo.domain.mechanic.Question;
import com.recreo.domain.mechanic.QuestionAChoix;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.random.RandomGenerator;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

class SourceTest {

    static final AdditionsBornees ADDITIONS = new AdditionsBornees(10, 3, "Un indice");

    @Test
    void toutesLesAdditionsBorneesSontDonnees() {
        var toutes = ADDITIONS.questions(new Random(1));
        assertEquals(65, toutes.size());
        assertEquals(65, toutes.stream().map(Question::enonce).distinct().count());
        for (var question : toutes) {
            var nombres = ((QuestionAChoix) question).propositions().stream().map(Integer::valueOf).toList();
            assertEquals(3, nombres.size());
            assertTrue(nombres.stream().allMatch(nombre -> nombre >= 0), nombres::toString);
        }
    }

    /** 20 additions avec zéro de poids 1, 45 sans zéro de poids 3 : 20 / 155, soit 12,9 %. */
    @Test
    void lesAdditionsAvecZeroSontRares() {
        var hasard = new Random(1);
        long avecZero = IntStream.range(0, 20_000)
                .mapToObj(i -> ((Question) ADDITIONS.tirer(1, hasard).getFirst()).enonce())
                .filter(enonce -> enonce.startsWith("0 ") || enonce.endsWith(" 0"))
                .count();
        assertEquals(0.129, avecZero / 20_000.0, 0.01);
    }

    @Test
    void unJeuRefuseUneQuestionQueSaMecaniqueNeSaitPasJouer() {
        var descripteur = new Descripteur("Une matière", Niveau.CP, "Un domaine", "Une compétence");
        var paquet = new Paquet("fictif", descripteur, List.of("XXX-CP-01"),
                new ItemsEcrits(List.of(new AutreQuestion("autre-0", "Un énoncé", "a"))));
        var erreur = assertThrows(IllegalArgumentException.class, () -> new Jeu("jeu", "Un titre", "Une consigne",
                Optional.empty(), Mecanique.CHOIX, paquet, 1));
        assertTrue(erreur.getMessage().contains("autre-0"), erreur::getMessage);
    }

    record AutreQuestion(String id, String enonce, String bonneReponse) implements Question {

        @Override
        public Optional<String> indice() {
            return Optional.empty();
        }

        @Override
        public Optional<String> explication() {
            return Optional.empty();
        }

        @Override
        public Optional<String> texteAVoixHaute() {
            return Optional.empty();
        }

        @Override
        public boolean recevable(String reponse, List<String> erreurs) {
            return true;
        }

        @Override
        public boolean juste(String reponse) {
            return bonneReponse.equals(reponse);
        }

        @Override
        public int erreursAvantRevelation() {
            return ERREURS_AU_PLUS;
        }

        @Override
        public Question melangee(RandomGenerator hasard) {
            return this;
        }
    }
}
