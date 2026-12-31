package com.recreo.adapters.content;

import com.recreo.domain.content.AdditionsBornees;
import com.recreo.domain.content.ItemsEcrits;
import com.recreo.domain.content.Source;
import com.recreo.domain.mechanic.Illustration;
import com.recreo.domain.mechanic.Question;
import com.recreo.domain.mechanic.QuestionAChoix;
import com.recreo.domain.mechanic.QuestionASaisir;
import com.recreo.domain.mechanic.SupportAnglais;
import com.recreo.domain.mechanic.Tableau;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;

/** Ce que la clé {@code type} d'un paquet change : ses clés propres et la façon d'en lire les questions. */
record TypeDePaquet(Set<String> cles, Function<Champs, Source> source) {

    static final Map<String, TypeDePaquet> TYPES = Map.ofEntries(
            Map.entry("collections", new TypeDePaquet(Set.of("collections"), LectureCollections::collections)),
            Map.entry("rangement", new TypeDePaquet(Set.of("plateaux"), LecturePlateaux::rangement)),
            Map.entry("phrase", new TypeDePaquet(Set.of("plateaux"), LecturePlateaux::phrase)),
            Map.entry("tuiles", new TypeDePaquet(Set.of("plateaux"), LecturePlateaux::tuiles)),
            Map.entry("categories", new TypeDePaquet(Set.of("plateaux"), LecturePlateaux::categories)),
            Map.entry("paires", new TypeDePaquet(Set.of("plateaux"), LecturePlateaux::paires)),
            Map.entry("memory", new TypeDePaquet(Set.of("plateaux"), LecturePlateaux::memory)),
            Map.entry("question",
                    new TypeDePaquet(Set.of("items", "indicesNommentLaReponse"), TypeDePaquet::questions)),
            Map.entry("droite", new TypeDePaquet(Set.of("droites"), LectureDroites::questions)),
            Map.entry("mot-image", new TypeDePaquet(Set.of("items"), LectureMotsEnImages::questions)),
            Map.entry("designation",
                    new TypeDePaquet(Set.of("items", "emplacementDuLibelleDeZone"), LectureDesignation::questions)),
            Map.entry("additions-bornees", new TypeDePaquet(Set.of("parametres"), TypeDePaquet::additions)),
            Map.entry("saisie", new TypeDePaquet(Set.of("items", "exigenceDeForme"), TypeDePaquet::saisies)));

    /** Le schéma de round-two n'a pas de clé pour des propositions en images : ce préfixe les désigne. */
    private static final String PREFIXE_D_UNE_OEUVRE = "oeuvre-";

    private static final Set<String> CLES_D_UNE_QUESTION = Set.of("enonce", "bonneReponse", "distracteurs", "indice",
            "explication", "partDesignee", "texteSupport", "illustration", "illustrationTexteAlternatif",
            "texteAVoixHaute", "tableauSupport", "supportAnglais",
            // Notes de l'auteur pour la relecture, jamais affichées.
            "famillesDistracteurs", "forme", "fraction", "graphie", "ligneDeReferentiel", "relationBonneReponse",
            "relationsDistracteurs");

    private static Source questions(Champs paquet) {
        boolean indicesUtilisables = !paquet.vraiSiPresent("indicesNommentLaReponse");
        var questions = new ArrayList<Question>();
        for (var item : paquet.liste("items")) {
            item.seulement(CLES_D_UNE_QUESTION);
            try {
                questions.add(question("item-" + questions.size(), item, indicesUtilisables));
            } catch (IllegalArgumentException e) {
                throw item.erreur(e.getMessage(), e);
            }
        }
        if (questions.isEmpty()) {
            throw paquet.erreur("aucun item", null);
        }
        return new ItemsEcrits(questions);
    }

    private static Question question(String id, Champs item, boolean indicesUtilisables) {
        var bonneReponse = item.texte("bonneReponse");
        var propositions = new ArrayList<>(List.of(bonneReponse));
        propositions.addAll(item.textes("distracteurs"));
        var indice = item.texteFacultatif("indice").map(TypeDePaquet::insecable);
        // Le texte alternatif d'une oeuvre proposée reste vide.
        List<Illustration> images = propositions.stream().allMatch(texte -> texte.startsWith(PREFIXE_D_UNE_OEUVRE))
                ? propositions.stream().map(oeuvre -> new Illustration(oeuvre, "")).toList()
                : List.of();
        return new QuestionAChoix(id, insecable(item.texte("enonce")), propositions, images, bonneReponse,
                indicesUtilisables ? indice : Optional.empty(),
                item.texteFacultatif("explication").map(TypeDePaquet::insecable),
                item.texteFacultatif("texteAVoixHaute"),
                item.texteFacultatif("texteSupport").map(TypeDePaquet::insecable),
                item.texteFacultatif("partDesignee").map(TypeDePaquet::insecable),
                illustration(item), tableau(item), supportAnglais(item));
    }

    /**
     * P0884 : l'espace avant un signe double et celles des guillemets ne coupent pas la ligne. C'est une règle de mise
     * en page : le fichier de contenu et ses mots ne changent pas.
     */
    static String insecable(String texte) {
        return texte.replaceAll(" (?=[:;!?»])|(?<=«) ", "\u00a0");
    }

    static Optional<Illustration> illustration(Champs item) {
        if (!item.contient("illustration") && !item.contient("illustrationTexteAlternatif")) {
            return Optional.empty();
        }
        return Optional.of(new Illustration(item.texte("illustration"), item.texte("illustrationTexteAlternatif")));
    }

    private static Optional<Tableau> tableau(Champs item) {
        if (!item.contient("tableauSupport")) {
            return Optional.empty();
        }
        var tableau = item.champs("tableauSupport").seulement(Set.of("enTete", "lignes"));
        return Optional.of(new Tableau(tableau.textes("enTete"), tableau.lignes("lignes")));
    }

    private static Optional<SupportAnglais> supportAnglais(Champs item) {
        if (!item.contient("supportAnglais")) {
            return Optional.empty();
        }
        if (item.contient("texteSupport")) {
            throw new IllegalArgumentException("M8f : supportAnglais remplace texteSupport");
        }
        var support = item.champs("supportAnglais").seulement(Set.of("texte", "traductions"));
        var traductions = !support.contient("traductions")
                ? List.<SupportAnglais.Traduction>of()
                : support.liste("traductions").stream().map(champs -> {
                    champs.seulement(Set.of("mot", "traduction"));
                    return new SupportAnglais.Traduction(champs.texte("mot"), champs.texte("traduction"));
                }).toList();
        return Optional.of(new SupportAnglais(support.texte("texte"), traductions));
    }

    private static Source saisies(Champs paquet) {
        // Seule la tolérance de M9a est jouée : une autre exigence serait ignorée sans le dire.
        if (!"libre".equals(paquet.texte("exigenceDeForme"))) {
            throw paquet.erreur("exigence de forme inconnue : " + paquet.texte("exigenceDeForme"), null);
        }
        var questions = new ArrayList<Question>();
        for (var item : paquet.liste("items")) {
            item.seulement(Set.of("enonce", "formeDeReference", "formesAcceptees", "indice", "explication",
                    "texteAVoixHaute"));
            try {
                questions.add(new QuestionASaisir("item-" + questions.size(), item.texte("enonce"),
                        item.texte("formeDeReference"), item.textesOuVide("formesAcceptees"),
                        item.texteFacultatif("indice"), item.texteFacultatif("explication"),
                        item.texteFacultatif("texteAVoixHaute")));
            } catch (IllegalArgumentException e) {
                throw item.erreur(e.getMessage(), e);
            }
        }
        if (questions.isEmpty()) {
            throw paquet.erreur("aucun item", null);
        }
        return new ItemsEcrits(questions);
    }

    private static Source additions(Champs paquet) {
        var parametres = paquet.champs("parametres")
                .seulement(Set.of("sommeMaximale", "nombreDePropositions", "indice"));
        return new AdditionsBornees(parametres.entier("sommeMaximale"), parametres.entier("nombreDePropositions"),
                parametres.texte("indice"));
    }
}
