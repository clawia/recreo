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

    /** DC7. */
    private static final List<Nombre> PAS_A_VIRGULE_DU_CM2 =
            Stream.of("0,1", "0,01", "0,001").map(Nombre::lire).toList();

    /** DC8 : les dénominateurs d'une fraction placée sur un pas à virgule. */
    private static final List<String> DENOMINATEURS_DECIMAUX = List.of("10", "100", "1000");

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
            // M9 et M10 sont ouvertes au CP. P1681 : au CM1, M9 l'est pour une réponse en chiffres.
            boolean nombreAuCm1 = niveau == Niveau.CM1 && manche instanceof QuestionASaisir saisie
                    && QuestionASaisir.clavierNumerique(List.of(saisie));
            if (!cp && !nombreAuCm1
                    && (manche instanceof QuestionASaisir || manche instanceof QuestionADesignation)) {
                throw new IllegalArgumentException(auNiveau + (niveau == Niveau.CM1
                        ? "ni saisie d'un mot ni désignation" : "ni saisie ni désignation"));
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

    /** M7a, M7b, M7f, M7q et DC1 à DC8 (ADR-0018) sur tout le paquet. */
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
        if (niveau == Niveau.CM2) {
            // DC8 : une fraction placée sur un pas à virgule ne compte ni dans DC5 ni dans DC6.
            var surPasEnFraction = situations.stream().filter(s -> Nombre.ecritEnFraction(s.pas())).toList();
            if (!surPasEnFraction.isEmpty()) {
                verifierLesDenominateurs(ou, surPasEnFraction, niveau);
                verifierAuDelaDeUn(ou, surPasEnFraction);
            }
        } else if (!enFractions.isEmpty()) {
            enFractions.forEach(situation -> verifierDeZeroAUn(ou, situation, niveau));
            verifierLesDenominateurs(ou, enFractions, niveau);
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
            case CM1 -> {
                if (!pas.entier() && !pas.equals(Nombre.lire("0,1")) && !Nombre.ecritEnFraction(situation.pas())) {
                    throw new IllegalArgumentException(
                            ou + "au " + niveau + ", le pas est un entier, 0,1 ou une fraction");
                }
            }
            case CM2 -> verifierLaDroiteDuCm2(ou + "au " + niveau + ", ", situation);
        }
    }

    /** DC1 à DC4, DC7 et DC8. La forme d'une droite se lit sur l'écriture de son pas, pas sur sa valeur. */
    private static void verifierLaDroiteDuCm2(String ou, QuestionASituer situation) {
        var pas = situation.pas();
        var reperes = situation.reperes();
        var nombre = situation.nombre();
        if (Nombre.ecritEnFraction(pas)) {
            // DC2. b <= 10 découle de DC3 et des 11 graduations.
            if (!pas.startsWith("1/") || Integer.parseInt(pas.substring(2)) < 2) {
                throw new IllegalArgumentException(ou + "le pas en fraction s'écrit 1/b, b de 2 à 10");
            }
            if (Nombre.lire(reperes.getFirst()).numerateur().signum() != 0
                    || !reperes.stream().allMatch(Paquet::ecritEnEntier)) {
                throw new IllegalArgumentException(
                        ou + "une droite en fractions part de 0 et ses repères s'écrivent en entiers");
            }
            if (!Nombre.ecritEnFraction(nombre)) {
                throw new IllegalArgumentException(
                        ou + "sur une droite en fractions, les nombres s'écrivent en fractions");
            }
        } else if (pas.contains(",")) {
            if (!PAS_A_VIRGULE_DU_CM2.contains(Nombre.lire(pas))) {
                throw new IllegalArgumentException(ou + "le pas à virgule est 0,1, 0,01 ou 0,001");
            }
            boolean nombreAdmis = !Nombre.ecritEnFraction(nombre)
                    || DENOMINATEURS_DECIMAUX.contains(nombre.substring(nombre.indexOf('/') + 1));
            if (reperes.stream().anyMatch(Nombre::ecritEnFraction) || !nombreAdmis) {
                throw new IllegalArgumentException(ou + "avec un pas à virgule, les repères s'écrivent en entiers ou à "
                        + "virgule, et les nombres aussi ou en fraction sur 10, 100 ou 1 000");
            }
        } else if (!reperes.stream().allMatch(Paquet::ecritEnEntier) || !ecritEnEntier(nombre)) {
            throw new IllegalArgumentException(ou + "avec un pas entier, repères et nombres s'écrivent en entiers");
        }
    }

    private static boolean ecritEnEntier(String nombre) {
        return !Nombre.ecritEnFraction(nombre) && !nombre.contains(",");
    }

    /** M7q, au CM1. */
    private static void verifierDeZeroAUn(String ou, QuestionASituer situation, Niveau niveau) {
        var bouts = List.of(Nombre.lire(situation.reperes().getFirst()),
                Nombre.lire(situation.reperes().getLast()));
        if (!bouts.equals(List.of(Nombre.lire("0"), Nombre.lire("1")))
                || !Nombre.ecritEnFraction(situation.nombre())) {
            throw new IllegalArgumentException(ou + situation.id() + " : au " + niveau
                    + ", une droite en fractions va de 0 à 1 et ne place que des fractions");
        }
    }

    /** M7q, et DC6 au CM2. Les nombres sont écrits en fractions. */
    private static void verifierLesDenominateurs(String ou, List<QuestionASituer> situations, Niveau niveau) {
        var denominateurs = new HashSet<Integer>();
        int autresQueLesParts = 0;
        for (var situation : situations) {
            var nombre = situation.nombre();
            int denominateur = Integer.parseInt(nombre.substring(nombre.indexOf('/') + 1));
            denominateurs.add(denominateur);
            // P1491 : les parts de l'unité, pas celles de toute la droite.
            var partsDeLUnite = Nombre.lire("1").divisePar(Nombre.lire(situation.pas()));
            if (!partsDeLUnite.equals(Nombre.lire(String.valueOf(denominateur)))) {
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

    /** DC5. */
    private static void verifierAuDelaDeUn(String ou, List<QuestionASituer> situations) {
        var un = Nombre.lire("1");
        long auDela = situations.stream().filter(s -> s.valeur().compareTo(un) > 0).count();
        if (3 * auDela < situations.size()) {
            throw new IllegalArgumentException(ou + "au CM2, sur les droites en fractions, un tiers des questions au moins "
                    + "place un nombre supérieur à 1 : " + auDela + " sur " + situations.size());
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
