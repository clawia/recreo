package com.recreo.domain.mechanic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class QuestionAOrdonnerTest {

    /** M5d. */
    @ParameterizedTest
    @ValueSource(strings = {"", "le"})
    void leDepartNestJamaisLordreJuste(String enTrop) {
        var question = QuestionAOrdonner.phrase("plateau-0", List.of("Le", "chat", "dort"),
                enTrop.isEmpty() ? List.of() : List.of(enTrop), Optional.empty(), Optional.empty());
        var hasard = new Random(1);
        for (int tirage = 0; tirage < 1000; tirage++) {
            var suite = question.melangee(hasard).suite();
            var aPlacer = suite.tuiles().stream().filter(suite.attendue()::contains).toList();
            assertFalse(aPlacer.equals(suite.attendue()), suite.tuiles().toString());
            assertEquals(question.suite().tuiles().stream().sorted().toList(), suite.tuiles().stream().sorted().toList());
        }
    }
}
