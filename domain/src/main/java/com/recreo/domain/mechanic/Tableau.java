package com.recreo.domain.mechanic;

import java.util.List;

public record Tableau(List<String> enTete, List<List<String>> lignes) {

    public Tableau {
        enTete = List.copyOf(enTete);
        lignes = lignes.stream().map(List::copyOf).toList();
        for (var ligne : lignes) {
            if (ligne.size() != enTete.size()) {
                throw new IllegalArgumentException(
                        "tableau : la ligne " + ligne + " n'a pas " + enTete.size() + " cellules");
            }
        }
    }
}
