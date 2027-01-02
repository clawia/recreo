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
            9 +\u00a0? = 10              | 1       |  | 9 +\u00a0[1] = 10
            224 ÷ 6 =\u00a0?           | 37      |  | 224 ÷ 6 =\u00a0[37]
            305 × 10 =\u00a0?          | 3 050   |  | 305 × 10 =\u00a0[3 050]
            58 = 50 +\u00a0?             | 8       |  | 58 = 50 +\u00a0[8]
            12 - ? = 4                    | 8       |  | 12 - [8] = 4
            12 -\u00a0? = 4              | 8       |  | 12 -\u00a0[8] = 4
            9 + 1 = 10, pourquoi\u00a0?   | car     |  | 9 + 1 = 10, pourquoi\u00a0?
            ? = 3 + 4                     | 7       |  | [7] = 3 + 4
            Combien font 3 + 4 ?          | 7       |  | Combien font 3 + 4 ?
            3 + 4 = 7, vrai ou faux\u00a0? | vrai    |  | 3 + 4 = 7, vrai ou faux\u00a0?
            14, 16, 18,\u00a0?            | 20      |  | 14, 16, 18,\u00a0[20]
            50\u00a0? 20 = 30              | -       |  | 50\u00a0[-] 20 = 30
            5 + 3\u00a0? 4 + 4            | =       |  | 5 + 3\u00a0[=] 4 + 4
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
                    case TROU -> "_" + s.texte() + "_";
                })
                .collect(Collectors.joining());
        assertEquals(attendu.replace("\\u00a0", "\u00a0"), lu);
    }

    /** M6g : le trou est isolé avec la ponctuation qui le touche. */
    @ParameterizedTest
    @CsvSource(delimiter = '|', textBlock = """
            Le chat ___.   | .
            ___, il dort.  | ,
            Elle ___ ici.  |
            Le chat dort.  |
            """)
    void leTrouEstIsole(String enonce, String suite) {
        var segments = Segment.isolerTrou(Segment.decouper(enonce, Optional.empty(), Optional.empty()));
        var trous = segments.stream().filter(s -> s.marque() == Segment.Marque.TROU).toList();
        assertEquals(enonce.contains("___") ? 1 : 0, trous.size());
        assertEquals(enonce, segments.stream()
                .map(s -> s.marque() == Segment.Marque.TROU ? "___" + s.texte() : s.texte())
                .collect(Collectors.joining()));
        if (!trous.isEmpty()) {
            assertEquals(suite == null ? "" : suite, trous.getFirst().texte());
        }
    }
}
