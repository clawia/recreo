package com.recreo.domain.mechanic;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.random.RandomGenerator;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Un plateau à classer ou à relier. Une réponse donne, pour chaque élément dans l'ordre, le rang de sa cible :
 * {@code "2 0 1"} place le premier élément dans la troisième cible.
 *
 * @param support 0 à 2 textes affichés pendant tout le plateau
 * @param cibles catégories, ou cibles à relier dont une en trop
 * @param solution le rang de la cible juste de chaque élément
 */
public record QuestionAAssocier(
        String id,
        Forme forme,
        List<String> support,
        Optional<Illustration> illustration,
        List<Element> elements,
        List<String> cibles,
        List<Integer> solution,
        Optional<String> indice,
        Optional<String> explication) implements Question {

    public enum Forme { CLASSER, RELIER }

    /** Un texte, ou une image dont {@code texte} est le texte alternatif. */
    public record Element(String texte, Optional<Illustration> image) {

        public static Element ecrit(String texte) {
            return new Element(texte, Optional.empty());
        }

        public static Element dessine(Illustration image) {
            return new Element(image.texteAlternatif(), Optional.of(image));
        }

        private String cle() {
            return image.map(Illustration::id).orElse(texte);
        }
    }

    /** M2l. */
    private static final int LONGUEUR_D_UN_ELEMENT_COURT_AU_PLUS = 20;
    private static final int LONGUEUR_D_UNE_PHRASE_AU_PLUS = 60;
    private static final int ELEMENTS_LONGS_OU_EN_IMAGES_AU_PLUS = 6;

    private static final int TEXTES_DE_SUPPORT_AU_PLUS = 2;

    public QuestionAAssocier {
        support = List.copyOf(support);
        elements = List.copyOf(elements);
        cibles = List.copyOf(cibles);
        solution = List.copyOf(solution);
        if (support.size() > TEXTES_DE_SUPPORT_AU_PLUS) {
            throw new IllegalArgumentException("un support porte " + TEXTES_DE_SUPPORT_AU_PLUS + " textes au plus");
        }
        if (elements.stream().map(Element::cle).distinct().count() != elements.size()) {
            throw new IllegalArgumentException("deux éléments sont identiques");
        }
        if (new HashSet<>(cibles).size() != cibles.size()) {
            throw new IllegalArgumentException("deux cibles sont identiques : " + cibles);
        }
        int nombreDeCibles = cibles.size();
        if (solution.size() != elements.size()
                || solution.stream().anyMatch(rang -> rang < 0 || rang >= nombreDeCibles)) {
            throw new IllegalArgumentException("chaque élément a une cible et une seule");
        }
        int ciblesEmployees = new HashSet<>(solution).size();
        if (forme == Forme.CLASSER && ciblesEmployees != nombreDeCibles) {
            throw new IllegalArgumentException("une catégorie est vide");
        }
        if (forme == Forme.RELIER
                && (ciblesEmployees != elements.size() || nombreDeCibles != elements.size() + 1)) {
            throw new IllegalArgumentException("à relier, chaque élément a sa cible et il en reste une en trop");
        }
        verifierLesElements(elements, cibles, solution);
    }

    private static void verifierLesElements(List<Element> elements, List<String> cibles, List<Integer> solution) {
        boolean longOuEnImage = false;
        for (int i = 0; i < elements.size(); i++) {
            var element = elements.get(i);
            if (element.image().isPresent()) {
                longOuEnImage = true;
                var nom = minuscules(cibles.get(solution.get(i)));
                var image = element.image().get();
                if (minuscules(image.id()).contains(nom) || minuscules(image.texteAlternatif()).contains(nom)) {
                    throw new IllegalArgumentException("l'image " + image.id() + " nomme sa cible");
                }
            } else if (element.texte().length() > LONGUEUR_D_UNE_PHRASE_AU_PLUS) {
                throw new IllegalArgumentException("un élément dépasse " + LONGUEUR_D_UNE_PHRASE_AU_PLUS
                        + " caractères : " + element.texte());
            } else if (element.texte().length() > LONGUEUR_D_UN_ELEMENT_COURT_AU_PLUS) {
                longOuEnImage = true;
            }
        }
        if (longOuEnImage && elements.size() > ELEMENTS_LONGS_OU_EN_IMAGES_AU_PLUS) {
            throw new IllegalArgumentException("avec une phrase ou une image, "
                    + ELEMENTS_LONGS_OU_EN_IMAGES_AU_PLUS + " éléments au plus");
        }
    }

    private static String minuscules(String texte) {
        return texte.toLowerCase(Locale.FRENCH);
    }

    /** La consigne du jeu suffit. */
    @Override
    public String enonce() {
        return "";
    }

    @Override
    public Optional<String> texteAVoixHaute() {
        return Optional.empty();
    }

    /** Au format d'une réponse. Ne s'affiche jamais. */
    @Override
    public String bonneReponse() {
        return solution.stream().map(String::valueOf).collect(Collectors.joining(" "));
    }

    @Override
    public Optional<String> reponseAPlacer() {
        return Optional.empty();
    }

    /** Les éléments justes dans l'une des réponses fausses : ils gardent leur cible (M2e). */
    public Set<Integer> acquis(List<String> erreurs) {
        var lues = erreurs.stream().map(erreur -> lire(erreur).orElseThrow()).toList();
        return IntStream.range(0, elements.size())
                .filter(i -> lues.stream().anyMatch(rangs -> rangs.get(i).equals(solution.get(i))))
                .boxed()
                .collect(Collectors.toUnmodifiableSet());
    }

    /** Les cibles où {@code element} a déjà été mal placé (M2g). Aucune pour un acquis. */
    public Set<Integer> ciblesRefusees(int element, List<String> erreurs) {
        if (acquis(erreurs).contains(element)) {
            return Set.of();
        }
        return erreurs.stream()
                .map(erreur -> lire(erreur).orElseThrow().get(element))
                .collect(Collectors.toUnmodifiableSet());
    }

    @Override
    public boolean recevable(String reponse, List<String> erreurs) {
        var lue = lire(reponse);
        if (lue.isEmpty()) {
            return false;
        }
        var rangs = lue.get();
        if (forme == Forme.RELIER && new HashSet<>(rangs).size() != rangs.size()) {
            return false;
        }
        var acquis = acquis(erreurs);
        return IntStream.range(0, elements.size()).allMatch(i -> acquis.contains(i)
                ? rangs.get(i).equals(solution.get(i))
                : !ciblesRefusees(i, erreurs).contains(rangs.get(i)));
    }

    @Override
    public boolean juste(String reponse) {
        return lire(reponse).map(solution::equals).orElse(false);
    }

    /** M2f. Avec 2 ou 3 cibles, les cibles refusées rendent la troisième erreur impossible. */
    @Override
    public int erreursAvantRevelation() {
        return ERREURS_AU_PLUS;
    }

    /** Vide quand le texte ne donne pas un rang valide par élément. */
    private Optional<List<Integer>> lire(String reponse) {
        if (!reponse.matches("\\d{1,2}( \\d{1,2})*")) {
            return Optional.empty();
        }
        var rangs = Arrays.stream(reponse.split(" ")).map(Integer::valueOf).toList();
        return rangs.size() == elements.size() && rangs.stream().allMatch(rang -> rang < cibles.size())
                ? Optional.of(rangs)
                : Optional.empty();
    }

    /** Les éléments sont mélangés, et les cibles à relier. Les catégories gardent leur ordre. */
    @Override
    public QuestionAAssocier melangee(RandomGenerator hasard) {
        var ordreDesElements = melange(elements.size(), hasard);
        var ordreDesCibles = IntStream.range(0, cibles.size()).boxed().collect(Collectors.toList());
        if (forme == Forme.RELIER) {
            Collections.shuffle(ordreDesCibles, hasard);
        }
        return new QuestionAAssocier(id, forme, support, illustration,
                ordreDesElements.stream().map(elements::get).toList(),
                ordreDesCibles.stream().map(cibles::get).toList(),
                ordreDesElements.stream().map(i -> ordreDesCibles.indexOf(solution.get(i))).toList(),
                indice, explication);
    }

    private static List<Integer> melange(int taille, RandomGenerator hasard) {
        var rangs = IntStream.range(0, taille).boxed().collect(Collectors.toList());
        Collections.shuffle(rangs, hasard);
        return rangs;
    }
}
