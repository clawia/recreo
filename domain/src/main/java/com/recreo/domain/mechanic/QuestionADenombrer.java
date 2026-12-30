package com.recreo.domain.mechanic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.random.RandomGenerator;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Une collection à grouper par dix, puis à compter (ADR-0014). Une réponse porte le nombre puis, pour chaque objet,
 * l'emplacement de son paquet, de 0 à 6, ou « - » s'il est seul.
 *
 * @param propositions les trois nombres, dont celui de la collection, dans l'ordre d'affichage
 */
public record QuestionADenombrer(String id, int nombre, List<Integer> propositions, Optional<String> indice)
        implements Question {

    public static final int DIX = 10;
    public static final int EMPLACEMENTS = 7;
    /** L'emplacement d'un objet hors des paquets. */
    public static final int SEUL = -1;

    /** M11h : ce que compte mal l'enfant qui choisit un nombre faux. */
    public enum Erreur { OBJET, PAQUET_OUBLIE, INVERSION }

    public QuestionADenombrer {
        propositions = List.copyOf(propositions);
        if (nombre < 21 || nombre > 79) {
            throw new IllegalArgumentException("une collection compte 21 à 79 objets : " + nombre);
        }
        if (propositions.size() != 3 || !propositions.contains(nombre)
                || propositions.stream().distinct().count() != 3) {
            throw new IllegalArgumentException("il faut le nombre et deux distracteurs différents : " + propositions);
        }
        int compte = nombre;
        long erreurs = propositions.stream().filter(p -> p != compte).map(p -> erreur(compte, p)).distinct().count();
        if (erreurs != 2) {
            throw new IllegalArgumentException("les deux distracteurs visent la même erreur : " + propositions);
        }
        if (indice.isEmpty() || indice.get().chars().anyMatch(Character::isDigit)) {
            throw new IllegalArgumentException("l'indice est obligatoire et ne contient aucun chiffre");
        }
    }

    public static QuestionADenombrer ecrite(String id, int nombre, List<Integer> distracteurs,
            Optional<String> indice) {
        var propositions = new ArrayList<>(List.of(nombre));
        propositions.addAll(distracteurs);
        return new QuestionADenombrer(id, nombre, propositions, indice);
    }

    /** L'erreur qu'un distracteur vise, déduite de sa valeur. */
    public static Erreur erreur(int nombre, int distracteur) {
        int dizaines = nombre / DIX;
        int unites = nombre % DIX;
        if (Math.abs(distracteur - nombre) == 1) {
            return Erreur.OBJET;
        }
        if (distracteur == nombre - DIX) {
            return Erreur.PAQUET_OUBLIE;
        }
        if (unites != 0 && unites != dizaines && distracteur == unites * DIX + dizaines) {
            return Erreur.INVERSION;
        }
        throw new IllegalArgumentException("le distracteur " + distracteur + " ne vise aucune erreur sur " + nombre);
    }

    /** Le nombre de paquets de dix de la collection. */
    public int paquets() {
        return nombre / DIX;
    }

    /** Les objets qui restent hors des paquets. */
    public int seuls() {
        return nombre % DIX;
    }

    /** L'emplacement de chaque objet d'une réponse recevable, {@link #SEUL} hors des paquets. */
    public static List<Integer> emplacements(String reponse) {
        var valeurs = reponse.split(" ");
        return IntStream.range(1, valeurs.length)
                .mapToObj(i -> valeurs[i].equals("-") ? SEUL : Integer.parseInt(valeurs[i]))
                .toList();
    }

    public static String reponse(int propose, List<Integer> emplacements) {
        return propose + " " + emplacements.stream()
                .map(e -> e == SEUL ? "-" : String.valueOf(e))
                .collect(Collectors.joining(" "));
    }

    @Override
    public String enonce() {
        return "";
    }

    @Override
    public Optional<String> texteAVoixHaute() {
        return Optional.empty();
    }

    /** M11j. */
    @Override
    public Optional<String> explication() {
        String reste = seuls() == 0 ? "" : " et " + seuls();
        return Optional.of(paquets() + " paquets de dix" + reste + "\u00a0: " + nombre);
    }

    /** Les objets rangés dans l'ordre, dix par emplacement. Elle n'est jamais affichée. */
    @Override
    public String bonneReponse() {
        return reponse(nombre, IntStream.range(0, nombre)
                .mapToObj(i -> i < paquets() * DIX ? i / DIX : SEUL)
                .toList());
    }

    @Override
    public Optional<String> reponseAPlacer() {
        return Optional.empty();
    }

    /**
     * M11g : le nombre est proposé et neuf, il y a une valeur par objet, chaque emplacement employé a dix objets et
     * moins de dix objets sont seuls.
     */
    @Override
    public boolean recevable(String reponse, List<String> erreurs) {
        var valeurs = reponse.split(" ", -1);
        var propose = valeurs[0];
        if (valeurs.length != nombre + 1
                || propositions.stream().map(String::valueOf).noneMatch(propose::equals)
                || erreurs.stream().anyMatch(erreur -> erreur.startsWith(propose + " "))) {
            return false;
        }
        var parEmplacement = new int[EMPLACEMENTS];
        int seuls = 0;
        for (int i = 1; i < valeurs.length; i++) {
            if (valeurs[i].equals("-")) {
                seuls++;
            } else if (valeurs[i].matches("[0-6]")) {
                parEmplacement[Integer.parseInt(valeurs[i])]++;
            } else {
                return false;
            }
        }
        return seuls < DIX && IntStream.of(parEmplacement).allMatch(n -> n == 0 || n == DIX);
    }

    @Override
    public boolean juste(String reponse) {
        return reponse.startsWith(nombre + " ");
    }

    /** M11i. */
    @Override
    public int erreursAvantRevelation() {
        return 2;
    }

    @Override
    public QuestionADenombrer melangee(RandomGenerator hasard) {
        var tirees = new ArrayList<>(propositions);
        Collections.shuffle(tirees, hasard);
        return new QuestionADenombrer(id, nombre, tirees, indice);
    }
}
