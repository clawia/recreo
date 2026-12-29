package com.recreo.domain.game;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.recreo.domain.content.Descripteur;
import com.recreo.domain.content.ItemsEcrits;
import com.recreo.domain.content.Jeu;
import com.recreo.domain.content.Niveau;
import com.recreo.domain.content.Paquet;
import com.recreo.domain.mechanic.Mecanique;
import com.recreo.domain.mechanic.PlateauMemory;
import com.recreo.domain.mechanic.PlateauMemory.Paire;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

class PartieMemoryTest {

    private static Jeu jeu() {
        var paires = IntStream.range(0, 4).mapToObj(i -> new Paire("a" + i, "b" + i, "a" + i + " b" + i)).toList();
        var paquet = new Paquet("memory", new Descripteur("m", Niveau.CP, "d", "c"), List.of(),
                new ItemsEcrits(List.of(PlateauMemory.de("plateau-0", paires))));
        return new Jeu("memory", "Memory", "Retrouve.", Optional.empty(), Mecanique.MEMORY, paquet, 1);
    }

    /** La carte qui va avec {@code carte}, trouvée en jouant. */
    private static int compagne(PartieMemory partie, int carte) {
        return IntStream.range(0, partie.memory().nombreDeCartes())
                .filter(autre -> autre != carte && partie.memory().retourner(carte).retourner(autre).trouvee(autre))
                .findFirst().orElseThrow();
    }

    @Test
    void laPartieFinitParContinuerUneFoisToutTrouve() {
        var partie = PartieMemory.nouvelle(jeu(), new Random(1));
        assertSame(partie, partie.continuer());
        assertSame(partie, partie.montrerUnePaire());

        for (int carte = 0; carte < partie.memory().nombreDeCartes(); carte++) {
            if (!partie.memory().trouvee(carte)) {
                int autre = compagne(partie, carte);
                partie = partie.retourner(carte).retourner(autre);
            }
        }
        assertTrue(partie.memory().toutTrouve());
        assertFalse(partie.finie());

        var finie = partie.continuer();
        assertTrue(finie.finie());
        assertSame(finie, finie.continuer());
        assertSame(finie, finie.retourner(0));
    }
}
