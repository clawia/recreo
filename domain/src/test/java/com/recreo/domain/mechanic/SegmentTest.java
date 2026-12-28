package com.recreo.domain.mechanic;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Optional;
import java.util.stream.Collectors;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/** A7 : où la réponse prend place dans l'énoncé. Elle est notée entre crochets, le mot désigné entre accolades. */
class SegmentTest {

    @ParameterizedTest
    @CsvSource(delimiter = '|', textBlock = """
            ___, elle est en retard       | donc    |  | [Donc], elle est en retard
            Il pleut. ___ je reste.       | alors   |  | Il pleut. [Alors] je reste.
            Elle vient ___ elle peut.     | quand   |  | Elle vient [quand] elle peut.
            3 + 4 = ?                     | 7       |  | 3 + 4 = [7]
            ? = 3 + 4                     | 7       |  | [7] = 3 + 4
            Combien font 3 + 4 ?          | 7       |  | Combien font 3 + 4 ?
            3 + 4 = 7, vrai ou faux\u00a0? | vrai    |  | 3 + 4 = 7, vrai ou faux\u00a0?
            Le chat dort.                 | dort    | chat | Le {chat} dort.
            Le chat ___.                  | dort    | chat | Le {chat} [dort].
            """)
    void laReponseEtLeMotDesigneSontPlaces(String enonce, String reponse, String designe, String attendu) {
        var lu = Segment.decouper(enonce.replace("\\u00a0", "\u00a0"), Optional.ofNullable(designe),
                        Optional.of(reponse))
                .stream()
                .map(s -> switch (s.marque()) {
                    case AUCUNE -> s.texte();
                    case REPONSE -> "[" + s.texte() + "]";
                    case DESIGNEE -> "{" + s.texte() + "}";
                })
                .collect(Collectors.joining());
        assertEquals(attendu.replace("\\u00a0", "\u00a0"), lu);
    }
}
