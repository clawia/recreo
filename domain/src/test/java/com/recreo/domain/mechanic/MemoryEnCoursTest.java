package com.recreo.domain.mechanic;

import static com.recreo.domain.mechanic.PlateauMemoryTest.paire;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import org.junit.jupiter.api.Test;

/** Chaque ligne du tableau de MemoryEnCours (ADR-0008). Cartes dans l'ordre : a 1 b 2 c 3. */
class MemoryEnCoursTest {

    static final MemoryEnCours DEPART = MemoryEnCours
            .nouveau(PlateauMemory.de("plateau-0", List.of(paire("a", "1"), paire("b", "2"), paire("c", "3"))));

    private static MemoryEnCours jouer(MemoryEnCours memory, int... cartes) {
        for (int carte : cartes) {
            memory = memory.retourner(carte);
        }
        return memory;
    }

    /** Des essais sans paire d'affilée, en alternant quatre cartes. */
    private static MemoryEnCours manquer(int essais) {
        var memory = DEPART;
        for (int i = 0; i < essais; i++) {
            memory = i % 2 == 0 ? jouer(memory, 0, 2) : jouer(memory, 1, 3);
        }
        return memory;
    }

    @Test
    void uneCarteCacheeNAPasDeTexte() {
        for (int carte = 0; carte < 6; carte++) {
            assertEquals(Optional.empty(), DEPART.texte(carte));
        }
        var une = DEPART.retourner(2);
        assertEquals(Optional.of("b"), une.texte(2));
        assertEquals(Optional.empty(), une.texte(3));
        assertEquals(OptionalInt.of(2), une.derniere());
    }

    @Test
    void uneCarteDejaRetourneeOuTrouveeOuHorsDuPlateauEstSansEffet() {
        var une = DEPART.retourner(0);
        assertSame(une, une.retourner(0));
        assertSame(une, une.retourner(-1));
        assertSame(une, une.retourner(6));
        var trouvee = une.retourner(1);
        assertSame(trouvee, trouvee.retourner(0));
        var differentes = jouer(DEPART, 0, 2);
        assertSame(differentes, differentes.retourner(0));
        assertSame(differentes, differentes.retourner(2));
    }

    @Test
    void deuxCartesQuiVontEnsembleSontTrouveesEtSeLisentReunies() {
        var memory = jouer(DEPART, 1, 0);
        assertTrue(memory.trouvee(0) && memory.trouvee(1));
        assertEquals(Optional.of("a et 1"), memory.annonce());
        assertEquals(List.of("a et 1"), memory.lectures());
        var suite = memory.retourner(2);
        assertEquals(Optional.empty(), suite.annonce());
        assertEquals(List.of("a et 1"), suite.lectures());
    }

    /** M3b : les deux restent visibles jusqu'à l'appui suivant, qui retourne aussi la carte touchée. */
    @Test
    void deuxCartesDifferentesRestentJusquALAppuiSuivant() {
        var memory = jouer(DEPART, 0, 2);
        assertTrue(memory.deuxDifferentes());
        assertTrue(memory.retournee(0) && memory.retournee(2));
        var suite = memory.retourner(4);
        assertFalse(suite.retournee(0) || suite.retournee(2));
        assertTrue(suite.retournee(4));
        assertFalse(suite.deuxDifferentes());
    }

    @Test
    void lAideNEstProposeeQuAPartirDeSixEssaisSansPaire() {
        var cinq = manquer(5);
        assertFalse(cinq.aideProposee());
        assertSame(cinq, cinq.montrerUnePaire());
        assertTrue(manquer(6).aideProposee());
        assertTrue(manquer(7).aideProposee());
    }

    @Test
    void unePaireTrouveeRemetLeCompteAZero() {
        var memory = jouer(manquer(5), 4, 5);
        assertFalse(jouer(memory, 0, 2).aideProposee());
    }

    /** M3l : la paire montrée reste trouvée, sans carte retournée, et le compte repart. */
    @Test
    void lAideTrouveLaPremierePaireRestante() {
        var memory = manquer(6).montrerUnePaire();
        assertTrue(memory.trouvee(0) && memory.trouvee(1));
        assertFalse(memory.retournee(2) || memory.retournee(3));
        assertFalse(memory.aideProposee());
        assertEquals(OptionalInt.empty(), memory.derniere());
        assertEquals(Optional.of("a et 1"), memory.annonce());
    }

    /** M3e : les cartes 3 et 7 se trouvent dans n'importe quel ordre, et les deux lectures sont dites. */
    @Test
    void desPairesInverseesSeLisentChacuneUneFois() {
        var plateau = PlateauMemory.de("plateau-0", List.of(paire("3", "7"), paire("7", "3")));
        var memory = jouer(MemoryEnCours.nouveau(plateau), 0, 2, 3, 1);
        assertTrue(memory.toutTrouve());
        assertEquals(List.of("3 et 7", "7 et 3"), memory.lectures());
    }

    @Test
    void toutEstTrouveQuandIlNeRestePlusDeCarte() {
        var memory = jouer(DEPART, 0, 1, 2, 3);
        assertFalse(memory.toutTrouve());
        assertTrue(jouer(memory, 4, 5).toutTrouve());
    }
}
