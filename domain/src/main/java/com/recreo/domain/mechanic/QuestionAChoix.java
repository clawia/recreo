package com.recreo.domain.mechanic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.random.RandomGenerator;

/**
 * @param propositions toutes les réponses offertes, dans l'ordre d'affichage
 * @param propositionsEnImages vrai quand chaque proposition est un identifiant d'{@link Illustration}, à montrer
 *         et jamais à écrire
 * @param partDesignee la partie de l'énoncé à mettre en évidence
 */
public record QuestionAChoix(
        String id,
        String enonce,
        List<String> propositions,
        boolean propositionsEnImages,
        String bonneReponse,
        Optional<String> indice,
        Optional<String> explication,
        Optional<String> texteAVoixHaute,
        Optional<String> texteSupport,
        Optional<String> partDesignee,
        Optional<Illustration> illustration,
        Optional<Tableau> tableau) implements Question {

    public QuestionAChoix {
        propositions = List.copyOf(propositions);
        if (propositions.size() < 2 || new HashSet<>(propositions).size() != propositions.size()) {
            throw new IllegalArgumentException(
                    "il faut au moins deux propositions, toutes différentes : " + propositions);
        }
        if (!propositions.contains(bonneReponse)) {
            throw new IllegalArgumentException("la bonne réponse '" + bonneReponse + "' n'est pas proposée");
        }
        if (partDesignee.isPresent() && !enonce.contains(partDesignee.get())) {
            throw new IllegalArgumentException(
                    "la part désignée '" + partDesignee.get() + "' n'est pas dans l'énoncé");
        }
    }

    @Override
    public Optional<String> reponseAPlacer() {
        return propositionsEnImages ? Optional.empty() : Optional.of(bonneReponse);
    }

    @Override
    public boolean recevable(String reponse, List<String> erreurs) {
        return propositions.contains(reponse) && !erreurs.contains(reponse);
    }

    @Override
    public boolean juste(String reponse) {
        return bonneReponse.equals(reponse);
    }

    @Override
    public int erreursAvantRevelation() {
        return Math.min(ERREURS_AU_PLUS, propositions.size() - 1);
    }

    @Override
    public QuestionAChoix melangee(RandomGenerator hasard) {
        var melange = new ArrayList<>(propositions);
        Collections.shuffle(melange, hasard);
        return new QuestionAChoix(id, enonce, melange, propositionsEnImages, bonneReponse, indice, explication,
                texteAVoixHaute, texteSupport, partDesignee, illustration, tableau);
    }
}
