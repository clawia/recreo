package com.recreo.adapters.content;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;

/** Une correspondance YAML lue sans tolérance : clé inconnue, valeur absente ou mauvais type arrêtent tout. */
final class Champs {

    private final Map<?, ?> valeurs;
    private final String ou;

    Champs(Object brut, String ou) {
        if (!(brut instanceof Map<?, ?> correspondance)) {
            throw new IllegalArgumentException(ou + " : une correspondance clé-valeur est attendue");
        }
        this.valeurs = correspondance;
        this.ou = ou;
    }

    Champs seulement(Set<String> connues) {
        for (Object cle : valeurs.keySet()) {
            if (!(cle instanceof String nom) || !connues.contains(nom)) {
                throw new IllegalArgumentException(ou + " : clé inconnue '" + cle + "'");
            }
        }
        return this;
    }

    boolean contient(String cle) {
        return valeurs.containsKey(cle);
    }

    String texte(String cle) {
        return enTexte(lire(cle, Object.class), ou + "." + cle);
    }

    Optional<String> texteFacultatif(String cle) {
        return contient(cle) ? Optional.of(texte(cle)) : Optional.empty();
    }

    double nombre(String cle) {
        return lire(cle, Number.class).doubleValue();
    }

    int entier(String cle) {
        return lire(cle, Integer.class);
    }

    boolean vraiSiPresent(String cle) {
        return contient(cle) && lire(cle, Boolean.class);
    }

    Champs champs(String cle) {
        return new Champs(lire(cle, Object.class), ou + "." + cle);
    }

    List<String> textes(String cle) {
        return enTextes(lire(cle, Object.class), ou + "." + cle);
    }

    List<String> textesOuVide(String cle) {
        return lire(cle, List.class).isEmpty() ? List.of() : textes(cle);
    }

    List<List<String>> lignes(String cle) {
        var lignes = new ArrayList<List<String>>();
        for (Object ligne : lire(cle, List.class)) {
            lignes.add(enTextes(ligne, ou + "." + cle));
        }
        return lignes;
    }

    /** Une liste non vide dont chaque élément est un texte ou une correspondance. */
    <T> List<T> textesOuChamps(String cle, Function<String, T> texte, Function<Champs, T> correspondance) {
        List<?> liste = lire(cle, List.class);
        if (liste.isEmpty()) {
            throw new IllegalArgumentException(ou + "." + cle + " : une liste non vide est attendue");
        }
        var lus = new ArrayList<T>();
        for (Object element : liste) {
            lus.add(texteOuChamps(element, ou + "." + cle + "[" + lus.size() + "]", texte, correspondance));
        }
        return lus;
    }

    /** Un texte ou une correspondance. */
    <T> T texteOuChamps(String cle, Function<String, T> texte, Function<Champs, T> correspondance) {
        return texteOuChamps(lire(cle, Object.class), ou + "." + cle, texte, correspondance);
    }

    private static <T> T texteOuChamps(Object brut, String ou, Function<String, T> texte,
            Function<Champs, T> correspondance) {
        return brut instanceof Map<?, ?>
                ? correspondance.apply(new Champs(brut, ou))
                : texte.apply(enTexte(brut, ou));
    }

    /** Une liste de correspondances, vide acceptée. */
    List<Champs> liste(String cle) {
        var elements = new ArrayList<Champs>();
        for (Object element : lire(cle, List.class)) {
            elements.add(new Champs(element, ou + "." + cle + "[" + elements.size() + "]"));
        }
        return elements;
    }

    IllegalArgumentException erreur(String message, Exception cause) {
        return new IllegalArgumentException(ou + " : " + message, cause);
    }

    private <T> T lire(String cle, Class<T> type) {
        Object valeur = valeurs.get(cle);
        if (!type.isInstance(valeur)) {
            throw new IllegalArgumentException(ou + " : '" + cle + "' est absent ou n'a pas le bon type");
        }
        return type.cast(valeur);
    }

    /** Un nombre ou un booléen sans guillemets est refusé : YAML lit 010 comme 8 et non comme "010". */
    private static String enTexte(Object brut, String ou) {
        if (!(brut instanceof String texte) || texte.isBlank()) {
            throw new IllegalArgumentException(ou + " : un texte non vide est attendu, entre guillemets");
        }
        return texte;
    }

    private static List<String> enTextes(Object brut, String ou) {
        if (!(brut instanceof List<?> liste) || liste.isEmpty()) {
            throw new IllegalArgumentException(ou + " : une liste non vide est attendue");
        }
        return liste.stream().map(element -> enTexte(element, ou)).toList();
    }
}
