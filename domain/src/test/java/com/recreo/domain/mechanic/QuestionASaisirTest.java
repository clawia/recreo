package com.recreo.domain.mechanic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class QuestionASaisirTest {

    static QuestionASaisir question(String reference, String... acceptees) {
        return new QuestionASaisir("item-0", "Un énoncé", reference, List.of(acceptees), Optional.of("Un indice"),
                Optional.empty(), Optional.empty());
    }

    @ParameterizedTest
    @ValueSource(strings = {"vélo", "VELO", "vé lo", "velo.", " Vélo\u00a0. "})
    void lesMajusculesLesAccentsLesEspacesEtLePointFinalNeChangentRien(String reponse) {
        assertTrue(question("vélo").juste(reponse));
    }

    @ParameterizedTest
    @ValueSource(strings = {"7", "07", "sept", "Sept."})
    void lesFormesAccepteesSontJustes(String reponse) {
        assertTrue(question("7", "sept", "07").juste(reponse));
    }

    @ParameterizedTest
    @ValueSource(strings = {"8", "10-3", "il y en a sept", "7,0"})
    void unAutreNombreUneOperationOuUnePhraseSontRefuses(String reponse) {
        assertFalse(question("7", "sept", "07").juste(reponse));
    }

    @Test
    void unChampVideOuUneReponseDejaRefuseeNeComptentPas() {
        var depart = QuestionEnCours.nouvelle(question("vélo"));
        assertSame(depart, depart.repondre(""));
        assertSame(depart, depart.repondre(" . "));
        var apres = depart.repondre("vello");
        assertSame(apres, apres.repondre("VÉL LO."));
        assertEquals(List.of("vello"), apres.erreurs());
    }

    @Test
    void laReponseEstReveleeALaTroisiemeErreur() {
        var question = QuestionEnCours.nouvelle(question("vélo")).repondre("a").repondre("b");
        assertEquals(QuestionEnCours.Etat.A_REPONDRE, question.etat());
        assertEquals(QuestionEnCours.Etat.REVELEE, question.repondre("c").etat());
    }

    @Test
    void leClavierNumeriqueDemandeQueDesChiffres() {
        assertTrue(QuestionASaisir.clavierNumerique(List.of(question("7"), question("10"))));
        assertFalse(QuestionASaisir.clavierNumerique(List.of(question("7"), question("vélo"))));
    }

    @Test
    void uneFormeVideEstRefusee() {
        assertThrows(IllegalArgumentException.class, () -> question("vélo", "."));
    }
}
