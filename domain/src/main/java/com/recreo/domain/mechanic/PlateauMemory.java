package com.recreo.domain.mechanic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.random.RandomGenerator;

/** Les paires d'un memory et ses cartes dans l'ordre d'affichage. Une carte se désigne par son rang. */
public record PlateauMemory(String id, List<Paire> paires, List<String> cartes) implements Manche {

    /** @param lecture la paire réunie (M3c) */
    public record Paire(String premiere, String seconde, String lecture) {

        private static final int LONGUEUR_D_UNE_LECTURE_AU_PLUS = 60;

        public Paire {
            if (premiere.equals(seconde)) {
                throw new IllegalArgumentException("les deux cartes d'une paire sont identiques : " + premiere);
            }
            if (lecture.length() > LONGUEUR_D_UNE_LECTURE_AU_PLUS) {
                throw new IllegalArgumentException(
                        "une lecture dépasse " + LONGUEUR_D_UNE_LECTURE_AU_PLUS + " caractères : " + lecture);
            }
        }

        private boolean reunit(String une, String autre) {
            return premiere.equals(une) && seconde.equals(autre) || premiere.equals(autre) && seconde.equals(une);
        }
    }

    public PlateauMemory {
        paires = List.copyOf(paires);
        cartes = List.copyOf(cartes);
        if (peutBloquer(paires, cartes, (1 << cartes.size()) - 1, new HashSet<>())) {
            throw new IllegalArgumentException("le plateau peut rester bloqué : " + cartes);
        }
    }

    public static PlateauMemory de(String id, List<Paire> paires) {
        return new PlateauMemory(id, paires,
                paires.stream().flatMap(paire -> List.of(paire.premiere(), paire.seconde()).stream()).toList());
    }

    /** M3e : toute carte qui porte un texte d'une paire va avec toute carte qui porte l'autre. */
    public boolean vontEnsemble(int une, int autre) {
        return une != autre && reunies(paires, cartes.get(une), cartes.get(autre));
    }

    private static boolean reunies(List<Paire> paires, String une, String autre) {
        return paires.stream().anyMatch(paire -> paire.reunit(une, autre));
    }

    /**
     * La paire réunie de deux cartes qui vont ensemble. Quand plusieurs paires écrites les réunissent (M3e), la
     * première dont la lecture n'est pas déjà dite.
     */
    String lecture(int une, int autre, List<String> dejaDites) {
        var lectures = paires.stream()
                .filter(paire -> paire.reunit(cartes.get(une), cartes.get(autre)))
                .map(Paire::lecture)
                .toList();
        return lectures.stream().filter(lecture -> !dejaDites.contains(lecture)).findFirst()
                .orElseGet(lectures::getFirst);
    }

    /**
     * M3g : vrai si une suite de paires acceptées laisse des cartes sans paire. {@code restantes} a un bit par carte,
     * {@code vus} retient les ensembles d'où l'on finit toujours.
     */
    private static boolean peutBloquer(List<Paire> paires, List<String> cartes, int restantes, Set<Integer> vus) {
        if (restantes == 0 || vus.contains(restantes)) {
            return false;
        }
        boolean uneSuite = false;
        for (int i = 0; i < cartes.size(); i++) {
            for (int j = i + 1; j < cartes.size(); j++) {
                int prises = 1 << i | 1 << j;
                if ((restantes & prises) == prises && reunies(paires, cartes.get(i), cartes.get(j))) {
                    uneSuite = true;
                    if (peutBloquer(paires, cartes, restantes & ~prises, vus)) {
                        return true;
                    }
                }
            }
        }
        vus.add(restantes);
        return !uneSuite;
    }

    @Override
    public PlateauMemory melangee(RandomGenerator hasard) {
        var melange = new ArrayList<>(cartes);
        Collections.shuffle(melange, hasard);
        return new PlateauMemory(id, paires, melange);
    }
}
