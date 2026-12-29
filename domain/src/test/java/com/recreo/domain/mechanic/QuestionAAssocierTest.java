package com.recreo.domain.mechanic;

import static com.recreo.domain.mechanic.QuestionAAssocier.Forme.CLASSER;
import static com.recreo.domain.mechanic.QuestionAAssocier.Forme.RELIER;
import static com.recreo.domain.mechanic.QuestionEnCours.Etat.A_REPONDRE;
import static com.recreo.domain.mechanic.QuestionEnCours.Etat.REVELEE;
import static com.recreo.domain.mechanic.QuestionEnCours.Etat.TROUVEE;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.recreo.domain.mechanic.QuestionAAssocier.Element;
import com.recreo.domain.mechanic.QuestionAAssocier.Forme;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class QuestionAAssocierTest {

    static QuestionAAssocier plateau(Forme forme, List<Element> elements, List<String> cibles,
            List<Integer> solution) {
        return new QuestionAAssocier("plateau-0", forme, List.of(), Optional.empty(), elements, cibles, solution,
                Optional.of("Un indice"), Optional.of("Une explication"));
    }

    static List<Element> mots(String... mots) {
        return Arrays.stream(mots).map(Element::ecrit).toList();
    }

    /** Quatre éléments, quatre catégories : solution "0 1 2 3". */
    static QuestionAAssocier aQuatreCibles() {
        return plateau(CLASSER, mots("a", "b", "c", "d"), List.of("A", "B", "C", "D"), List.of(0, 1, 2, 3));
    }

    @Test
    void unElementJusteEstAcquisEtLesCiblesEssayeesSontRefusees() {
        var plateau = aQuatreCibles();
        var erreurs = List.of("0 2 3 1", "0 3 1 2");
        assertEquals(Set.of(0), plateau.acquis(erreurs));
        assertEquals(Set.of(), plateau.ciblesRefusees(0, erreurs));
        assertEquals(Set.of(2, 3), plateau.ciblesRefusees(1, erreurs));
        assertEquals(Set.of(3, 1), plateau.ciblesRefusees(2, erreurs));
    }

    @Test
    void unEnvoiNonRecevableNeChangeRien() {
        var apres = QuestionEnCours.nouvelle(aQuatreCibles()).repondre("0 2 3 1");
        // Acquis déplacé, cible refusée, rang hors bornes, élément manquant, texte quelconque.
        for (var reponse : List.of("1 0 2 3", "0 2 1 3", "0 1 2 4", "0 1 2", "0 1 2 3 0", "", "a b c d")) {
            assertSame(apres, apres.repondre(reponse), reponse);
        }
    }

    @Test
    void laTroisiemeErreurReveleDesQuatreCibles() {
        var question = QuestionEnCours.nouvelle(aQuatreCibles()).repondre("1 2 3 0").repondre("2 3 0 1");
        assertEquals(A_REPONDRE, question.etat());
        assertEquals(Optional.of("Un indice"), question.indice());
        assertEquals(REVELEE, question.repondre("3 0 1 2").etat());
    }

    /** P0503 : une erreur avec 2 cibles, deux avec 3, puis seule la réponse juste est recevable. */
    @ParameterizedTest
    @ValueSource(ints = {2, 3})
    void avecDeuxOuTroisCiblesLePlateauNeSeReveleJamais(int cibles) {
        var noms = List.of("A", "B", "C").subList(0, cibles);
        var plateau = plateau(CLASSER, mots("a", "b", "c"), noms,
                IntStream.range(0, 3).mapToObj(i -> i % cibles).toList());
        var question = QuestionEnCours.nouvelle(plateau);
        for (int pas = 1; pas < cibles; pas++) {
            int decalage = pas;
            question = question.repondre(String.join(" ", plateau.solution().stream()
                    .map(rang -> String.valueOf((rang + decalage) % cibles)).toList()));
            assertEquals(pas, question.erreurs().size());
            assertEquals(A_REPONDRE, question.etat());
        }
        for (int element = 0; element < 3; element++) {
            assertEquals(cibles - 1, plateau.ciblesRefusees(element, question.erreurs()).size());
        }
        assertEquals(TROUVEE, question.repondre(plateau.bonneReponse()).etat());
    }

    @Test
    void aRelierDeuxElementsNePartagentPasUneCible() {
        var plateau = plateau(RELIER, mots("a", "b"), List.of("A", "B", "C"), List.of(0, 1));
        assertFalse(plateau.recevable("2 2", List.of()));
        assertTrue(plateau.recevable("2 0", List.of()));
    }

    @Test
    void leMelangeGardeLaSolutionEtNeBougePasLesCategories() {
        var classer = plateau(CLASSER, mots("a", "b", "c"), List.of("A", "B"), List.of(0, 1, 0));
        var relier = plateau(RELIER, mots("a", "b", "c"), List.of("A", "B", "C", "D"), List.of(0, 1, 2));
        for (int graine = 0; graine < 20; graine++) {
            for (var depart : List.of(classer, relier)) {
                var melange = depart.melangee(new Random(graine));
                for (int i = 0; i < 3; i++) {
                    int avant = depart.elements().indexOf(melange.elements().get(i));
                    assertEquals(depart.cibles().get(depart.solution().get(avant)),
                            melange.cibles().get(melange.solution().get(i)));
                }
            }
            assertEquals(classer.cibles(), classer.melangee(new Random(graine)).cibles());
        }
    }

    @Test
    void unPlateauInjouableEstRefuse() {
        var deux = List.of("A", "B");
        refuse(CLASSER, mots("a", "a"), deux, List.of(0, 1), "identiques");
        refuse(CLASSER, mots("a", "b"), List.of("A", "A"), List.of(0, 1), "cibles sont identiques");
        refuse(CLASSER, mots("a", "b"), deux, List.of(0, 0), "catégorie est vide");
        refuse(RELIER, mots("a", "b"), deux, List.of(0, 1), "en trop");
        refuse(RELIER, mots("a", "b"), List.of("A", "B", "C"), List.of(0, 0), "en trop");
        refuse(CLASSER, mots("a", "x".repeat(61)), deux, List.of(0, 1), "60 caractères");
        refuse(CLASSER, mots("a", "b", "c", "d", "e", "f", "x".repeat(21)), deux,
                List.of(0, 1, 0, 1, 0, 1, 0), "6 éléments au plus");
        plateau(CLASSER, mots("a", "b", "c", "d", "e", "x".repeat(60)), deux, List.of(0, 1, 0, 1, 0, 1));
        plateau(CLASSER, mots("a", "b", "c", "d", "e", "f", "x".repeat(20)), deux, List.of(0, 1, 0, 1, 0, 1, 0));
    }

    @Test
    void uneImageQuiNommeSaCibleEstRefusee() {
        var parIdentifiant = List.of(Element.dessine(new Illustration("un-chat", "Un animal.")), Element.ecrit("b"));
        var parTexte = List.of(Element.dessine(new Illustration("dessin-a", "Un Chat.")), Element.ecrit("b"));
        var cibles = List.of("chat", "table");
        refuse(CLASSER, parIdentifiant, cibles, List.of(0, 1), "nomme sa cible");
        refuse(CLASSER, parTexte, cibles, List.of(0, 1), "nomme sa cible");
        // Le nom d'une autre cible est permis.
        plateau(CLASSER, parTexte, cibles, List.of(1, 0));
    }

    private static void refuse(Forme forme, List<Element> elements, List<String> cibles, List<Integer> solution,
            String message) {
        var erreur = assertThrows(IllegalArgumentException.class,
                () -> plateau(forme, elements, cibles, solution));
        assertTrue(erreur.getMessage().contains(message), erreur::getMessage);
    }
}
