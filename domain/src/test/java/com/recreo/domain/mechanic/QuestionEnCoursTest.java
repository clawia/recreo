package com.recreo.domain.mechanic;

import static com.recreo.domain.mechanic.QuestionEnCours.Etat.A_REPONDRE;
import static com.recreo.domain.mechanic.QuestionEnCours.Etat.REVELEE;
import static com.recreo.domain.mechanic.QuestionEnCours.Etat.TROUVEE;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class QuestionEnCoursTest {

    static QuestionAChoix question(String partDesignee, String bonne, List<String> propositions) {
        return new QuestionAChoix("item-0", "Un énoncé", propositions, List.of(), bonne, Optional.of("Un indice"),
                Optional.empty(), Optional.empty(), Optional.empty(), Optional.ofNullable(partDesignee),
                Optional.empty(), Optional.empty());
    }

    static QuestionEnCours aQuatrePropositions() {
        return QuestionEnCours.nouvelle(question(null, "a", List.of("a", "b", "c", "d")));
    }

    @ParameterizedTest
    @CsvSource({"2, 1", "3, 2", "4, 3", "5, 3"})
    void laReponseEstReveleeALaDerniereErreurPermise(int propositions, int erreurs) {
        var toutes = List.of("a", "b", "c", "d", "e").subList(0, propositions);
        var question = QuestionEnCours.nouvelle(question(null, "a", toutes));
        for (int i = 1; i <= erreurs; i++) {
            assertEquals(A_REPONDRE, question.etat());
            question = question.repondre(toutes.get(i));
        }
        assertEquals(REVELEE, question.etat());
        assertEquals(toutes.subList(1, erreurs + 1), question.erreurs());
        assertSame(question, question.repondre("a"));
    }

    @Test
    void laDerniereReponseSeRetrouveDansChaqueEtat() {
        var depart = aQuatrePropositions();
        assertEquals(Optional.empty(), depart.derniereReponse());
        assertEquals(Optional.of("b"), depart.repondre("b").derniereReponse());
        assertEquals(Optional.of("a"), depart.repondre("b").repondre("a").derniereReponse());
        var revelee = depart.repondre("b").repondre("c").repondre("d");
        assertEquals(REVELEE, revelee.etat());
        assertEquals(Optional.of("d"), revelee.derniereReponse());
    }

    @Test
    void lIndiceAttendLaPremiereErreur() {
        assertEquals(Optional.empty(), aQuatrePropositions().indice());
        assertEquals(Optional.of("Un indice"), aQuatrePropositions().repondre("b").indice());
    }

    @Test
    void uneReponseQuiNeComptePasNeChangeRien() {
        var apresUneErreur = aQuatrePropositions().repondre("b");
        assertSame(apresUneErreur, apresUneErreur.repondre("b"));
        assertSame(apresUneErreur, apresUneErreur.repondre("hors des propositions"));
        var trouvee = apresUneErreur.repondre("a");
        assertSame(trouvee, trouvee.repondre("c"));
    }

    @Test
    void lePremierCoupSeDistingueDUneReussiteApresErreur() {
        var premierCoup = aQuatrePropositions().repondre("a");
        assertEquals(TROUVEE, premierCoup.etat());
        assertTrue(premierCoup.trouveeDuPremierCoup());
        var secondCoup = aQuatrePropositions().repondre("b").repondre("a");
        assertEquals(TROUVEE, secondCoup.etat());
        assertFalse(secondCoup.trouveeDuPremierCoup());
    }

    @Test
    void uneQuestionInjouableEstRefusee() {
        assertThrows(IllegalArgumentException.class, () -> question(null, "a", List.of("a")));
        assertThrows(IllegalArgumentException.class, () -> question(null, "a", List.of("a", "b", "b")));
        assertThrows(IllegalArgumentException.class, () -> question(null, "z", List.of("a", "b")));
        assertThrows(IllegalArgumentException.class, () -> question("absente", "a", List.of("a", "b")));
        assertThrows(IllegalArgumentException.class,
                () -> new Tableau(List.of("A", "B"), List.of(List.of("seule"))));
    }
}
