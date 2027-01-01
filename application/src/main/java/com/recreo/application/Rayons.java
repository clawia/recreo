package com.recreo.application;

import com.recreo.domain.content.Jeu;
import com.recreo.domain.content.Niveau;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Le catalogue rangé par classe et par matière. Une classe ou une matière sans jeu n'apparaît pas. Les
 * classes suivent l'ordre de {@link Niveau}, les matières celui de leur déclaration, les jeux celui du
 * catalogue.
 */
public final class Rayons {

    private final List<Jeu> jeux;
    private final List<Matiere> matieres;

    public Rayons(Catalogue catalogue, List<Matiere> declarees) {
        this.jeux = catalogue.jeux();
        var noms = declarees.stream().map(Matiere::nom).toList();
        // Une matière non déclarée n'existe que dans un catalogue fictif, le démarrage la refuse sur le
        // catalogue servi. Elle est rangée à la fin pour qu'aucun jeu ne disparaisse de la liste entière.
        var autres = jeux.stream().map(Rayons::nom).distinct()
                .filter(nom -> !noms.contains(nom))
                .map(nom -> new Matiere(nom, nom, "", nom));
        this.matieres = Stream.concat(declarees.stream(), autres)
                .filter(matiere -> jeux.stream().anyMatch(jeu -> nom(jeu).equals(matiere.nom())))
                .toList();
    }

    public List<Niveau> classes() {
        return jeux.stream().map(Rayons::niveau).distinct().sorted().toList();
    }

    public List<Matiere> matieres() {
        return matieres;
    }

    public List<Matiere> matieres(Niveau classe) {
        return matieres.stream().filter(matiere -> !jeux(classe, matiere).isEmpty()).toList();
    }

    public Optional<Matiere> matiere(String segment) {
        return matieres.stream().filter(matiere -> matiere.segment().equals(segment)).findFirst();
    }

    public List<Jeu> jeux(Niveau classe, Matiere matiere) {
        return jeux.stream()
                .filter(jeu -> niveau(jeu) == classe && nom(jeu).equals(matiere.nom()))
                .toList();
    }

    public Map<Niveau, List<Jeu>> parClasse(Matiere matiere) {
        return jeux.stream().filter(jeu -> nom(jeu).equals(matiere.nom()))
                .sorted(Comparator.comparing(Rayons::niveau))
                .collect(Collectors.groupingBy(Rayons::niveau, LinkedHashMap::new, Collectors.toList()));
    }

    /** La liste entière : chaque matière avec ses jeux, de la plus petite classe à la plus grande. */
    public Map<Matiere, List<Jeu>> parMatiere() {
        return matieres.stream().collect(Collectors.toMap(Function.identity(),
                matiere -> parClasse(matiere).values().stream().flatMap(List::stream).toList(),
                (a, b) -> a, LinkedHashMap::new));
    }

    private static Niveau niveau(Jeu jeu) {
        return jeu.paquet().descripteur().niveau();
    }

    private static String nom(Jeu jeu) {
        return jeu.paquet().descripteur().matiere();
    }
}
