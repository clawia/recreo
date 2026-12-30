package com.recreo.adapters.content;

import com.recreo.domain.content.ItemsEcrits;
import com.recreo.domain.content.Source;
import com.recreo.domain.mechanic.Manche;
import com.recreo.domain.mechanic.QuestionADenombrer;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Set;

/** Les collections à dénombrer (ADR-0014). */
final class LectureCollections {

    private LectureCollections() {
    }

    static Source collections(Champs paquet) {
        var manches = new ArrayList<Manche>();
        for (var collection : paquet.liste("collections")) {
            collection.seulement(Set.of("nombre", "distracteurs", "indice"));
            try {
                manches.add(QuestionADenombrer.ecrite("collection-" + manches.size(),
                        nombre(collection.texte("nombre")),
                        collection.textes("distracteurs").stream().map(LectureCollections::nombre).toList(),
                        Optional.of(collection.texte("indice"))));
            } catch (IllegalArgumentException e) {
                throw collection.erreur(e.getMessage(), e);
            }
        }
        if (manches.isEmpty()) {
            throw paquet.erreur("aucune collection", null);
        }
        return new ItemsEcrits(manches);
    }

    private static int nombre(String texte) {
        if (!texte.matches("[1-9][0-9]?")) {
            throw new IllegalArgumentException("un nombre est attendu : " + texte);
        }
        return Integer.parseInt(texte);
    }
}
