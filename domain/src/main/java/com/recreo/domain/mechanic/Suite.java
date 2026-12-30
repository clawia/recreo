package com.recreo.domain.mechanic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Des tuiles à poser à leur place. Une réponse donne, pour chaque place dans l'ordre, le rang de sa tuile :
 * {@code "2 3 0"}. Tout se juge sur les textes, donc deux tuiles de même texte s'échangent (ADR-0013).
 *
 * @param tuiles les textes des tuiles dans l'ordre d'affichage, celles en trop comprises
 * @param attendue le texte attendu à chaque place
 */
public record Suite(List<String> tuiles, List<String> attendue) {

    public Suite {
        tuiles = List.copyOf(tuiles);
        attendue = List.copyOf(attendue);
        var libres = new ArrayList<>(tuiles);
        if (attendue.isEmpty() || !attendue.stream().allMatch(libres::remove)) {
            throw new IllegalArgumentException("il manque une tuile : " + attendue);
        }
        if (libres.stream().anyMatch(attendue::contains)) {
            throw new IllegalArgumentException("une tuile en trop a le texte d'une tuile à placer : " + libres);
        }
    }

    /** La suite écrite dans l'ordre juste, les tuiles en trop à la fin. */
    static Suite ecrite(List<String> aPlacer, List<String> enTrop) {
        var tuiles = new ArrayList<>(aPlacer);
        tuiles.addAll(enTrop);
        return new Suite(tuiles, aPlacer);
    }

    /** Les places qu'une réponse fausse a données au bon texte : leur tuile y reste (E8). */
    public Set<Integer> acquises(List<String> erreurs) {
        var lues = erreurs.stream().map(erreur -> lire(erreur).orElseThrow()).toList();
        return IntStream.range(0, attendue.size())
                .filter(place -> lues.stream()
                        .anyMatch(rangs -> tuiles.get(rangs.get(place)).equals(attendue.get(place))))
                .boxed()
                .collect(Collectors.toUnmodifiableSet());
    }

    /**
     * La tuile de chaque place acquise, celle que l'enfant y a mise. Deux places n'ont jamais la même.
     *
     * @param finie toutes les places sont alors remplies, avec une tuile du texte attendu
     */
    public Map<Integer, Integer> disposees(List<String> erreurs, boolean finie) {
        var lues = erreurs.stream().map(erreur -> lire(erreur).orElseThrow()).toList();
        var acquises = acquises(erreurs);
        var posees = new LinkedHashMap<Integer, Integer>();
        IntStream.range(0, attendue.size())
                .filter(place -> finie || acquises.contains(place))
                .boxed()
                // Les places acquises d'abord : une autre place ne prend pas leur tuile.
                .sorted(Comparator.comparing((Integer place) -> !acquises.contains(place)))
                .forEach(place -> posees.put(place, Stream
                        .concat(lues.stream().map(rangs -> rangs.get(place)), IntStream.range(0, tuiles.size()).boxed())
                        .filter(rang -> tuiles.get(rang).equals(attendue.get(place)) && !posees.containsValue(rang))
                        .findFirst().orElseThrow()));
        return posees;
    }

    /** Les places où le texte de cette tuile a déjà été mis à tort (G6). */
    public Set<Integer> refusees(int tuile, List<String> erreurs) {
        var texte = tuiles.get(tuile);
        var lues = erreurs.stream().map(erreur -> lire(erreur).orElseThrow()).toList();
        return IntStream.range(0, attendue.size())
                .filter(place -> !attendue.get(place).equals(texte)
                        && lues.stream().anyMatch(rangs -> tuiles.get(rangs.get(place)).equals(texte)))
                .boxed()
                .collect(Collectors.toUnmodifiableSet());
    }

    boolean recevable(String reponse, List<String> erreurs) {
        var lue = lire(reponse);
        if (lue.isEmpty()) {
            return false;
        }
        var rangs = lue.get();
        var acquises = acquises(erreurs);
        return IntStream.range(0, attendue.size()).allMatch(place -> acquises.contains(place)
                ? tuiles.get(rangs.get(place)).equals(attendue.get(place))
                : !refusees(rangs.get(place), erreurs).contains(place));
    }

    boolean juste(String reponse) {
        return lire(reponse)
                .map(rangs -> rangs.stream().map(tuiles::get).toList().equals(attendue))
                .orElse(false);
    }

    /** Au format d'une réponse, avec la première tuile libre du bon texte à chaque place. */
    String bonneReponse() {
        var prises = new ArrayList<Integer>();
        for (var texte : attendue) {
            prises.add(IntStream.range(0, tuiles.size())
                    .filter(rang -> !prises.contains(rang) && tuiles.get(rang).equals(texte))
                    .findFirst().orElseThrow());
        }
        return prises.stream().map(String::valueOf).collect(Collectors.joining(" "));
    }

    /** Vide quand le texte ne donne pas une tuile différente par place. */
    private Optional<List<Integer>> lire(String reponse) {
        if (!reponse.matches("\\d{1,2}( \\d{1,2})*")) {
            return Optional.empty();
        }
        var rangs = Arrays.stream(reponse.split(" ")).map(Integer::valueOf).toList();
        return rangs.size() == attendue.size() && rangs.stream().distinct().count() == rangs.size()
                && rangs.stream().allMatch(rang -> rang < tuiles.size())
                        ? Optional.of(rangs)
                        : Optional.empty();
    }
}
