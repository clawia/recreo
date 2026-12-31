package com.recreo.adapters.content;

import com.recreo.domain.content.ItemsEcrits;
import com.recreo.domain.content.Source;
import com.recreo.domain.mechanic.Question;
import com.recreo.domain.mechanic.QuestionASituer;
import java.util.ArrayList;
import java.util.Set;

/** Un paquet {@code droite} : une question par nombre de chaque droite (ADR-0016). */
final class LectureDroites {

    private LectureDroites() {
    }

    static Source questions(Champs paquet) {
        var questions = new ArrayList<Question>();
        for (var droite : paquet.liste("droites")) {
            droite.seulement(Set.of("reperes", "pas", "nombres"));
            var reperes = droite.textes("reperes").stream().map(LectureDroites::milliers).toList();
            var pas = droite.texte("pas");
            var nombres = droite.liste("nombres");
            if (nombres.isEmpty()) {
                throw droite.erreur("aucun nombre à placer", null);
            }
            for (var nombre : nombres) {
                nombre.seulement(Set.of("nombre", "explication"));
                try {
                    questions.add(new QuestionASituer("item-" + questions.size(), reperes, pas,
                            milliers(nombre.texte("nombre")),
                            nombre.texteFacultatif("explication").map(TypeDePaquet::insecable)));
                } catch (IllegalArgumentException e) {
                    throw nombre.erreur(e.getMessage(), e);
                }
            }
        }
        if (questions.isEmpty()) {
            throw paquet.erreur("aucun item", null);
        }
        return new ItemsEcrits(questions);
    }

    /** M7p : l'espace des milliers ne coupe pas la ligne. */
    private static String milliers(String nombre) {
        return nombre.replace(' ', '\u00a0');
    }
}
