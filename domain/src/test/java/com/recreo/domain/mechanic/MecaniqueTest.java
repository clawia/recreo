package com.recreo.domain.mechanic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

class MecaniqueTest {

    @ParameterizedTest
    @EnumSource
    void chaqueMecaniqueDeclareSaFamille(Mecanique mecanique) {
        assertNotNull(mecanique.famille(), mecanique + " n'a pas de famille (DEC-0002)");
    }

    @ParameterizedTest
    @EnumSource
    void chaqueMecaniqueSeRetrouveParSonIdentifiant(Mecanique mecanique) {
        assertEquals(mecanique, Mecanique.de(mecanique.id()));
    }

    @Test
    void laDroiteGradueeEstDeLaFamilleSituer() {
        assertEquals(Famille.SITUER, Mecanique.de("droite-graduee").famille());
    }

    @Test
    void unIdentifiantInconnuEstRefuse() {
        assertThrows(IllegalArgumentException.class, () -> Mecanique.de("inconnue"));
    }
}
