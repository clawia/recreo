package com.recreo.domain.mechanic;

import static com.recreo.domain.mechanic.QuestionEnCours.Etat.A_REPONDRE;
import static com.recreo.domain.mechanic.QuestionEnCours.Etat.REVELEE;
import static com.recreo.domain.mechanic.QuestionEnCours.Etat.TROUVEE;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class QuestionASituerTest {

    private static final String PLUS_A_DROITE = "Le nombre à placer est plus à droite.";
    private static final String PLUS_A_GAUCHE = "Le nombre à placer est plus à gauche.";

    private static QuestionASituer droite(String debut, String fin, String pas, String nombre) {
        return new QuestionASituer("item-0", List.of(debut, fin), pas, nombre, Optional.empty());
    }

    @ParameterizedTest
    @CsvSource(delimiter = '|', value = {
        "0 | 1 | 1/4 | 2/4       | 2",
        "0 | 1 | 1/4 | 1/2       | 2",
        "0 | 1 | 0,1 | 0,70      | 7",
        "0 | 1 | 0,1 | 7/10      | 7",
        "1 000 | 2 000 | 100 | 1300 | 3",
    })
    void deuxEcrituresDUneValeurDonnentLaMemeGraduation(String debut, String fin, String pas, String nombre,
            String rang) {
        assertEquals(rang, droite(debut, fin, pas, nombre).bonneReponse());
    }

    @Test
    void seulUnRangDeLaDroiteNonEssayeEstRecevable() {
        var depart = QuestionEnCours.nouvelle(droite("0", "10", "1", "7"));
        for (var reponse : List.of("11", "-1", "07", "", "sept", "7,0")) {
            assertSame(depart, depart.repondre(reponse), reponse);
        }
        var apresUneErreur = depart.repondre("10");
        assertSame(apresUneErreur, apresUneErreur.repondre("10"));
    }

    @Test
    void unRepereEstRecevableEtFaux() {
        var question = QuestionEnCours.nouvelle(droite("0", "10", "1", "7")).repondre("0");
        assertEquals(List.of("0"), question.erreurs());
        assertEquals(A_REPONDRE, question.etat());
    }

    @Test
    void laReponseEstReveleeALaTroisiemeErreur() {
        var question = QuestionEnCours.nouvelle(droite("0", "10", "1", "7")).repondre("1").repondre("2");
        assertEquals(A_REPONDRE, question.etat());
        assertEquals(REVELEE, question.repondre("3").etat());
        assertEquals(TROUVEE, question.repondre("7").etat());
    }

    /** E3 : avec trois graduations, il n'y a que deux erreurs à faire. */
    @Test
    void uneDroiteCourteReveleAvantLaTroisiemeErreur() {
        assertEquals(2, droite("0", "2", "1", "1").erreursAvantRevelation());
    }

    /** M7l. */
    @Test
    void lIndiceSuitLaDerniereErreurSansDonnerDeChiffre() {
        var depart = QuestionEnCours.nouvelle(droite("0", "10", "1", "7"));
        assertEquals(Optional.empty(), depart.indice());
        var aGauche = depart.repondre("2");
        assertEquals(Optional.of(PLUS_A_DROITE), aGauche.indice());
        assertEquals(Optional.of(PLUS_A_GAUCHE), aGauche.repondre("9").indice());
        assertEquals(Optional.empty(), aGauche.repondre("7").indice());
    }

    @Test
    void laReponseNeSEcritPasDansLEnonce() {
        var question = QuestionEnCours.nouvelle(droite("0", "10", "1", "7")).repondre("7");
        assertEquals(Segment.decouper("7", Optional.empty(), Optional.empty()), question.segments());
    }
}
