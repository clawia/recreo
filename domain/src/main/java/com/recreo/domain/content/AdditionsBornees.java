package com.recreo.domain.content;

import com.recreo.domain.mechanic.Manche;
import com.recreo.domain.mechanic.Question;
import com.recreo.domain.mechanic.QuestionAChoix;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.random.RandomGenerator;
import java.util.stream.IntStream;

/** Toutes les additions dont la somme ne dépasse pas {@code sommeMaximale}, sauf 0 + 0. */
public record AdditionsBornees(int sommeMaximale, int nombreDePropositions, String indice) implements Source {

    /** Une addition sans zéro sort trois fois plus souvent qu'une addition avec zéro, comme sur round-two. */
    private static final int POIDS_SANS_ZERO = 3;

    private record Addition(int a, int b) {
    }

    public AdditionsBornees {
        if (sommeMaximale < 1 || nombreDePropositions < 2) {
            throw new IllegalArgumentException("il faut une somme maximale d'au moins 1 et au moins 2 propositions");
        }
    }

    @Override
    public List<Manche> toutes(RandomGenerator hasard) {
        return additions().stream().<Manche>map(addition -> question(addition, hasard)).toList();
    }

    @Override
    public List<Manche> tirer(int nombre, RandomGenerator hasard) {
        var urne = new ArrayList<Addition>();
        for (var addition : additions()) {
            boolean avecZero = addition.a == 0 || addition.b == 0;
            urne.addAll(Collections.nCopies(avecZero ? 1 : POIDS_SANS_ZERO, addition));
        }
        Collections.shuffle(urne, hasard);
        return urne.stream().distinct().limit(nombre)
                .<Manche>map(addition -> question(addition, hasard)).toList();
    }

    private List<Addition> additions() {
        return IntStream.rangeClosed(0, sommeMaximale).boxed()
                .flatMap(a -> IntStream.rangeClosed(0, sommeMaximale - a).mapToObj(b -> new Addition(a, b)))
                .filter(addition -> addition.a + addition.b > 0)
                .toList();
    }

    /** Des nombres qui se suivent, où le rang de la somme est tiré au hasard : il ne trahit pas la réponse. */
    private Question question(Addition addition, RandomGenerator hasard) {
        int somme = addition.a + addition.b;
        int plusPetit = somme - hasard.nextInt(Math.min(nombreDePropositions - 1, somme) + 1);
        var propositions = IntStream.range(plusPetit, plusPetit + nombreDePropositions)
                .mapToObj(String::valueOf).toList();
        return new QuestionAChoix("addition-" + addition.a + "-" + addition.b, addition.a + " + " + addition.b,
                propositions, List.of(), String.valueOf(somme), Optional.of(indice), Optional.empty(), Optional.empty(),
                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()).melangee(hasard);
    }
}
