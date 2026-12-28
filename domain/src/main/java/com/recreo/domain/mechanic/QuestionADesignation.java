package com.recreo.domain.mechanic;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.random.RandomGenerator;

/**
 * Toucher un endroit d'un dessin. Une réponse est l'identifiant d'une zone.
 *
 * @param zones dans l'ordre du paquet, qui est celui du clavier (M10j)
 */
public record QuestionADesignation(
        String id,
        String enonce,
        Illustration dessin,
        List<Zone> zones,
        String bonneReponse,
        Optional<String> indice) implements Question {

    /** En pourcentages du dessin. */
    public record Cadre(double x, double y, double largeur, double hauteur) {

        public Cadre {
            if (x < 0 || y < 0 || largeur <= 0 || hauteur <= 0 || x + largeur > 100 || y + hauteur > 100) {
                throw new IllegalArgumentException("cadre hors du dessin : " + x + ", " + y);
            }
        }

        boolean recouvre(Cadre autre) {
            return x < autre.x + autre.largeur && autre.x < x + largeur
                    && y < autre.y + autre.hauteur && autre.y < y + hauteur;
        }
    }

    /** @param libelle le nom accessible de la zone, écrit sous le dessin une fois la question finie */
    public record Zone(String id, String libelle, Cadre cadre) {
    }

    public QuestionADesignation {
        zones = List.copyOf(zones);
        if (zones.size() < 2 || zones.stream().map(Zone::id).distinct().count() != zones.size()) {
            throw new IllegalArgumentException("il faut au moins deux zones, d'identifiants différents");
        }
        for (int i = 0; i < zones.size(); i++) {
            for (int j = i + 1; j < zones.size(); j++) {
                if (zones.get(i).cadre().recouvre(zones.get(j).cadre())) {
                    throw new IllegalArgumentException(
                            "les zones " + zones.get(i).id() + " et " + zones.get(j).id() + " se recouvrent");
                }
            }
        }
        var bonne = bonneReponse;
        var juste = zones.stream().filter(zone -> zone.id().equals(bonne)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("la bonne zone '" + bonne + "' n'existe pas"));
        // M10k : ni l'indice ne donne la réponse, ni le texte alternatif ne nomme une zone.
        if (indice.filter(texte -> contient(texte, juste.libelle())).isPresent()) {
            throw new IllegalArgumentException("l'indice contient le libellé de la bonne zone");
        }
        for (var zone : zones) {
            if (contient(dessin.texteAlternatif(), zone.libelle())) {
                throw new IllegalArgumentException("le texte alternatif nomme la zone " + zone.id());
            }
        }
    }

    private static boolean contient(String texte, String libelle) {
        return texte.toLowerCase(Locale.FRENCH).contains(libelle.toLowerCase(Locale.FRENCH));
    }

    @Override
    public Optional<Illustration> illustration() {
        return Optional.of(dessin);
    }

    public Zone bonneZone() {
        return zones.stream().filter(zone -> zone.id().equals(bonneReponse)).findFirst().orElseThrow();
    }

    /** Un identifiant de zone ne s'écrit jamais dans l'énoncé. */
    @Override
    public Optional<String> reponseAPlacer() {
        return Optional.empty();
    }

    @Override
    public Optional<String> explication() {
        return Optional.empty();
    }

    @Override
    public Optional<String> texteAVoixHaute() {
        return Optional.empty();
    }

    @Override
    public boolean recevable(String reponse, List<String> erreurs) {
        return zones.stream().anyMatch(zone -> zone.id().equals(reponse)) && !erreurs.contains(reponse);
    }

    @Override
    public boolean juste(String reponse) {
        return bonneReponse.equals(reponse);
    }

    @Override
    public int erreursAvantRevelation() {
        return Math.min(ERREURS_AU_PLUS, zones.size() - 1);
    }

    /** Rien n'est tiré au hasard : les zones sont à leur place sur le dessin. */
    @Override
    public QuestionADesignation melangee(RandomGenerator hasard) {
        return this;
    }
}
