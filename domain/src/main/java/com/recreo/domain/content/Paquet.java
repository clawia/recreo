package com.recreo.domain.content;

import com.recreo.domain.mechanic.Nombre;
import com.recreo.domain.mechanic.PlateauMemory;
import com.recreo.domain.mechanic.QuestionAAssocier;
import com.recreo.domain.mechanic.QuestionAComposer;
import com.recreo.domain.mechanic.QuestionADesignation;
import com.recreo.domain.mechanic.QuestionADenombrer;
import com.recreo.domain.mechanic.QuestionAOrdonner;
import com.recreo.domain.mechanic.QuestionASaisir;
import com.recreo.domain.mechanic.QuestionASituer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public record Paquet(String id, Descripteur descripteur, List<String> lignesDeReferentiel, Source source) {

    private static final int VALEURS_A_PLACER_AU_MOINS = 7;

    /** Bouts et pas des seules droites du CP (M7a). */
    private static final List<List<Nombre>> DROITES_DU_CP = Stream.of(
                    List.of("0", "10", "1"), List.of("10", "20", "1"), List.of("0", "100", "10"))
            .map(droite -> droite.stream().map(Nombre::lire).toList())
            .toList();

    /** Les bornes d'un plateau changent avec le niveau, que la mécanique ignore (ADR-0008). */
    public Paquet {
        var niveau = descripteur.niveau();
        // NV1 : chaque niveau est nommé, aucun n'hérite d'une borne parce qu'il n'est pas le CP.
        boolean cp = switch (niveau) {
            case CP -> true;
            case CM1, CM2 -> false;
        };
        var collections = new ArrayList<QuestionADenombrer>();
        var situations = new ArrayList<QuestionASituer>();
        for (var manche : source.toutes(new Random(0))) {
            String ou = id + " " + manche.id() + " : ";
            // NV4 : un refus nomme le niveau du paquet.
            String auNiveau = ou + "au " + niveau + ", ";
            // M9 et M10 ne sont ouvertes qu'au CP.
            if (!cp && (manche instanceof QuestionASaisir || manche instanceof QuestionADesignation)) {
                throw new IllegalArgumentException(ou + "au " + niveau + ", ni saisie ni désignation");
            }
            if (manche instanceof QuestionAAssocier plateau) {
                if (plateau.forme() == QuestionAAssocier.Forme.CLASSER) {
                    // M2a
                    borner(auNiveau + "catégories", plateau.cibles().size(), 2, cp ? 3 : 4);
                    borner(auNiveau + "éléments à classer", plateau.elements().size(), cp ? 4 : 6, cp ? 6 : 8);
                } else {
                    // M2b
                    borner(auNiveau + "paires à relier", plateau.elements().size(), 2, cp ? 4 : 6);
                }
            } else if (manche instanceof PlateauMemory memory) {
                // M3a
                borner(auNiveau + "paires d'un memory", memory.paires().size(), cp ? 4 : 6, cp ? 6 : 8);
            } else if (manche instanceof QuestionAOrdonner ordre) {
                // M5a, l'élément en trop d'une phrase compris.
                int elements = ordre.suite().tuiles().size();
                if (ordre.type() == QuestionAOrdonner.Type.RANGEMENT) {
                    borner(auNiveau + "éléments à ranger", elements, cp ? 3 : 4, cp ? 5 : 6);
                } else {
                    borner(auNiveau + "éléments d'une phrase", elements, cp ? 3 : 4, cp ? 6 : 7);
                    borner(auNiveau + "élément en trop", elements - ordre.suite().attendue().size(), 0, 1);
                }
            } else if (manche instanceof QuestionAComposer puzzle) {
                verifierLePuzzle(auNiveau, puzzle, cp);
            } else if (manche instanceof QuestionADenombrer collection) {
                collections.add(collection);
            } else if (manche instanceof QuestionASituer situation) {
                situations.add(situation);
            }
        }
        if (!collections.isEmpty()) {
            verifierLesCollections(id + " : au " + niveau + ", ", collections, cp);
        }
        if (!situations.isEmpty()) {
            verifierLesDroites(id + " : ", situations, niveau);
        }
    }

    /** M11a et M11h sur tout le paquet. */
    private static void verifierLesCollections(String ou, List<QuestionADenombrer> collections, boolean cp) {
        if (!cp) {
            throw new IllegalArgumentException(ou + "on ne dénombre qu'au CP");
        }
        borner(ou + "collections", collections.size(), 3, 4);
        borner(ou + "collections au-delà de 60",
                (int) collections.stream().filter(c -> c.nombre() > 60).count(), 1, 2);
        borner(ou + "objets en tout", collections.stream().mapToInt(QuestionADenombrer::nombre).sum(), 0, 200);
        var visees = collections.stream()
                .flatMap(c -> c.propositions().stream().filter(p -> p != c.nombre())
                        .map(p -> QuestionADenombrer.erreur(c.nombre(), p)))
                .distinct().count();
        if (visees != QuestionADenombrer.Erreur.values().length) {
            throw new IllegalArgumentException(ou + "chaque erreur de comptage sert au moins une fois");
        }
    }

    /** M7a, M7b, M7f et M7q sur tout le paquet. */
    private static void verifierLesDroites(String ou, List<QuestionASituer> situations, Niveau niveau) {
        situations.forEach(situation -> verifierLeNiveau(ou + situation.id() + " : ", situation, niveau));
        var valeurs = situations.stream().map(QuestionASituer::valeur).distinct().count();
        if (valeurs < VALEURS_A_PLACER_AU_MOINS) {
            throw new IllegalArgumentException(ou + "au " + niveau + ", valeurs différentes à placer : " + valeurs + ", il en faut "
                    + VALEURS_A_PLACER_AU_MOINS);
        }
        // Une droite se reconnaît à ses repères et à son pas, quelle que soit leur écriture.
        var droites = situations.stream().collect(Collectors.groupingBy(
                s -> List.of(s.reperes().stream().map(Nombre::lire).toList(), Nombre.lire(s.pas()))));
        var enFractions = new ArrayList<QuestionASituer>();
        for (var droite : droites.values()) {
            if (droite.stream().map(QuestionASituer::valeur).distinct().count() < droite.size()) {
                throw new IllegalArgumentException(ou + "au " + niveau + ", deux nombres de même valeur sur une même droite : "
                        + droite.stream().map(QuestionASituer::nombre).toList());
            }
            if (droite.stream().anyMatch(s -> Nombre.ecritEnFraction(s.pas()) || Nombre.ecritEnFraction(s.nombre()))) {
                enFractions.addAll(droite);
            }
        }
        if (!enFractions.isEmpty()) {
            verifierLesFractions(ou, enFractions, niveau);
        }
    }

    private static void verifierLeNiveau(String ou, QuestionASituer situation, Niveau niveau) {
        var debut = Nombre.lire(situation.reperes().getFirst());
        var fin = Nombre.lire(situation.reperes().getLast());
        var pas = Nombre.lire(situation.pas());
        switch (niveau) {
            case CP -> {
                if (!DROITES_DU_CP.contains(List.of(debut, fin, pas))) {
                    throw new IllegalArgumentException(ou
                            + "au CP, la droite va de 0 à 10 ou de 10 à 20 de 1 en 1, ou de 0 à 100 de 10 en 10");
                }
            }
            case CM1, CM2 -> {
                if (!pas.entier() && !pas.equals(Nombre.lire("0,1")) && !Nombre.ecritEnFraction(situation.pas())) {
                    throw new IllegalArgumentException(
                            ou + "au " + niveau + ", le pas est un entier, 0,1 ou une fraction");
                }
            }
        }
    }

    private static void verifierLesFractions(String ou, List<QuestionASituer> situations, Niveau niveau) {
        var denominateurs = new HashSet<Integer>();
        int autresQueLesParts = 0;
        for (var situation : situations) {
            var bouts = List.of(Nombre.lire(situation.reperes().getFirst()),
                    Nombre.lire(situation.reperes().getLast()));
            if (!bouts.equals(List.of(Nombre.lire("0"), Nombre.lire("1")))
                    || !Nombre.ecritEnFraction(situation.nombre())) {
                throw new IllegalArgumentException(ou + situation.id() + " : au " + niveau
                        + ", une droite en fractions va de 0 à 1 et ne place que des fractions");
            }
            var nombre = situation.nombre();
            int denominateur = Integer.parseInt(nombre.substring(nombre.indexOf('/') + 1));
            denominateurs.add(denominateur);
            if (denominateur != situation.graduations() - 1) {
                autresQueLesParts++;
            }
        }
        if (denominateurs.size() < 3) {
            throw new IllegalArgumentException(ou + "au " + niveau + ", il faut au moins 3 dénominateurs écrits : " + denominateurs);
        }
        if (3 * autresQueLesParts < situations.size()) {
            throw new IllegalArgumentException(ou + "au " + niveau + ", dans un tiers des questions au moins, le dénominateur n'est pas "
                    + "le nombre de parts : " + autresQueLesParts + " sur " + situations.size());
        }
    }

    /** M4a, M4b et M4e. */
    private static void verifierLePuzzle(String ou, QuestionAComposer puzzle, boolean cp) {
        int aPlacer = puzzle.suite().attendue().size();
        int tuiles = puzzle.suite().tuiles().size();
        borner(ou + "tuiles en trop", tuiles - aPlacer, cp ? 0 : 1, cp ? 1 : 2);
        borner(ou + "tuiles du mot", cp ? tuiles : aPlacer, cp ? 2 : 3, cp ? 5 : 8);
        if (cp) {
            // P0760 : avec une seule, l'enfant choisit un graphème, il n'écrit pas un mot.
            borner(ou + "tuiles à placer", aPlacer, 2, tuiles);
        }
        if (cp && puzzle.illustration().isEmpty() && puzzle.texteAVoixHaute().isEmpty()) {
            throw new IllegalArgumentException(ou + "le mot est donné par une image ou par texteAVoixHaute");
        }
        if (!cp && puzzle.definition().isEmpty()) {
            throw new IllegalArgumentException(ou + "le mot est donné par un énoncé");
        }
    }

    private static void borner(String quoi, int nombre, int auMoins, int auPlus) {
        if (nombre < auMoins || nombre > auPlus) {
            throw new IllegalArgumentException(quoi + " : " + nombre + ", il en faut " + auMoins + " à " + auPlus);
        }
    }
}
