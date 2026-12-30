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
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.junit.jupiter.api.Test;

class SuiteTest {

    /** Le mot « chat » avec les tuiles t, d, ch, a : "2 3 0". */
    private static final Suite CHAT = new Suite(List.of("t", "d", "ch", "a"), List.of("ch", "a", "t"));

    private static QuestionEnCours puzzle(List<String> tuiles, List<String> enTrop) {
        return QuestionEnCours.nouvelle(QuestionAComposer.ecrite("plateau-0", Optional.empty(), Optional.empty(),
                Optional.empty(), tuiles, enTrop, Optional.of("Un indice"), Optional.empty()));
    }

    @Test
    void uneReponseDonneLaTuileDeChaquePlace() {
        assertTrue(CHAT.juste("2 3 0"));
        assertFalse(CHAT.juste("0 3 2"));
        assertEquals("2 3 0", CHAT.bonneReponse());
    }

    @Test
    void unePlaceJusteEstAcquiseEtLesPlacesEssayeesSontRefusees() {
        var erreurs = List.of("2 1 3", "2 0 1");
        assertEquals(Set.of(0), CHAT.acquises(erreurs));
        assertEquals(Set.of(), CHAT.refusees(2, erreurs));
        assertEquals(Set.of(2), CHAT.refusees(3, erreurs));
        assertEquals(Set.of(1, 2), CHAT.refusees(1, erreurs));
        assertEquals(Set.of(1), CHAT.refusees(0, erreurs));
    }

    @Test
    void unEnvoiNonRecevableNeChangeRien() {
        var apres = puzzle(List.of("ch", "a", "t"), List.of("d")).repondre("0 2 3");
        assertEquals(1, apres.erreurs().size());
        // Acquise déplacée, place refusée, rang hors bornes, tuile répétée, place manquante, texte quelconque.
        for (var reponse : List.of("1 0 2", "0 2 1", "0 1 4", "0 1 1", "0 1", "0 1 2 3", "", "a b c")) {
            assertSame(apres, apres.repondre(reponse), reponse);
        }
    }

    @Test
    void deuxTuilesDeMemeTexteSechangent() {
        var suite = new Suite(List.of("pa", "pa"), List.of("pa", "pa"));
        assertTrue(suite.juste("0 1"));
        assertTrue(suite.juste("1 0"));
        var avecDoublon = new Suite(List.of("a", "b", "a"), List.of("a", "a", "b"));
        assertEquals("0 2 1", avecDoublon.bonneReponse());
        var erreurs = List.of("1 0 2");
        assertEquals(Set.of(0), avecDoublon.refusees(1, erreurs));
        // Le texte "a" est acquis à la place 1, quelle que soit la tuile.
        assertTrue(avecDoublon.recevable("0 2 1", erreurs));
        assertEquals(Set.of(2), avecDoublon.refusees(2, erreurs));
    }

    @Test
    void uneTuileEnTropDeMemeTexteQuUneTuileAPlacerEstRefusee() {
        assertThrows(IllegalArgumentException.class,
                () -> Suite.ecrite(List.of("le", "chat"), List.of("le")));
        Suite.ecrite(List.of("Le", "chat"), List.of("le"));
    }

    @Test
    void avecDeuxTextesUneSeuleErreurEstPossible() {
        var question = puzzle(List.of("lu", "ne"), List.of()).repondre("1 0");
        assertEquals(1, question.erreurs().size());
        assertSame(question, question.repondre("1 0"));
        assertEquals(TROUVEE, question.repondre("0 1").etat());
    }

    @Test
    void avecTroisTextesDeuxErreursSontPossiblesSansRevelation() {
        var question = puzzle(List.of("ch", "a", "t"), List.of()).repondre("1 2 0").repondre("2 0 1");
        assertEquals(2, question.erreurs().size());
        assertEquals(A_REPONDRE, question.etat());
        assertEquals(TROUVEE, question.repondre("0 1 2").etat());
    }

    @Test
    void laTroisiemeErreurReveleAvecQuatreTextes() {
        var question = puzzle(List.of("é", "c", "o", "le"), List.of()).repondre("1 2 3 0").repondre("2 3 0 1");
        assertEquals(A_REPONDRE, question.etat());
        assertEquals(REVELEE, question.repondre("3 0 1 2").etat());
    }

    /** E8 : la tuile posée par l'enfant reste, et deux places de même texte n'ont pas la même. */
    @Test
    void unePlaceAcquiseGardeLaTuileQueLEnfantYAMise() {
        var suite = new Suite(List.of("Il", "a", "a", "bu"), List.of("Il", "a", "a", "bu"));
        var erreurs = List.of("3 2 0 1", "1 0 2 3");

        // La tuile 2 a été juste aux places 1 et 2 : la place 2 prend l'autre « a ».
        assertEquals(Map.of(1, 2, 2, 1, 3, 3), suite.disposees(erreurs, false));
        assertEquals(Map.of(0, 0, 1, 2, 2, 1, 3, 3), suite.disposees(erreurs, true));
        assertEquals(Map.of(), suite.disposees(List.of(), false));
    }
}
