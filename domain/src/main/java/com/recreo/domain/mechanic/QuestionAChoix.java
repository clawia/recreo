package com.recreo.domain.mechanic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.random.RandomGenerator;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @param propositions toutes les réponses offertes, dans l'ordre d'affichage
 * @param images vide quand les propositions s'écrivent. Sinon une par proposition, qui en est l'identifiant, à
 *         montrer et jamais à écrire ; rangées dans l'ordre des propositions
 * @param partDesignee la partie de l'énoncé à mettre en évidence
 */
public record QuestionAChoix(
        String id,
        String enonce,
        List<String> propositions,
        List<Illustration> images,
        String bonneReponse,
        Optional<String> indice,
        Optional<String> explication,
        Optional<String> texteAVoixHaute,
        Optional<String> texteSupport,
        Optional<String> partDesignee,
        Optional<Illustration> illustration,
        Optional<Tableau> tableau,
        Optional<SupportAnglais> supportAnglais) implements Question {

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
        if (supportAnglais.stream().flatMap(support -> support.traductions().stream())
                .flatMap(t -> Stream.of(t.mot(), t.traduction()))
                .anyMatch(texte -> Mots.simplifier(texte).equals(Mots.simplifier(bonneReponse)))) {
            throw new IllegalArgumentException("AN2 : une traduction donne la bonne réponse '" + bonneReponse + "'");
        }
        var parIdentifiant = images.stream().collect(Collectors.toMap(Illustration::id, Function.identity()));
        if (!images.isEmpty() && !parIdentifiant.keySet().equals(new HashSet<>(propositions))) {
            throw new IllegalArgumentException("il faut une image par proposition : " + propositions);
        }
        images = images.isEmpty() ? List.of() : propositions.stream().map(parIdentifiant::get).toList();
    }

    /** Une question sans support en anglais, le cas courant. */
    public QuestionAChoix(String id, String enonce, List<String> propositions, List<Illustration> images,
            String bonneReponse, Optional<String> indice, Optional<String> explication,
            Optional<String> texteAVoixHaute, Optional<String> texteSupport, Optional<String> partDesignee,
            Optional<Illustration> illustration, Optional<Tableau> tableau) {
        this(id, enonce, propositions, images, bonneReponse, indice, explication, texteAVoixHaute, texteSupport,
                partDesignee, illustration, tableau, Optional.empty());
    }

    @Override
    public boolean propositionsEnImages() {
        return !images.isEmpty();
    }

    @Override
    public Optional<String> reponseAPlacer() {
        return propositionsEnImages() ? Optional.empty() : Optional.of(bonneReponse);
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
        return new QuestionAChoix(id, enonce, melange, images, bonneReponse, indice, explication,
                texteAVoixHaute, texteSupport, partDesignee, illustration, tableau, supportAnglais);
    }
}
