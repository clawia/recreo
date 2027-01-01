package com.recreo.domain.game;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.recreo.domain.content.Descripteur;
import com.recreo.domain.content.ItemsEcrits;
import com.recreo.domain.content.Jeu;
import com.recreo.domain.content.Niveau;
import com.recreo.domain.content.Paquet;
import com.recreo.domain.mechanic.Mecanique;
import com.recreo.domain.mechanic.Question;
import com.recreo.domain.mechanic.QuestionAChoix;
import com.recreo.domain.mechanic.QuestionEnCours.Etat;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;

/** V1 à V7, V9, E3 et E9, avec des paquets fictifs. */
class PartieTest {

    static Partie partie(Niveau niveau, int questions, int propositions, int manches) {
        var choix = List.of("juste", "faux-a", "faux-b").subList(0, propositions);
        var items = IntStream.range(0, questions).<Question>mapToObj(i -> new QuestionAChoix("item-" + i,
                "Question " + i, choix, List.of(), "juste", Optional.of("Un indice"), Optional.empty(),
                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty())).toList();
        var paquet = new Paquet("fictif", new Descripteur("m", niveau, "d", "c"), List.of(), new ItemsEcrits(items));
        var jeu = new Jeu("fictif", "Titre", "Consigne", Optional.empty(), Mecanique.CHOIX, paquet, manches);
        return Partie.nouvelle(jeu, new Random(1));
    }

    static Partie partie(Niveau niveau) {
        return partie(niveau, 10, 3, 10);
    }

    static Partie reveler(Partie partie) {
        return partie.repondre("faux-a").repondre("faux-b");
    }

    @ParameterizedTest
    @EnumSource
    void troisCoeursAuDepart(Niveau niveau) {
        assertEquals(3, partie(niveau).coeurs());
    }

    @ParameterizedTest
    @EnumSource
    void leCoeurNEstPerduQuALaRevelationEtUneSeuleFois(Niveau niveau) {
        var uneErreur = partie(niveau).repondre("faux-a");
        assertEquals(3, uneErreur.coeurs());
        var revelee = uneErreur.repondre("faux-b");
        assertEquals(2, revelee.coeurs());
        assertSame(revelee, revelee.repondre("faux-a"));
        assertSame(revelee, revelee.repondre("juste"));
    }

    @ParameterizedTest
    @CsvSource({"CP, 3", "CM1, 2", "CM2, 2"})
    void unePremiereReponseJusteRendUnCoeurAuCpSeulement(Niveau niveau, int attendus) {
        var entamee = reveler(partie(niveau)).continuer();
        assertEquals(attendus, entamee.repondre("juste").coeurs());
    }

    @ParameterizedTest
    @EnumSource
    void uneReussiteApresErreurNeRendRien(Niveau niveau) {
        var entamee = reveler(partie(niveau)).continuer();
        assertEquals(2, entamee.repondre("faux-a").repondre("juste").coeurs());
    }

    @Test
    void lesCoeursNeDepassentPasTrois() {
        assertEquals(3, partie(Niveau.CP).repondre("juste").coeurs());
    }

    @Test
    void auCpLaPartieContinueSansCoeur() {
        var partie = partie(Niveau.CP);
        for (int i = 0; i < 4; i++) {
            partie = reveler(partie).continuer();
        }
        assertEquals(0, partie.coeurs());
        assertFalse(partie.finie());
        assertEquals(5, partie.numero());
        assertEquals(1, partie.repondre("juste").coeurs());
    }

    @ParameterizedTest
    @EnumSource(names = {"CM1", "CM2"})
    void auCm1EtAuCm2LaPartieSArreteApresLaRevelationQuiOteLeDernierCoeur(Niveau niveau) {
        var partie = partie(niveau);
        partie = reveler(partie).continuer();
        partie = reveler(partie).continuer();
        partie = reveler(partie);
        assertEquals(0, partie.coeurs());
        assertFalse(partie.finie(), "la révélation reste à l'écran");
        var finie = partie.continuer();
        assertTrue(finie.finie());
        assertEquals(3, finie.jouees());
        assertEquals(3, finie.revelees().size());
        assertSame(finie, finie.continuer());
        assertSame(finie, finie.repondre("juste"));
    }

    @ParameterizedTest
    @EnumSource
    void uneReponseQuiNeComptePasNeCouteRien(Niveau niveau) {
        var uneErreur = partie(niveau).repondre("faux-a");
        assertSame(uneErreur, uneErreur.repondre("faux-a"));
        assertSame(uneErreur, uneErreur.repondre(""));
        assertSame(uneErreur, uneErreur.continuer());
    }

    @ParameterizedTest
    @EnumSource
    void avecDeuxPropositionsUneErreurRevele(Niveau niveau) {
        var revelee = partie(niveau, 3, 2, 10).repondre("faux-a");
        assertEquals(Etat.REVELEE, revelee.question().etat());
        assertEquals(2, revelee.coeurs());
        assertEquals(Optional.of("Un indice"), revelee.question().indice());
    }

    @ParameterizedTest
    @EnumSource
    void avecTroisPropositionsDeuxErreursRevelentSansIndice(Niveau niveau) {
        var uneErreur = partie(niveau).repondre("faux-a");
        assertEquals(Etat.A_REPONDRE, uneErreur.question().etat());
        assertEquals(Optional.of("Un indice"), uneErreur.question().indice());
        var revelee = uneErreur.repondre("faux-b");
        assertEquals(Etat.REVELEE, revelee.question().etat());
        assertEquals(Optional.empty(), revelee.question().indice());
    }

    @ParameterizedTest
    @CsvSource({"20, 10, 10", "20, 50, 10", "20, 4, 4", "3, 10, 3"})
    void unePartieCompteDixQuestionsAuPlusSansRepetition(int questions, int manches, int attendu) {
        var partie = partie(Niveau.CP, questions, 3, manches);
        assertEquals(attendu, partie.total());
        var vues = new HashSet<String>();
        while (!partie.finie()) {
            vues.add(partie.question().question().id());
            partie = partie.repondre("juste").continuer();
        }
        assertEquals(attendu, vues.size());
        assertEquals(attendu, partie.jouees());
        assertEquals(attendu, partie.trouveesDuPremierCoup());
    }
}
