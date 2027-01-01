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
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

/** Les mécaniques qu'un niveau n'ouvre pas. */
class PaquetTest {

    static Stream<Question> fermeesAuCm2() {
        return Stream.of(
                new QuestionASaisir("s", "Énoncé", "mot", List.of(), Optional.of("i"), Optional.empty(),
                        Optional.empty()),
                new QuestionADesignation("d", "Énoncé", new Illustration("plan", "Un dessin."),
                        List.of(new Zone("a", "place un", new Cadre(0, 0, 40, 40)),
                                new Zone("b", "place deux", new Cadre(60, 0, 40, 40)),
                                new Zone("c", "place trois", new Cadre(0, 60, 40, 40))),
                        "a", Optional.of("i")));
    }

    @ParameterizedTest
    @MethodSource("fermeesAuCm2")
    void laSaisieEtLaDesignationSontRefuseesAuCm2(Question question) {
        assertDoesNotThrow(() -> paquet(Niveau.CP, question));
        var erreur = assertThrows(IllegalArgumentException.class, () -> paquet(Niveau.CM2, question));
        assertTrue(erreur.getMessage().contains("au CM2"), erreur.getMessage());
    }

    private static Paquet paquet(Niveau niveau, Question question) {
        return new Paquet("p", new Descripteur("m", niveau, "d", "c"), List.of(), new ItemsEcrits(List.of(question)));
    }
}
