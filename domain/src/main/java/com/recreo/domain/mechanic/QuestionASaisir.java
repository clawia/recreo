package com.recreo.domain.mechanic;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.random.RandomGenerator;
import java.util.stream.Stream;

/**
 * Une réponse que l'enfant écrit : un mot dicté ou le résultat d'un calcul.
 *
 * @param formesAcceptees les autres écritures justes, en plus de la forme de référence
 */
public record QuestionASaisir(
        String id,
        String enonce,
        String formeDeReference,
        List<String> formesAcceptees,
        Optional<String> indice,
        Optional<String> explication,
        Optional<String> texteAVoixHaute) implements Question {

    public QuestionASaisir {
        formesAcceptees = List.copyOf(formesAcceptees);
        if (Stream.concat(Stream.of(formeDeReference), formesAcceptees.stream())
                .anyMatch(forme -> normaliser(forme).isEmpty())) {
            throw new IllegalArgumentException("une forme acceptée ne peut pas être vide");
        }
    }

    /** M9j : des réponses de référence toutes en chiffres demandent le clavier numérique. */
    public static boolean clavierNumerique(List<? extends Question> paquet) {
        return paquet.stream().allMatch(question -> question.bonneReponse().matches("[0-9]+"));
    }

    /** M9a : majuscules, accents, espaces et point final ne changent pas le verdict. */
    private static String normaliser(String reponse) {
        return Normalizer.normalize(reponse, Normalizer.Form.NFD)
                .replaceAll("[\\p{M}\\p{Z}\\s]", "")
                .toLowerCase(Locale.FRENCH)
                .replaceFirst("[.]$", "");
    }

    @Override
    public String bonneReponse() {
        return formeDeReference;
    }

    public boolean vide(String reponse) {
        return normaliser(reponse).isEmpty();
    }

    /** M9d. */
    @Override
    public boolean recevable(String reponse, List<String> erreurs) {
        var lue = normaliser(reponse);
        return !lue.isEmpty() && erreurs.stream().map(QuestionASaisir::normaliser).noneMatch(lue::equals);
    }

    @Override
    public boolean juste(String reponse) {
        var lue = normaliser(reponse);
        return Stream.concat(Stream.of(formeDeReference), formesAcceptees.stream())
                .anyMatch(forme -> normaliser(forme).equals(lue));
    }

    @Override
    public int erreursAvantRevelation() {
        return ERREURS_AU_PLUS;
    }

    @Override
    public QuestionASaisir melangee(RandomGenerator hasard) {
        return this;
    }

    /** M9n : un calcul se relit en égalité complète. */
    @Override
    public List<Segment> segmentsARevoir() {
        return segments(reponseAPlacer());
    }
}
