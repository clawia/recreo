package com.recreo.domain.content;

import com.recreo.domain.mechanic.Manche;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.random.RandomGenerator;

/** Des questions ou des plateaux écrits un par un dans le paquet. */
public record ItemsEcrits(List<? extends Manche> manches) implements Source {

    public ItemsEcrits {
        manches = List.copyOf(manches);
    }

    @Override
    public List<Manche> toutes(RandomGenerator hasard) {
        return manches.stream().<Manche>map(manche -> manche.melangee(hasard)).toList();
    }

    @Override
    public List<Manche> tirer(int nombre, RandomGenerator hasard) {
        var tirage = new ArrayList<>(toutes(hasard));
        Collections.shuffle(tirage, hasard);
        return tirage.stream().limit(nombre).toList();
    }
}
