package com.recreo.domain.content;

import com.recreo.domain.mechanic.Manche;
import com.recreo.domain.mechanic.Question;
import java.util.List;
import java.util.random.RandomGenerator;

/** Les manches d'un paquet, prêtes à afficher. */
public interface Source {

    /** Toutes les manches du paquet, une fois chacune (R13). */
    List<Manche> toutes(RandomGenerator hasard);

    /** Les manches d'une partie, sans répétition. Moins que {@code nombre} si le paquet est plus petit. */
    List<Manche> tirer(int nombre, RandomGenerator hasard);

    /** {@link #toutes} pour un paquet dont les manches sont des questions. */
    default List<Question> questions(RandomGenerator hasard) {
        return toutes(hasard).stream().map(Question.class::cast).toList();
    }
}
