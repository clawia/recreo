package com.recreo.adapters.content;

import com.recreo.domain.content.ItemsEcrits;
import com.recreo.domain.content.MotEnImage;
import com.recreo.domain.content.Source;
import com.recreo.domain.mechanic.Illustration;
import com.recreo.domain.mechanic.Question;
import java.util.ArrayList;
import java.util.Set;

/** Un paquet {@code mot-image} (ADR-0016). Les refus sont ceux de {@link MotEnImage}. */
final class LectureMotsEnImages {

    private LectureMotsEnImages() {
    }

    static Source questions(Champs paquet) {
        var questions = new ArrayList<Question>();
        for (var item : paquet.liste("items")) {
            item.seulement(Set.of("mot", "image", "texteAlternatif", "distracteurs", "indice", "explication"));
            var distracteurs = item.liste("distracteurs").stream().map(d -> {
                d.seulement(Set.of("nom", "image", "texteAlternatif"));
                return new MotEnImage.Distracteur(d.texte("nom"), image(d));
            }).toList();
            try {
                questions.add(new MotEnImage(item.texte("mot"), image(item), distracteurs,
                        TypeDePaquet.insecable(item.texte("indice")),
                        TypeDePaquet.insecable(item.texte("explication")))
                        .question("item-" + questions.size()));
            } catch (IllegalArgumentException e) {
                throw item.erreur(e.getMessage(), e);
            }
        }
        if (questions.isEmpty()) {
            throw paquet.erreur("aucun item", null);
        }
        return new ItemsEcrits(questions);
    }

    private static Illustration image(Champs champs) {
        return new Illustration(champs.texte("image"), champs.texte("texteAlternatif"));
    }
}
