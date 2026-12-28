package com.recreo.domain.content;

import com.recreo.domain.mechanic.Question;
import java.util.List;
import java.util.random.RandomGenerator;

/** Les questions d'un paquet, prêtes à afficher. */
public interface Source {

    /** Toutes les questions du paquet, une fois chacune (R13). */
    List<Question> toutes(RandomGenerator hasard);

    /** Les questions d'une partie, sans répétition. Moins que {@code nombre} si le paquet est plus petit. */
    List<Question> tirer(int nombre, RandomGenerator hasard);
}
