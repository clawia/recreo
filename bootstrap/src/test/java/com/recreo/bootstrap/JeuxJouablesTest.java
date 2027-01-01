package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.recreo.adapters.content.CatalogueYaml;
import com.recreo.domain.content.Jeu;
import com.recreo.domain.content.Niveau;
import com.recreo.domain.mechanic.Illustration;
import com.recreo.domain.mechanic.Manche;
import com.recreo.domain.mechanic.Mecanique;
import com.recreo.domain.mechanic.MemoryEnCours;
import com.recreo.domain.mechanic.Mots;
import com.recreo.domain.mechanic.PlateauMemory;
import com.recreo.domain.mechanic.Question;
import com.recreo.domain.mechanic.QuestionAAssocier;
import com.recreo.domain.mechanic.QuestionAComposer;
import com.recreo.domain.mechanic.QuestionADenombrer;
import com.recreo.domain.mechanic.QuestionAOrdonner;
import com.recreo.domain.mechanic.QuestionASuite;
import com.recreo.domain.mechanic.Suite;
import com.recreo.domain.mechanic.QuestionADesignation;
import com.recreo.domain.mechanic.QuestionAChoix;
import com.recreo.domain.mechanic.QuestionASaisir;
import com.recreo.domain.mechanic.QuestionASituer;
import com.recreo.domain.mechanic.QuestionEnCours;
import com.recreo.domain.mechanic.QuestionEnCours.Etat;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

/** Joue tous les jeux servis, et des jeux fictifs qui emploient chaque clé affichée du schéma. */
class JeuxJouablesTest {

    static final List<Jeu> FICTIFS = new CatalogueYaml("/fictif").jeux();

    static Stream<Jeu> jeux() {
        return Stream.of(FICTIFS, new CatalogueYaml("/fictif-plateaux").jeux(),
                        new CatalogueYaml("/fictif-memory").jeux(), new CatalogueYaml("/fictif-suites").jeux(),
                        new CatalogueYaml("/fictif-denombrer").jeux(), new CatalogueYaml("/fictif-images").jeux(),
                        new CatalogueYaml("").jeux())
                .flatMap(List::stream);
    }

    static Stream<Jeu> jeuxAQuestions() {
        return jeux().filter(jeu -> jeu.mecanique() != Mecanique.MEMORY);
    }

    static Stream<Jeu> jeuxDeMemory() {
        return jeux().filter(jeu -> jeu.mecanique() == Mecanique.MEMORY);
    }

    /** M3g sur le contenu : chaque plateau se finit, en ne trouvant les paires qu'avec l'aide. */
    @ParameterizedTest
    @MethodSource("jeuxDeMemory")
    void chaqueMemorySeFinit(Jeu jeu) {
        for (var manche : jeu.paquet().source().toutes(new Random(1))) {
            var plateau = (PlateauMemory) manche;
            var memory = MemoryEnCours.nouveau(plateau);
            for (int i = 0; i < plateau.cartes().size(); i++) {
                for (int j = 0; j < plateau.cartes().size(); j++) {
                    if (plateau.vontEnsemble(i, j)) {
                        memory = memory.retourner(i).retourner(j);
                    }
                }
            }
            assertTrue(memory.toutTrouve(), jeu.paquet().id());
        }
    }

    /** S2-4 et S2-5 : entrées servies et matières, par mécanique et par niveau. */
    @ParameterizedTest
    @CsvSource({"ASSOCIER, CP, 8, 3", "ASSOCIER, CM1, 9, 3", "MEMORY, CP, 2, 2", "MEMORY, CM1, 3, 2"})
    void leCatalogueServiTientLesNombresDuSprint2(Mecanique mecanique, Niveau niveau, int entrees, int matieres) {
        var servis = new CatalogueYaml("").jeux().stream()
                .filter(jeu -> jeu.mecanique() == mecanique && jeu.paquet().descripteur().niveau() == niveau)
                .toList();
        assertTrue(servis.size() >= entrees, () -> "entrées : " + servis.size());
        var lues = servis.stream().map(jeu -> jeu.paquet().descripteur().matiere()).distinct().toList();
        assertTrue(lues.size() >= matieres, () -> "matières : " + lues);
    }

    /**
     * C4, sur les consignes neuves : une phrase, 12 mots au plus au CP, 20 au CM1 et au CM2. Sont neuves les consignes
     * des plateaux et toutes celles du CM2 (NV3).
     */
    @Test
    void chaqueConsigneNeuveEstUnePhraseCourte() {
        var servis = new CatalogueYaml("").jeux();
        assertFalse(servis.isEmpty());
        assertEquals(List.of(), consignesTropLongues(Stream.concat(servis.stream(), FICTIFS.stream()
                .filter(jeu -> jeu.paquet().descripteur().niveau() == Niveau.CM2)).toList()));
    }

    /** Cas fautif : 21 mots au CM2 sur un jeu à choix, 20 sont admis. */
    @Test
    void uneConsigneDe21MotsAuCm2EstVue() {
        var cm2 = FICTIFS.stream().filter(jeu -> jeu.id().equals("fictif-cm2")).findFirst().orElseThrow();
        for (int mots : new int[] {20, 21}) {
            var jeu = new Jeu("long", "Long", "mot ".repeat(mots).strip() + ".", Optional.empty(), cm2.mecanique(),
                    cm2.paquet(), 2);
            assertEquals(mots == 20 ? List.of() : List.of("long : 21 mots"), consignesTropLongues(List.of(jeu)));
        }
    }

    private static List<String> consignesTropLongues(List<Jeu> jeux) {
        var fautes = new ArrayList<String>();
        for (var jeu : jeux) {
            var niveau = jeu.paquet().descripteur().niveau();
            boolean plateau = jeu.mecanique() == Mecanique.ASSOCIER || jeu.mecanique() == Mecanique.MEMORY;
            if (!plateau && niveau != Niveau.CM2) {
                continue;
            }
            var consigne = jeu.consigne();
            long mots = Stream.of(consigne.split("[\\s\\u00a0]+"))
                    .filter(mot -> mot.matches(".*[\\p{L}\\p{N}].*")).count();
            int maximum = switch (niveau) {
                case CP -> 12;
                case CM1, CM2 -> 20;
            };
            if (mots > maximum) {
                fautes.add(jeu.id() + " : " + mots + " mots");
            }
            if (consigne.split("[.!?]+").length != 1) {
                fautes.add(jeu.id() + " : " + consigne);
            }
        }
        return fautes;
    }

    @Test
    void lesJeuxFictifsCouvrentTousLesNiveaux() {
        assertEquals(EnumSet.allOf(Niveau.class), FICTIFS.stream()
                .map(jeu -> jeu.paquet().descripteur().niveau()).collect(Collectors.toSet()));
    }

    @ParameterizedTest
    @MethodSource("jeuxAQuestions")
    void chaqueQuestionSeJoueJusquALaReponseEtJusquALaRevelation(Jeu jeu) {
        var toutes = jeu.paquet().source().questions(new Random(1));
        assertFalse(toutes.isEmpty(), jeu.id());
        for (var question : toutes) {
            String ou = jeu.paquet().id() + " " + question.id();
            var depart = QuestionEnCours.nouvelle(question);
            assertEquals(Etat.TROUVEE, depart.repondre(question.bonneReponse()).etat(), ou);

            var enCours = depart;
            for (var reponse : mauvaisesReponses(question)) {
                assertEquals(Etat.A_REPONDRE, enCours.etat(), ou);
                enCours = enCours.repondre(reponse);
                assertEquals(reponse, enCours.erreurs().getLast(), ou);
            }
            // Sous 4 cibles ou 4 textes, un plateau ne se révèle pas : il reste à le finir (P0503).
            boolean sansRevelation = question instanceof QuestionAAssocier plateau && plateau.cibles().size() < 4
                    || question instanceof QuestionASuite suite && sansRevelation(suite);
            assertEquals(sansRevelation ? Etat.A_REPONDRE : Etat.REVELEE, enCours.etat(), ou);
            if (sansRevelation) {
                assertEquals(Etat.TROUVEE, enCours.repondre(question.bonneReponse()).etat(), ou);
            }
        }
    }

    /** M9b sur tous les items de saisie : toute forme acceptée est juste, rien d'autre ne l'est. */
    @ParameterizedTest
    @MethodSource("jeuxAQuestions")
    void chaqueFormeAccepteeEstJusteEtElleSeule(Jeu jeu) {
        for (var question : jeu.paquet().source().questions(new Random(1))) {
            if (question instanceof QuestionASaisir saisie) {
                String ou = jeu.paquet().id() + " " + question.id();
                var formes = new ArrayList<>(saisie.formesAcceptees());
                formes.add(saisie.formeDeReference());
                formes.forEach(forme -> assertEquals(Etat.TROUVEE,
                        QuestionEnCours.nouvelle(saisie).repondre(forme).etat(), ou + " " + forme));
                var autres = new ArrayList<>(List.of("10-3", "je ne sais pas"));
                IntStream.rangeClosed(0, 20).mapToObj(String::valueOf)
                        .filter(nombre -> !formes.contains(nombre)).forEach(autres::add);
                autres.forEach(autre -> assertFalse(saisie.juste(autre), ou + " " + autre));
            }
        }
    }

    /** D10 : un dessin ou une reproduction que le contenu nomme est servi. */
    @ParameterizedTest
    @MethodSource("jeuxAQuestions")
    void chaqueImageNommeeExiste(Jeu jeu) {
        for (var question : jeu.paquet().source().questions(new Random(1))) {
            if (question instanceof QuestionAChoix choix) {
                for (var image : images(choix).toList()) {
                    var chemin = image.startsWith("oeuvre-")
                            ? "/static/oeuvres/" + image + ".jpg" : "/static/illustrations/" + image + ".svg";
                    assertNotNull(getClass().getResource(chemin), jeu.paquet().id() + " " + chemin);
                }
            }
        }
    }

    /** M1d et M8a : ni le titre ni la consigne ne nomment la machine ou une aventure. */
    @ParameterizedTest
    @MethodSource("jeux")
    void aucunTitreNeNommeLaMachineNiUneAventure(Jeu jeu) {
        var lu = (jeu.titre() + " " + jeu.consigne()).toLowerCase(Locale.FRENCH);
        assertFalse(lu.matches("(?s).*(bandit|manchot|jackpot|aventure).*"), jeu.id() + " : " + lu);
    }

    @ParameterizedTest
    @MethodSource("jeux")
    void unePartieNeRepetePasDeQuestion(Jeu jeu) {
        var source = jeu.paquet().source();
        var tirage = source.tirer(jeu.nombreDeManches(), new Random(1));
        int attendu = Math.min(jeu.nombreDeManches(), source.toutes(new Random(1)).size());
        assertEquals(attendu, tirage.size(), jeu.id());
        assertEquals(attendu, tirage.stream().map(Manche::id).distinct().count(), jeu.id());
    }

    /** Les images des jeux fictifs n'existent pas : seuls les jeux servis sont lus. */
    @Test
    void chaqueImageDUnJeuServiEstLivree() {
        var absentes = new CatalogueYaml("").jeux().stream()
                .filter(jeu -> jeu.mecanique() != Mecanique.MEMORY)
                .flatMap(jeu -> jeu.paquet().source().questions(new Random(1)).stream())
                .flatMap(JeuxJouablesTest::images)
                .distinct()
                .map(id -> id.startsWith("oeuvre-") ? "/static/oeuvres/" + id + ".jpg"
                        : "/static/illustrations/" + id + ".svg")
                .filter(chemin -> JeuxJouablesTest.class.getResource(chemin) == null)
                .toList();
        assertEquals(List.of(), absentes);
    }

    private static Stream<String> images(Question question) {
        return switch (question) {
            case QuestionAChoix choix -> Stream.concat(choix.illustration().stream(), choix.images().stream())
                    .map(Illustration::id);
            case QuestionADesignation designation -> Stream.of(designation.dessin().id());
            case QuestionASaisir saisie -> Stream.empty();
            case QuestionADenombrer collection -> Stream.empty();
            case QuestionASituer situation -> Stream.empty();
            case QuestionAComposer puzzle -> puzzle.illustration().stream().map(Illustration::id);
            case QuestionAOrdonner ordre -> Stream.empty();
            case QuestionAAssocier plateau -> Stream.concat(plateau.illustration().stream(),
                    plateau.elements().stream().flatMap(element -> element.image().stream())).map(Illustration::id);
            default -> throw new AssertionError("dire ici les images de " + question.getClass());
        };
    }

    @Test
    void lesClesFacultativesArriventJusquALaQuestion() {
        var cp = questions("cp-fictif");
        assertEquals(Optional.of("Dans loup, on entend le son ou."), cp.get(0).explication());
        assertEquals(Optional.of("Le mot est loup."), cp.get(0).texteAVoixHaute());
        assertEquals("Un animal assis.", cp.get(1).illustration().orElseThrow().texteAlternatif());
        assertEquals(Optional.of("arbre"), cp.get(2).partDesignee());
        assertEquals(List.of(false, false, false, true),
                cp.stream().map(QuestionAChoix::propositionsEnImages).toList());

        var cm1 = questions("cm1-fictif");
        assertEquals(List.of("loup", "carnivore"), cm1.get(0).tableau().orElseThrow().lignes().get(1));
        assertEquals(Optional.of("Léa prend son cartable et part à l'école."), cm1.get(1).texteSupport());
        assertEquals(Optional.empty(), cm1.get(0).indice(), "indicesNommentLaReponse");
    }

    private static List<QuestionAChoix> questions(String paquet) {
        return FICTIFS.stream().map(Jeu::paquet).filter(p -> p.id().equals(paquet)).findFirst().orElseThrow()
                .source().questions(new Random(1)).stream().map(QuestionAChoix.class::cast).toList();
    }

    /**
     * A1 et A9 : un mot à lire d'un paquet {@code mot-image} n'est écrit, au singulier ou au pluriel, dans aucun autre
     * paquet de CP ni dans les textes de son jeu ou d'un autre au catalogue. Ses distracteurs ne comptent pas.
     */
    @Test
    void aucunMotALireNEstEcritAilleursAuCp() {
        assertEquals(List.of(), motsEcritsAilleurs("", new CatalogueYaml("").jeux()));
    }

    /** Cas fautif : le mot d'un paquet est au pluriel dans la consigne d'un autre jeu. */
    @Test
    void unMotALireEcritAilleursEstVu() {
        var jeux = new ArrayList<>(new CatalogueYaml("/fictif-images").jeux());
        var autre = jeux.stream().filter(jeu -> jeu.id().equals("scene-fictive")).findFirst().orElseThrow();
        jeux.add(new Jeu("autre", "Autre", "Range les cabanes.", Optional.empty(), autre.mecanique(),
                autre.paquet(), 3));
        assertEquals(List.of("cabane dans le jeu autre"), motsEcritsAilleurs("/fictif-images", jeux));
    }

    private static List<String> motsEcritsAilleurs(String racine, List<Jeu> jeux) {
        var duCp = jeux.stream().filter(jeu -> jeu.paquet().descripteur().niveau() == Niveau.CP).toList();
        var fautes = new ArrayList<String>();
        for (var jeu : duCp) {
            for (var question : jeu.mecanique() == Mecanique.CHOIX
                    ? jeu.paquet().source().questions(new Random(1)) : List.<Question>of()) {
                // Seul un mot en images a des propositions dessinées qui ne sont pas des reproductions.
                if (!(question instanceof QuestionAChoix choix) || !choix.propositionsEnImages()
                        || choix.bonneReponse().startsWith("oeuvre-")) {
                    continue;
                }
                var mot = choix.enonce();
                for (var autre : duCp) {
                    var textes = autre.titre() + " " + autre.consigne() + " " + autre.consigneAdulte().orElse("");
                    if (ecrit(textes, mot)) {
                        fautes.add(mot + " dans le jeu " + autre.id());
                    }
                    if (!autre.paquet().id().equals(jeu.paquet().id())
                            && ecrit(paquetSansCommentaires(racine, autre.paquet().id()), mot)) {
                        fautes.add(mot + " dans le paquet " + autre.paquet().id());
                    }
                }
            }
        }
        return fautes.stream().distinct().toList();
    }

    private static boolean ecrit(String texte, String mot) {
        return Stream.of(mot, mot + "s", mot + "x").anyMatch(forme -> Mots.contient(texte, forme));
    }

    private static String paquetSansCommentaires(String racine, String id) {
        try (var flux = JeuxJouablesTest.class.getResourceAsStream(racine + "/contenu/" + id + ".yaml")) {
            return new String(flux.readAllBytes(), StandardCharsets.UTF_8).replaceAll("(?m)^\\s*#.*$", "");
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /** Juste assez de réponses fausses pour atteindre la révélation. */
    static List<String> mauvaisesReponses(Question question) {
        return switch (question) {
            case QuestionAChoix choix -> choix.propositions().stream()
                    .filter(proposition -> !choix.juste(proposition))
                    .limit(choix.erreursAvantRevelation()).toList();
            case QuestionADesignation designation -> designation.zones().stream()
                    .map(QuestionADesignation.Zone::id)
                    .filter(zone -> !designation.juste(zone))
                    .limit(designation.erreursAvantRevelation()).toList();
            case QuestionASituer situation -> IntStream.range(0, situation.graduations())
                    .mapToObj(String::valueOf)
                    .filter(rang -> !situation.juste(rang))
                    .limit(situation.erreursAvantRevelation()).toList();
            // Les deux nombres faux, avec les paquets faits.
            case QuestionADenombrer collection -> collection.propositions().stream()
                    .filter(nombre -> nombre != collection.nombre())
                    .map(nombre -> QuestionADenombrer.reponse(nombre,
                            QuestionADenombrer.emplacements(collection.bonneReponse())))
                    .toList();
            // M9k : 20 lettres larges, le pire cas du contrôle d'écran.
            case QuestionASaisir saisie -> Stream.of("m", "w", "o").map(lettre -> lettre.repeat(20)).toList();
            // Chaque cible juste décalée de 1, 2 puis 3 rangs : la réponse est fausse et jamais ignorée.
            case QuestionAAssocier plateau -> IntStream
                    .rangeClosed(1, Math.min(Question.ERREURS_AU_PLUS, plateau.cibles().size() - 1))
                    .mapToObj(pas -> plateau.solution().stream()
                            .map(rang -> String.valueOf((rang + pas) % plateau.cibles().size()))
                            .collect(Collectors.joining(" ")))
                    .toList();
            case QuestionASuite suite -> seTromper(QuestionEnCours.nouvelle(suite),
                    (int) Math.min(Question.ERREURS_AU_PLUS, textesDifferents(suite) - 1)).orElseThrow();
            default -> throw new AssertionError("dire ici comment se tromper sur " + question.getClass());
        };
    }

    static boolean sansRevelation(QuestionASuite suite) {
        return textesDifferents(suite) <= Question.ERREURS_AU_PLUS;
    }

    private static long textesDifferents(QuestionASuite suite) {
        return suite.suite().tuiles().stream().distinct().count();
    }

    /**
     * {@code restantes} erreurs de plus, chacune avec le moins de places justes (ADR-0013). Quand la première
     * trouvée ne laisse plus assez d'erreurs possibles, les suivantes sont essayées.
     */
    private static Optional<List<String>> seTromper(QuestionEnCours encours, int restantes) {
        if (restantes == 0) {
            return Optional.of(encours.erreurs());
        }
        var suite = ((QuestionASuite) encours.question()).suite();
        return IntStream.range(suite.acquises(encours.erreurs()).size(), suite.attendue().size())
                .boxed()
                .flatMap(justes -> reponses(suite, encours.erreurs(), List.of(), justes))
                .map(reponse -> seTromper(encours.repondre(reponse), restantes - 1))
                .flatMap(Optional::stream)
                .findFirst();
    }

    /** Les réponses recevables qui complètent {@code prises} avec exactement {@code justes} places justes de plus. */
    private static Stream<String> reponses(Suite suite, List<String> erreurs, List<Integer> prises, int justes) {
        int place = prises.size();
        if (place == suite.attendue().size()) {
            return justes == 0
                    ? Stream.of(prises.stream().map(String::valueOf).collect(Collectors.joining(" ")))
                    : Stream.empty();
        }
        boolean acquise = suite.acquises(erreurs).contains(place);
        var essayes = new HashSet<String>();
        return IntStream.range(0, suite.tuiles().size()).boxed()
                .filter(rang -> !prises.contains(rang))
                // Deux tuiles de même texte donnent la même réponse.
                .filter(rang -> essayes.add(suite.tuiles().get(rang)))
                .flatMap(rang -> {
                    boolean juste = suite.tuiles().get(rang).equals(suite.attendue().get(place));
                    boolean permise = acquise ? juste : !suite.refusees(rang, erreurs).contains(place);
                    if (!permise || juste && justes == 0) {
                        return Stream.empty();
                    }
                    var suivantes = new ArrayList<>(prises);
                    suivantes.add(rang);
                    return reponses(suite, erreurs, suivantes, juste ? justes - 1 : justes);
                });
    }
}
