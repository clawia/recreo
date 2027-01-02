package com.recreo.domain.mechanic;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.regex.Pattern;

/** Un morceau d'énoncé et la façon de le mettre en évidence. */
public record Segment(String texte, Marque marque) {

    /** TROU : l'emplacement du mot à trouver. Son texte est ce qui le suit sans espace, à ne pas en séparer. */
    public enum Marque { AUCUNE, DESIGNEE, REPONSE, TROU }

    private static final Pattern TROU = Pattern.compile("___");

    private static final Pattern TROU_ET_SUITE = Pattern.compile("___([^ \u00a0]*)");

    /**
     * Un "?" isolé par des espaces ou par les bords du texte, ou précédé d'un signe d'opération et d'une espace,
     * même insécable. Ailleurs, après une espace insécable, c'est de la ponctuation.
     */
    private static final Pattern INCONNUE =
            Pattern.compile("(?:(?<![^ ])|(?<=[=+\\-×÷][ \u00a0]))[?](?![^ ])");

    /** Un "?" qui termine une suite, après une virgule, ou qui tient la place d'un signe entre deux nombres. */
    private static final Pattern MANQUANT =
            Pattern.compile("(?<=,[ \u00a0])[?](?![^ ])|(?<=\\d[ \u00a0])[?](?=[ \u00a0]\\d)");

    private record Passage(int debut, int fin, String texte, Marque marque) {
    }

    /**
     * L'énoncé découpé : le mot désigné et, quand {@code reponse} est donnée, la réponse à la place de "___", ou du
     * "?" d'une égalité, d'une suite ou d'un signe à trouver.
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

    /** M6g : le "___" encore vide devient un emplacement. Sans "___", les segments sont rendus tels quels. */
    public static List<Segment> isolerTrou(List<Segment> segments) {
        var isoles = new ArrayList<Segment>();
        for (var segment : segments) {
            var trou = TROU_ET_SUITE.matcher(segment.texte);
            if (segment.marque != Marque.AUCUNE || !trou.find()) {
                isoles.add(segment);
                continue;
            }
            if (trou.start() > 0) {
                isoles.add(new Segment(segment.texte.substring(0, trou.start()), Marque.AUCUNE));
            }
            isoles.add(new Segment(trou.group(1), Marque.TROU));
            if (trou.end() < segment.texte.length()) {
                isoles.add(new Segment(segment.texte.substring(trou.end()), Marque.AUCUNE));
            }
        }
        return isoles;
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
        var inconnue = MANQUANT.matcher(enonce);
        if (!inconnue.find()) {
            inconnue = INCONNUE.matcher(enonce);
            if (!enonce.contains("=") || !inconnue.find()) {
                return Optional.empty();
            }
        }
        return Optional.of(new Passage(inconnue.start(), inconnue.end(), reponse, Marque.REPONSE));
    }
}
