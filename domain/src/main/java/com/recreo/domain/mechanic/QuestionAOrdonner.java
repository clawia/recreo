package com.recreo.domain.mechanic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.random.RandomGenerator;

/**
 * Un plateau à ranger ou une phrase à remettre en ordre.
 *
 * @param debut le sens d'un rangement, écrit à la première place (M5b)
 * @param fin le sens d'un rangement, écrit à la dernière place
 */
public record QuestionAOrdonner(
        String id,
        Type type,
        Optional<String> debut,
        Optional<String> fin,
        Suite suite,
        Optional<String> indice,
        Optional<String> explication) implements QuestionASuite {

    public enum Type { RANGEMENT, PHRASE }

    /** M5j. */
    private static final int LONGUEUR_D_UN_ELEMENT_AU_PLUS = 60;

    public QuestionAOrdonner {
        boolean rangement = type == Type.RANGEMENT;
        if (debut.isPresent() != rangement || fin.isPresent() != rangement) {
            throw new IllegalArgumentException("les deux bouts sont ceux d'un rangement, et il les a");
        }
        for (var element : suite.tuiles()) {
            if (element.length() > LONGUEUR_D_UN_ELEMENT_AU_PLUS) {
                throw new IllegalArgumentException(
                        "un élément dépasse " + LONGUEUR_D_UN_ELEMENT_AU_PLUS + " caractères : " + element);
            }
        }
        long differents = suite.attendue().stream().distinct().count();
        if (differents < 2) {
            throw new IllegalArgumentException("tous les éléments à placer sont identiques : " + suite.attendue());
        }
        if (rangement && differents != suite.attendue().size()) {
            throw new IllegalArgumentException("deux éléments sont identiques : " + suite.attendue());
        }
    }

    public static QuestionAOrdonner rangement(String id, String debut, String fin, List<String> elements,
            Optional<String> indice, Optional<String> explication) {
        return new QuestionAOrdonner(id, Type.RANGEMENT, Optional.of(debut), Optional.of(fin),
                Suite.ecrite(elements, List.of()), indice, explication);
    }

    public static QuestionAOrdonner phrase(String id, List<String> elements, List<String> enTrop,
            Optional<String> indice, Optional<String> explication) {
        return new QuestionAOrdonner(id, Type.PHRASE, Optional.empty(), Optional.empty(),
                Suite.ecrite(elements, enTrop), indice, explication);
    }

    @Override
    public Optional<String> texteAVoixHaute() {
        return Optional.empty();
    }

    /** M5d : le départ n'est jamais l'ordre juste, l'élément en trop écarté. */
    @Override
    public QuestionAOrdonner melangee(RandomGenerator hasard) {
        var tuiles = new ArrayList<>(suite.tuiles());
        Collections.shuffle(tuiles, hasard);
        var aPlacer = tuiles.stream().filter(suite.attendue()::contains).toList();
        if (aPlacer.equals(suite.attendue())) {
            var premier = aPlacer.getFirst();
            tuiles.remove(premier);
            tuiles.add(premier);
        }
        return new QuestionAOrdonner(id, type, debut, fin, new Suite(tuiles, suite.attendue()), indice, explication);
    }
}
