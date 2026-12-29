package com.recreo.domain.mechanic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.recreo.domain.mechanic.PlateauMemory.Paire;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PlateauMemoryTest {

    static Paire paire(String premiere, String seconde) {
        return new Paire(premiere, seconde, premiere + " et " + seconde);
    }

    /** M3e : avec 3-7 et 7-3, tout 3 va avec tout 7, et le plateau se finit toujours. */
    @Test
    void deuxPairesInverseesSontAcceptees() {
        var plateau = PlateauMemory.de("plateau-0", List.of(paire("3", "7"), paire("7", "3")));
        assertEquals(List.of("3", "7", "7", "3"), plateau.cartes());
        assertTrue(plateau.vontEnsemble(0, 1));
        assertTrue(plateau.vontEnsemble(0, 2));
        assertTrue(plateau.vontEnsemble(1, 3));
        assertFalse(plateau.vontEnsemble(0, 3));
        assertFalse(plateau.vontEnsemble(0, 0));
    }

    /** M3g : prendre b avec c deux fois laisse a et d sans paire. */
    @Test
    void unPlateauQuiPeutResterBloqueEstRefuse() {
        var paires = List.of(paire("a", "b"), paire("b", "c"), paire("c", "d"));
        var erreur = assertThrows(IllegalArgumentException.class, () -> PlateauMemory.de("plateau-0", paires));
        assertTrue(erreur.getMessage().contains("bloqué"), erreur::getMessage);
    }

    @Test
    void unePaireDeCartesIdentiquesOuDUneLectureTropLongueEstRefusee() {
        assertThrows(IllegalArgumentException.class, () -> new Paire("a", "a", "a"));
        assertThrows(IllegalArgumentException.class, () -> new Paire("a", "b", "x".repeat(61)));
        new Paire("a", "b", "x".repeat(60));
    }

    @Test
    void leMelangeGardeLesCartesEtLesPaires() {
        var depart = PlateauMemory.de("plateau-0", List.of(paire("a", "1"), paire("b", "2"), paire("c", "3")));
        var melange = depart.melangee(new Random(1));
        assertEquals(depart.paires(), melange.paires());
        assertEquals(depart.cartes().stream().sorted().toList(), melange.cartes().stream().sorted().toList());
    }
}
