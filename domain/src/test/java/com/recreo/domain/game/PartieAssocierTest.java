package com.recreo.domain.game;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import com.recreo.domain.content.Descripteur;
import com.recreo.domain.content.ItemsEcrits;
import com.recreo.domain.content.Jeu;
import com.recreo.domain.content.Niveau;
import com.recreo.domain.content.Paquet;
import com.recreo.domain.mechanic.Mecanique;
import com.recreo.domain.mechanic.QuestionAAssocier;
import com.recreo.domain.mechanic.QuestionAAssocier.Element;
import com.recreo.domain.mechanic.QuestionAAssocier.Forme;
import com.recreo.domain.mechanic.QuestionEnCours.Etat;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

/** E1 à E6, E8, E9, E10 et les vies (V1 à V7, V9) sur un plateau, aux deux niveaux. */
class PartieAssocierTest {

    /** Une partie de 3 plateaux à classer dans {@code categories}. */
    private static Partie partie(Niveau niveau, int categories) {
        int elements = niveau == Niveau.CP ? 4 : 6;
        var plateaux = IntStream.range(0, 3)
                .mapToObj(i -> new QuestionAAssocier("plateau-" + i, Forme.CLASSER, List.of(), Optional.empty(),
                        IntStream.range(0, elements).mapToObj(e -> Element.ecrit("e" + e)).toList(),
                        IntStream.range(0, categories).mapToObj(c -> "c" + c).toList(),
                        IntStream.range(0, elements).mapToObj(e -> e % categories).toList(),
                        Optional.of("Un indice."), Optional.empty()))
                .toList();
        var paquet = new Paquet("p", new Descripteur("m", niveau, "d", "c"), List.of(), new ItemsEcrits(plateaux));
        return Partie.nouvelle(new Jeu("j", "J", "Range.", Optional.empty(), Mecanique.ASSOCIER, paquet, 3),
                new Random(1));
    }

    /** Cinq plateaux à relier, 4 paires et une cible en trop : la troisième erreur est possible au CP (M2f). */
    private static Partie aRelier(Niveau niveau) {
        var plateaux = IntStream.range(0, 5)
                .mapToObj(i -> new QuestionAAssocier("plateau-" + i, Forme.RELIER, List.of(), Optional.empty(),
                        IntStream.range(0, 4).mapToObj(e -> Element.ecrit("e" + e)).toList(),
                        IntStream.range(0, 5).mapToObj(c -> "c" + c).toList(), List.of(0, 1, 2, 3),
                        Optional.of("Un indice."), Optional.empty()))
                .toList();
        var paquet = new Paquet("p", new Descripteur("m", niveau, "d", "c"), List.of(), new ItemsEcrits(plateaux));
        return Partie.nouvelle(new Jeu("j", "J", "Relie.", Optional.empty(), Mecanique.ASSOCIER, paquet, 5),
                new Random(1));
    }

    private static QuestionAAssocier plateau(Partie partie) {
        return (QuestionAAssocier) partie.question().question();
    }

    /** La {@code n}-ième réponse où aucun élément n'est à sa place. */
    private static String fausse(Partie partie, int n) {
        var plateau = plateau(partie);
        return plateau.solution().stream()
                .map(rang -> String.valueOf((rang + n) % plateau.cibles().size()))
                .collect(Collectors.joining(" "));
    }

    private static Partie reveler(Partie partie) {
        for (int n = 1; n <= 3; n++) {
            partie = partie.repondre(fausse(partie, n));
        }
        return partie;
    }

    @ParameterizedTest
    @EnumSource(Niveau.class)
    void unPlateauCouteUnCoeurALaTroisiemeErreurEtPasAvant(Niveau niveau) {
        var partie = partie(niveau, niveau == Niveau.CP ? 3 : 4);
        if (niveau == Niveau.CP) {
            // M2a borne le CP à 3 catégories : la troisième erreur y est impossible (P0503).
            var une = partie.repondre(fausse(partie, 1));
            var deux = une.repondre(fausse(une, 2));
            assertEquals(Partie.COEURS_AU_PLUS, deux.coeurs());
            assertEquals(Etat.A_REPONDRE, deux.question().etat());
            assertEquals(Etat.TROUVEE, deux.repondre(plateau(deux).bonneReponse()).question().etat());
            return;
        }
        var une = partie.repondre(fausse(partie, 1));
        assertEquals(Optional.of("Un indice."), une.question().indice());
        var deux = une.repondre(fausse(une, 2));
        assertEquals(Partie.COEURS_AU_PLUS, deux.coeurs());
        var trois = deux.repondre(fausse(deux, 3));
        assertEquals(Etat.REVELEE, trois.question().etat());
        assertEquals(2, trois.coeurs());
        assertEquals(List.of(trois.question().question()), trois.revelees());
    }

    @ParameterizedTest
    @EnumSource(Niveau.class)
    void uneValidationIncompleteOuRepeteeNeCouteRien(Niveau niveau) {
        var partie = partie(niveau, 3);
        assertSame(partie, partie.repondre("0 1"));
        var une = partie.repondre(fausse(partie, 1));
        assertSame(une, une.repondre(fausse(une, 1)));
    }

    /** E8 : un élément juste ne bouge plus, un envoi qui le déplace est sans effet. */
    @Test
    void unElementBienPlaceResteEnPlace() {
        var partie = partie(Niveau.CM1, 4);
        var rangs = new ArrayList<>(plateau(partie).solution());
        rangs.set(0, (rangs.get(0) + 1) % 4);
        var une = partie.repondre(rangs.stream().map(String::valueOf).collect(Collectors.joining(" ")));

        assertEquals(5, plateau(une).acquis(une.question().erreurs()).size());
        assertSame(une, une.repondre(fausse(une, 2)));
    }

    /** V3 : au CP, un plateau réussi du premier coup rend un cœur. */
    @Test
    void auCpUnPlateauDuPremierCoupNeDepassePasTroisCoeurs() {
        var partie = partie(Niveau.CP, 2);
        var trouve = partie.repondre(plateau(partie).bonneReponse());

        assertEquals(Partie.COEURS_AU_PLUS, trouve.coeurs());
        assertEquals(1, trouve.trouveesDuPremierCoup());
    }

    /** V3 sur un plateau : au CP seulement, un plateau réussi du premier coup rend le cœur perdu. */
    @ParameterizedTest
    @EnumSource(Niveau.class)
    void unCoeurPerduSurUnPlateauNeRevientQuAuCp(Niveau niveau) {
        var partie = reveler(aRelier(niveau)).continuer();
        assertEquals(2, partie.coeurs());

        var trouve = partie.repondre(plateau(partie).bonneReponse());

        assertEquals(niveau == Niveau.CP ? 3 : 2, trouve.coeurs());
    }

    /** V4 sur un plateau : à 0 cœur, la partie continue au CP et s'arrête au CM1. */
    @ParameterizedTest
    @EnumSource(Niveau.class)
    void aZeroCoeurSeulLeCpContinue(Niveau niveau) {
        var partie = aRelier(niveau);
        for (int i = 0; i < 3; i++) {
            partie = reveler(partie).continuer();
        }
        assertEquals(0, partie.coeurs());
        assertEquals(niveau == Niveau.CM1, partie.finie());
    }

    @Test
    void auCm1LaPartieSArreteSansCoeur() {
        var partie = partie(Niveau.CM1, 4);
        for (int i = 0; i < 3; i++) {
            partie = reveler(partie);
            assertEquals(2 - i, partie.coeurs());
            partie = partie.continuer();
        }
        assertEquals(true, partie.finie());
        assertEquals(3, partie.jouees());
        assertEquals(3, partie.revelees().size());
    }
}
