package com.recreo.domain.mechanic;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;

/** Les comparaisons de mots des contenus : accents et majuscules sont ignorés (ADR-0016). */
public final class Mots {

    private Mots() {
    }

    public static String simplifier(String texte) {
        return Normalizer.normalize(texte, Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase(Locale.FRENCH);
    }

    /** Vrai si {@code mot}, qui peut en compter plusieurs, est écrit en mots entiers dans {@code texte}. */
    public static boolean contient(String texte, String mot) {
        return (" " + enMots(texte) + " ").contains(" " + enMots(mot) + " ");
    }

    private static String enMots(String texte) {
        return String.join(" ", List.of(simplifier(texte).split("[^\\p{L}\\p{N}]+"))).strip();
    }
}
