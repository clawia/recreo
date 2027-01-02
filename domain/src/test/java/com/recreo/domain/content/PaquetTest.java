package com.recreo.domain.content;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.recreo.domain.mechanic.Illustration;
import com.recreo.domain.mechanic.Question;
import com.recreo.domain.mechanic.QuestionADesignation;
import com.recreo.domain.mechanic.QuestionADesignation.Cadre;
import com.recreo.domain.mechanic.QuestionADesignation.Zone;
import com.recreo.domain.mechanic.QuestionASaisir;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

/** Les mécaniques qu'un niveau n'ouvre pas. */
class PaquetTest {

    static Stream<Question> fermeesApresLeCp() {
        return Stream.of(
                saisie("mot"),
                new QuestionADesignation("d", "Énoncé", new Illustration("plan", "Un dessin."),
                        List.of(new Zone("a", "place un", new Cadre(0, 0, 40, 40)),
                                new Zone("b", "place deux", new Cadre(60, 0, 40, 40)),
                                new Zone("c", "place trois", new Cadre(0, 60, 40, 40))),
                        "a", Optional.of("i")));
    }

    @ParameterizedTest
    @MethodSource("fermeesApresLeCp")
    void laSaisieEtLaDesignationSontRefuseesApresLeCp(Question question) {
        assertDoesNotThrow(() -> paquet(Niveau.CP, question));
        for (var niveau : List.of(Niveau.CM1, Niveau.CM2)) {
            var erreur = assertThrows(IllegalArgumentException.class, () -> paquet(niveau, question));
            assertTrue(erreur.getMessage().contains("au " + niveau), erreur.getMessage());
        }
    }

    /** P1681 : au CM1, une réponse en chiffres et elle seule. */
    @Test
    void laSaisieDUnNombreEstOuverteAuCm1EtPasAuCm2() {
        assertDoesNotThrow(() -> paquet(Niveau.CM1, saisie("250")));
        assertThrows(IllegalArgumentException.class, () -> paquet(Niveau.CM1, saisie("250"), saisie("mot")));
        assertThrows(IllegalArgumentException.class, () -> paquet(Niveau.CM2, saisie("250")));
    }

    private static QuestionASaisir saisie(String reference) {
        return new QuestionASaisir("s", "Énoncé", reference, List.of(), Optional.of("i"), Optional.empty(),
                Optional.empty());
    }

    private static Paquet paquet(Niveau niveau, Question... questions) {
        return new Paquet("p", new Descripteur("m", niveau, "d", "c"), List.of(), new ItemsEcrits(List.of(questions)));
    }
}
