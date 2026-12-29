package com.recreo.domain.mechanic;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.regex.Pattern;

/** Un morceau d'énoncé et la façon de le mettre en évidence. */
public record Segment(String texte, Marque marque) {

    public enum Marque { AUCUNE, DESIGNEE, REPONSE }

    private static final Pattern TROU = Pattern.compile("___");

    /**
     * Un "?" isolé par des espaces ou par les bords du texte, ou précédé d'un signe d'opération et d'une espace,
     * même insécable. Ailleurs, après une espace insécable, c'est de la ponctuation.
     */
    private static final Pattern INCONNUE =
            Pattern.compile("(?:(?<![^ ])|(?<=[=+\\-×÷][ \u00a0]))[?](?![^ ])");

    private record Passage(int debut, int fin, String texte, Marque marque) {
    }

    /**
     * L'énoncé découpé : le mot désigné et, quand {@code reponse} est donnée, la réponse à la place de "___", ou du
     * "?" d'une égalité.
     */
    static List<Segment> decouper(String enonce, Optional<String> partDesignee, Optional<String> reponse) {
        var passages = new ArrayList<Passage>();
        reponse.flatMap(mot -> place(enonce, mot)).ifPresent(passages::add);
        partDesignee.ifPresent(part -> {
            int debut = enonce.indexOf(part);
            int fin = debut + part.length();
            if (debut >= 0 && passages.stream().noneMatch(p -> p.debut < fin && debut < p.fin)) {
                passages.add(new Passage(debut, fin, part, Marque.DESIGNEE));
            }
        });
        passages.sort(Comparator.comparingInt(Passage::debut));

        var segments = new ArrayList<Segment>();
        int lu = 0;
        for (var passage : passages) {
            if (passage.debut > lu) {
                segments.add(new Segment(enonce.substring(lu, passage.debut), Marque.AUCUNE));
            }
            segments.add(new Segment(passage.texte, passage.marque));
            lu = passage.fin;
        }
        if (lu < enonce.length()) {
            segments.add(new Segment(enonce.substring(lu), Marque.AUCUNE));
        }
        return segments;
    }

    private static Optional<Passage> place(String enonce, String reponse) {
        var trou = TROU.matcher(enonce);
        if (trou.find()) {
            var avant = enonce.substring(0, trou.start()).replace('\u00a0', ' ').strip();
            boolean debutDePhrase = avant.isEmpty() || ".!?".indexOf(avant.charAt(avant.length() - 1)) >= 0;
            var mot = debutDePhrase
                    ? reponse.substring(0, 1).toUpperCase(Locale.FRENCH) + reponse.substring(1)
                    : reponse;
            return Optional.of(new Passage(trou.start(), trou.end(), mot, Marque.REPONSE));
        }
        var inconnue = INCONNUE.matcher(enonce);
        if (enonce.contains("=") && inconnue.find()) {
            return Optional.of(new Passage(inconnue.start(), inconnue.end(), reponse, Marque.REPONSE));
        }
        return Optional.empty();
    }
}
