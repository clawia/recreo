package com.recreo.adapters.content;

import com.recreo.domain.content.ItemsEcrits;
import com.recreo.domain.content.Source;
import com.recreo.domain.mechanic.Illustration;
import com.recreo.domain.mechanic.Manche;
import com.recreo.domain.mechanic.PlateauMemory;
import com.recreo.domain.mechanic.QuestionAAssocier;
import com.recreo.domain.mechanic.QuestionAAssocier.Element;
import com.recreo.domain.mechanic.QuestionAAssocier.Forme;
import com.recreo.domain.mechanic.QuestionAComposer;
import com.recreo.domain.mechanic.QuestionAOrdonner;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiFunction;

/** Les plateaux des paquets : un type de paquet par méthode. */
final class LecturePlateaux {

    private LecturePlateaux() {
    }

    static Source categories(Champs paquet) {
        return plateaux(paquet, (id, plateau) -> {
            plateau.seulement(Set.of("support", "illustration", "illustrationTexteAlternatif", "indice",
                    "explication", "categories"));
            var noms = new ArrayList<String>();
            var elements = new ArrayList<Element>();
            var solution = new ArrayList<Integer>();
            for (var categorie : plateau.liste("categories")) {
                categorie.seulement(Set.of("nom", "elements"));
                for (var element : categorie.textesOuChamps("elements", Element::ecrit, LecturePlateaux::image)) {
                    elements.add(element);
                    solution.add(noms.size());
                }
                noms.add(categorie.texte("nom"));
            }
            return associer(id, Forme.CLASSER, plateau, elements, noms, solution);
        });
    }

    static Source paires(Champs paquet) {
        return plateaux(paquet, (id, plateau) -> {
            plateau.seulement(Set.of("support", "illustration", "illustrationTexteAlternatif", "indice",
                    "explication", "paires", "cibleEnTrop"));
            var cibles = new ArrayList<String>();
            var elements = new ArrayList<Element>();
            var solution = new ArrayList<Integer>();
            for (var paire : plateau.liste("paires")) {
                paire.seulement(Set.of("element", "cible"));
                elements.add(paire.texteOuChamps("element", Element::ecrit, LecturePlateaux::image));
                solution.add(cibles.size());
                cibles.add(paire.texte("cible"));
            }
            cibles.add(plateau.texte("cibleEnTrop"));
            return associer(id, Forme.RELIER, plateau, elements, cibles, solution);
        });
    }

    static Source memory(Champs paquet) {
        return plateaux(paquet, (id, plateau) -> {
            plateau.seulement(Set.of("paires"));
            return PlateauMemory.de(id, plateau.liste("paires").stream().map(LecturePlateaux::paireDeCartes).toList());
        });
    }

    static Source rangement(Champs paquet) {
        return plateaux(paquet, (id, plateau) -> {
            plateau.seulement(Set.of("debut", "fin", "elements", "indice", "explication"));
            return QuestionAOrdonner.rangement(id, plateau.texte("debut"), plateau.texte("fin"),
                    plateau.textes("elements"), Optional.of(plateau.texte("indice")),
                    plateau.texteFacultatif("explication"));
        });
    }

    static Source phrase(Champs paquet) {
        return plateaux(paquet, (id, plateau) -> {
            plateau.seulement(Set.of("elements", "enTrop", "indice", "explication"));
            return QuestionAOrdonner.phrase(id, plateau.textes("elements"), enTrop(plateau),
                    Optional.of(plateau.texte("indice")), plateau.texteFacultatif("explication"));
        });
    }

    static Source tuiles(Champs paquet) {
        return plateaux(paquet, (id, plateau) -> {
            plateau.seulement(Set.of("enonce", "illustration", "illustrationTexteAlternatif", "texteAVoixHaute",
                    "tuiles", "enTrop", "indice", "explication"));
            return QuestionAComposer.ecrite(id, plateau.texteFacultatif("enonce"), TypeDePaquet.illustration(plateau),
                    plateau.texteFacultatif("texteAVoixHaute"), plateau.textes("tuiles"), enTrop(plateau),
                    Optional.of(plateau.texte("indice")), plateau.texteFacultatif("explication"));
        });
    }

    private static List<String> enTrop(Champs plateau) {
        return plateau.contient("enTrop") ? plateau.textes("enTrop") : List.of();
    }

    private static Source plateaux(Champs paquet, BiFunction<String, Champs, Manche> lecture) {
        var manches = new ArrayList<Manche>();
        for (var plateau : paquet.liste("plateaux")) {
            try {
                manches.add(lecture.apply("plateau-" + manches.size(), plateau));
            } catch (IllegalArgumentException e) {
                throw plateau.erreur(e.getMessage(), e);
            }
        }
        if (manches.isEmpty()) {
            throw paquet.erreur("aucun plateau", null);
        }
        return new ItemsEcrits(manches);
    }

    private static QuestionAAssocier associer(String id, Forme forme, Champs plateau, List<Element> elements,
            List<String> cibles, List<Integer> solution) {
        Optional<Illustration> illustration = Optional.empty();
        if (plateau.contient("illustration") || plateau.contient("illustrationTexteAlternatif")) {
            illustration = Optional.of(new Illustration(plateau.texte("illustration"),
                    plateau.texte("illustrationTexteAlternatif")));
        }
        return new QuestionAAssocier(id, forme,
                plateau.contient("support") ? plateau.textes("support") : List.of(), illustration, elements, cibles,
                solution, Optional.of(plateau.texte("indice")), Optional.of(plateau.texte("explication")));
    }

    private static Element image(Champs element) {
        element.seulement(Set.of("image", "texteAlternatif"));
        return Element.dessine(new Illustration(element.texte("image"), element.texte("texteAlternatif")));
    }

    private static PlateauMemory.Paire paireDeCartes(Champs paire) {
        paire.seulement(Set.of("cartes", "lecture"));
        var cartes = paire.textes("cartes");
        if (cartes.size() != 2) {
            throw paire.erreur("une paire a deux cartes", null);
        }
        return new PlateauMemory.Paire(cartes.get(0), cartes.get(1), paire.texte("lecture"));
    }
}
