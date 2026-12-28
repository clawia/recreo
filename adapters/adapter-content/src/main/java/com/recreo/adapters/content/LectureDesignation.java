package com.recreo.adapters.content;

import com.recreo.domain.content.ItemsEcrits;
import com.recreo.domain.content.Source;
import com.recreo.domain.mechanic.Illustration;
import com.recreo.domain.mechanic.Question;
import com.recreo.domain.mechanic.QuestionADesignation;
import com.recreo.domain.mechanic.QuestionADesignation.Cadre;
import com.recreo.domain.mechanic.QuestionADesignation.Zone;
import java.util.ArrayList;
import java.util.Set;

/** Les items d'un paquet de type {@code designation}. */
final class LectureDesignation {

    private LectureDesignation() {
    }

    static Source questions(Champs paquet) {
        var questions = new ArrayList<Question>();
        for (var item : paquet.liste("items")) {
            item.seulement(Set.of("enonce", "illustration", "illustrationTexteAlternatif", "bonneZone", "indice",
                    "zones"));
            try {
                var zones = item.liste("zones").stream().map(LectureDesignation::zone).toList();
                questions.add(new QuestionADesignation("item-" + questions.size(), item.texte("enonce"),
                        new Illustration(item.texte("illustration"), item.texte("illustrationTexteAlternatif")),
                        zones, item.texte("bonneZone"), item.texteFacultatif("indice")));
            } catch (IllegalArgumentException e) {
                throw item.erreur(e.getMessage(), e);
            }
        }
        if (questions.isEmpty()) {
            throw paquet.erreur("aucun item", null);
        }
        return new ItemsEcrits(questions);
    }

    private static Zone zone(Champs zone) {
        zone.seulement(Set.of("id", "libelle", "cadre"));
        var cadre = zone.champs("cadre").seulement(Set.of("x", "y", "largeur", "hauteur"));
        return new Zone(zone.texte("id"), zone.texte("libelle"), new Cadre(cadre.nombre("x"), cadre.nombre("y"),
                cadre.nombre("largeur"), cadre.nombre("hauteur")));
    }
}
