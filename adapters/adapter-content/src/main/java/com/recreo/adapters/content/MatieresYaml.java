package com.recreo.adapters.content;

import com.recreo.application.Matiere;
import java.util.List;
import java.util.Set;

/** Lit {@code matieres.yaml} : les matières dans leur ordre d'affichage. */
public final class MatieresYaml {

    private MatieresYaml() {
    }

    public static List<Matiere> lire() {
        var chemin = "matieres.yaml";
        var document = CatalogueYaml.document(chemin, CatalogueYaml.ressource("/" + chemin))
                .seulement(Set.of("schema", "matieres"));
        return document.liste("matieres").stream()
                .map(champs -> champs.seulement(Set.of("matiere", "libelle", "pictogramme", "segment")))
                .map(champs -> new Matiere(champs.texte("matiere"), champs.texte("libelle"),
                        champs.texte("pictogramme"), champs.texte("segment")))
                .toList();
    }
}
