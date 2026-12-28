package com.recreo.domain.content;

import com.recreo.domain.mechanic.Question;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.random.RandomGenerator;

/** Des questions écrites une par une dans le paquet. */
public record ItemsEcrits(List<Question> questions) implements Source {

    public ItemsEcrits {
        questions = List.copyOf(questions);
    }

    @Override
    public List<Question> toutes(RandomGenerator hasard) {
        return questions.stream().map(question -> question.melangee(hasard)).toList();
    }

    @Override
    public List<Question> tirer(int nombre, RandomGenerator hasard) {
        var tirage = new ArrayList<>(toutes(hasard));
        Collections.shuffle(tirage, hasard);
        return tirage.stream().limit(nombre).toList();
    }
}
