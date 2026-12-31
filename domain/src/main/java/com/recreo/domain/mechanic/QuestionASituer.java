package com.recreo.domain.mechanic;

import java.util.List;
import java.util.Optional;
import java.util.random.RandomGenerator;

/**
 * Un nombre à placer sur une droite graduée. La réponse est le rang d'une graduation, à partir de 0.
 *
 * @param reperes les nombres écrits sous la droite, le premier et le dernier en sont les bouts
 * @param pas l'écart entre deux graduations
 */
public record QuestionASituer(
        String id,
        List<String> reperes,
        String pas,
        String nombre,
        Optional<String> explication) implements Question {

    private static final int REPERES_AU_MOINS = 2;
    private static final int REPERES_AU_PLUS = 3;
    /** M7a et M7b. */
    private static final int GRADUATIONS_AU_PLUS = 11;

    public QuestionASituer {
        reperes = List.copyOf(reperes);
        if (reperes.size() < REPERES_AU_MOINS || reperes.size() > REPERES_AU_PLUS) {
            throw new IllegalArgumentException("il faut deux ou trois repères : " + reperes);
        }
        var ecart = Nombre.lire(pas);
        if (ecart.numerateur().signum() == 0) {
            throw new IllegalArgumentException("le pas est nul");
        }
        var valeurs = reperes.stream().map(Nombre::lire).toList();
        for (int i = 1; i < valeurs.size(); i++) {
            if (valeurs.get(i).compareTo(valeurs.get(i - 1)) <= 0) {
                throw new IllegalArgumentException("les repères doivent croître : " + reperes);
            }
        }
        var debut = valeurs.getFirst();
        var parts = valeurs.getLast().moins(debut).divisePar(ecart);
        if (parts.compareTo(Nombre.lire(String.valueOf(GRADUATIONS_AU_PLUS - 1))) > 0) {
            throw new IllegalArgumentException(
                    "plus de " + GRADUATIONS_AU_PLUS + " graduations : " + reperes + " de " + pas + " en " + pas);
        }
        for (var repere : valeurs) {
            if (!repere.moins(debut).divisePar(ecart).entier()) {
                throw new IllegalArgumentException("un repère n'est pas sur une graduation : " + reperes);
            }
        }
        var valeur = Nombre.lire(nombre);
        var rang = valeur.moins(debut).divisePar(ecart);
        if (!rang.entier() || valeur.compareTo(debut) < 0 || valeur.compareTo(valeurs.getLast()) > 0) {
            throw new IllegalArgumentException("'" + nombre + "' n'est pas sur une graduation");
        }
        if (valeurs.contains(valeur)) {
            throw new IllegalArgumentException("'" + nombre + "' est déjà écrit : c'est un repère");
        }
    }

    public Nombre valeur() {
        return Nombre.lire(nombre);
    }

    public int graduations() {
        return rang(Nombre.lire(reperes.getLast())) + 1;
    }

    /** Le rang de la graduation d'un nombre écrit, à partir de 0. */
    public int rang(String ecrit) {
        return rang(Nombre.lire(ecrit));
    }

    private int rang(Nombre valeur) {
        return valeur.moins(Nombre.lire(reperes.getFirst())).divisePar(Nombre.lire(pas)).numerateur().intValueExact();
    }

    @Override
    public String enonce() {
        return nombre;
    }

    /** M7d : il dépend de la dernière réponse, voir {@link #indice(List)}. */
    @Override
    public Optional<String> indice() {
        return Optional.empty();
    }

    /** M7l. */
    @Override
    public Optional<String> indice(List<String> erreurs) {
        if (erreurs.isEmpty()) {
            return Optional.empty();
        }
        boolean aDroite = Integer.parseInt(erreurs.getLast()) < rang(valeur());
        return Optional.of("Le nombre à placer est plus à " + (aDroite ? "droite." : "gauche."));
    }

    @Override
    public Optional<String> texteAVoixHaute() {
        return Optional.empty();
    }

    @Override
    public String bonneReponse() {
        return String.valueOf(rang(valeur()));
    }

    @Override
    public Optional<String> reponseAPlacer() {
        return Optional.empty();
    }

    @Override
    public boolean recevable(String reponse, List<String> erreurs) {
        for (int i = 0; i < graduations(); i++) {
            if (String.valueOf(i).equals(reponse)) {
                return !erreurs.contains(reponse);
            }
        }
        return false;
    }

    @Override
    public boolean juste(String reponse) {
        return bonneReponse().equals(reponse);
    }

    @Override
    public int erreursAvantRevelation() {
        return Math.min(ERREURS_AU_PLUS, graduations() - 1);
    }

    @Override
    public QuestionASituer melangee(RandomGenerator hasard) {
        return this;
    }
}
