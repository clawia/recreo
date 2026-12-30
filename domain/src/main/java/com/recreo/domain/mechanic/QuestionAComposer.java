package com.recreo.domain.mechanic;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.random.RandomGenerator;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * Un mot à écrire avec des tuiles.
 *
 * @param definition vide quand une image ou la voix de l'adulte donne le mot
 */
public record QuestionAComposer(
        String id,
        Optional<String> definition,
        Optional<Illustration> illustration,
        Optional<String> texteAVoixHaute,
        Suite suite,
        Optional<String> indice,
        Optional<String> explication) implements QuestionASuite {

    public QuestionAComposer {
        if (suite.tuiles().stream().distinct().count() < 2) {
            throw new IllegalArgumentException("toutes les tuiles sont identiques : " + suite.tuiles());
        }
        // E1 et M4d : le mot n'est écrit nulle part avant la fin du plateau.
        var mot = String.join("", suite.attendue());
        Stream.of(definition, indice, illustration.map(Illustration::texteAlternatif))
                .flatMap(Optional::stream)
                .filter(texte -> ecrit(mot, texte))
                .findFirst()
                .ifPresent(texte -> {
                    throw new IllegalArgumentException("le mot " + mot + " est écrit dans : " + texte);
                });
        if (indice.isPresent() && indice.equals(definition)) {
            throw new IllegalArgumentException("l'indice répète l'énoncé");
        }
    }

    public static QuestionAComposer ecrite(String id, Optional<String> definition,
            Optional<Illustration> illustration, Optional<String> texteAVoixHaute, List<String> tuiles,
            List<String> enTrop, Optional<String> indice, Optional<String> explication) {
        return new QuestionAComposer(id, definition, illustration, texteAVoixHaute, Suite.ecrite(tuiles, enTrop),
                indice, explication);
    }

    /** Le mot à montrer à la fin, d'un seul tenant (M4j). */
    public String mot() {
        return String.join("", suite.attendue());
    }

    /** Vrai si le texte écrit le mot en entier. */
    public boolean motEcritDans(String texte) {
        return ecrit(mot(), texte);
    }

    private static boolean ecrit(String mot, String texte) {
        return Pattern.compile("(?<![\\p{L}\\p{N}])" + Pattern.quote(nu(mot)) + "(?![\\p{L}\\p{N}])")
                .matcher(nu(texte))
                .find();
    }

    @Override
    public String enonce() {
        return definition.orElse("");
    }

    /** G3 : le tirage n'est pas corrigé, un mot de deux tuiles se présenterait toujours à l'envers. */
    @Override
    public QuestionAComposer melangee(RandomGenerator hasard) {
        var tuiles = new ArrayList<>(suite.tuiles());
        Collections.shuffle(tuiles, hasard);
        return new QuestionAComposer(id, definition, illustration, texteAVoixHaute,
                new Suite(tuiles, suite.attendue()), indice, explication);
    }

    /** Sans accents ni majuscules. */
    private static String nu(String texte) {
        return Normalizer.normalize(texte, Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase(Locale.FRENCH);
    }
}
