package com.recreo.domain.mechanic;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class DispositionTest {

    static Stream<Arguments> paquets() {
        return Stream.of(
                Arguments.of(Disposition.ROULEAUX_EN_LIGNE, List.of(question(false, "7", "1000"))),
                Arguments.of(Disposition.ROULEAUX_EN_COLONNE, List.of(question(false, "7", "10000"))),
                Arguments.of(Disposition.ROULEAUX_EN_COLONNE, List.of(question(false, "a", "douze lettre"))),
                Arguments.of(Disposition.CARTE, List.of(question(false, "a", "treize lettres"))),
                Arguments.of(Disposition.CARTE, List.of(question(false, "1", "2"), question(false, "1", "une phrase longue"))),
                Arguments.of(Disposition.CARTE, List.of(question(true, "oeuvre-a", "oeuvre-b"))),
                Arguments.of(Disposition.ROULEAUX_EN_LIGNE,
                        List.of(question(false, "1", "2"), question(true, "oeuvre-a", "oeuvre-b"))),
                Arguments.of(Disposition.ROULEAUX_EN_LIGNE, List.of(lue("fin", "milieu"))),
                Arguments.of(Disposition.ROULEAUX_EN_COLONNE, List.of(lue("fin", "milieux"))),
                Arguments.of(Disposition.ROULEAUX_EN_COLONNE,
                        List.of(lue("fin", "milieu"), question(false, "fin", "début"))));
    }

    @ParameterizedTest
    @MethodSource("paquets")
    void laPlusLonguePropositionDuPaquetChoisit(Disposition attendue, List<Question> paquet) {
        assertEquals(attendue, Disposition.de(paquet));
    }

    private static Question question(boolean images, String juste, String faux) {
        return question(images, juste, faux, Optional.empty());
    }

    private static Question lue(String juste, String faux) {
        return question(false, juste, faux, Optional.of("Texte lu."));
    }

    private static Question question(boolean images, String juste, String faux, Optional<String> aVoixHaute) {
        var propositions = List.of(juste, faux);
        var dessins = images ? propositions.stream().map(id -> new Illustration(id, "")).toList()
                : List.<Illustration>of();
        return new QuestionAChoix("q", "Énoncé", propositions, dessins, juste, Optional.empty(),
                Optional.empty(), aVoixHaute, Optional.empty(), Optional.empty(), Optional.empty(),
                Optional.empty());
    }
}
