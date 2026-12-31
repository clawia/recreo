package com.recreo.bootstrap;

import com.recreo.application.Bilan;
import com.recreo.application.Catalogue;
import com.recreo.application.Ecran;
import com.recreo.application.EcranMemory;
import com.recreo.domain.content.Jeu;
import com.recreo.domain.mechanic.Mecanique;
import com.recreo.domain.mechanic.MemoryEnCours;
import com.recreo.domain.mechanic.PlateauMemory;
import com.recreo.domain.mechanic.Question;
import com.recreo.domain.mechanic.QuestionAAssocier;
import com.recreo.domain.mechanic.QuestionADenombrer;
import com.recreo.domain.mechanic.QuestionASituer;
import com.recreo.domain.mechanic.QuestionASuite;
import com.recreo.domain.mechanic.QuestionEnCours;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.springframework.boot.test.context.TestComponent;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/** Affiche un item dans un état de R13, avec le gabarit du jeu. La porte reste dans les tests (ADR-0009). */
@TestComponent
@Controller
class ControleEcrans {

    /**
     * Les états de R13. L'indice n'existe pas quand une seule erreur révèle la réponse. PARTIEL, COMPLET, CHOISI
     * et TROUVE sont ceux d'un plateau ; les trois premiers n'existent que dans le navigateur : PARTIEL et COMPLET
     * partent de la page vide (ADR-0009), CHOISI de la page après une erreur, un élément choisi (P0610). MARQUE (dix
     * objets), REFUS et PAQUETS sont ceux d'une collection, dans le navigateur aussi. CURSEUR et CURSEUR_ERREUR sont
     * ceux d'une droite, posés dans le navigateur à chaque bout ; BOUTS est une erreur à chacun des bouts.
     */
    enum Etat { AVANT, PARTIEL, COMPLET, MARQUE, REFUS, PAQUETS, INDICE, CHOISI, TROUVE, REVELATION,
            CURSEUR, CURSEUR_ERREUR, BOUTS }

    private static final List<Etat> D_UN_PLATEAU = List.of(Etat.AVANT, Etat.PARTIEL, Etat.COMPLET, Etat.INDICE,
            Etat.CHOISI, Etat.TROUVE, Etat.REVELATION);
    /** Sous 4 cibles ou 4 textes, un plateau ne se révèle pas (P0503). */
    private static final List<Etat> SANS_REVELATION = D_UN_PLATEAU.subList(0, D_UN_PLATEAU.size() - 1);

    /** Les états d'un memory (R13). */
    enum EtatMemory { CACHE, UNE_CARTE, DEUX_DIFFERENTES, PAIRE_TROUVEE, AIDE, FIN }

    private record Servi(Jeu jeu, List<Question> questions) {
    }

    private final Map<String, Servi> jeux;

    ControleEcrans(Catalogue catalogue) {
        this.jeux = catalogue.jeux().stream()
                .collect(Collectors.toMap(Jeu::id, jeu -> new Servi(jeu, questions(jeu))));
    }

    /** Aucune pour un memory, dont le plateau n'est pas une question. */
    static List<Question> questions(Jeu jeu) {
        return jeu.mecanique() == Mecanique.MEMORY ? List.of() : jeu.paquet().source().questions(new Random(1));
    }

    /** Tous les plateaux d'un memory (R13). */
    static List<PlateauMemory> plateaux(Jeu jeu) {
        return jeu.paquet().source().toutes(new Random(1)).stream().map(PlateauMemory.class::cast).toList();
    }

    static List<Etat> etats(Question question) {
        if (question instanceof QuestionAAssocier plateau) {
            return plateau.cibles().size() < 4 ? SANS_REVELATION : D_UN_PLATEAU;
        }
        if (question instanceof QuestionASuite suite) {
            return JeuxJouablesTest.sansRevelation(suite) ? SANS_REVELATION : D_UN_PLATEAU;
        }
        if (question instanceof QuestionADenombrer) {
            return List.of(Etat.AVANT, Etat.MARQUE, Etat.REFUS, Etat.PAQUETS, Etat.INDICE, Etat.TROUVE,
                    Etat.REVELATION);
        }
        if (question instanceof QuestionASituer) {
            return List.of(Etat.AVANT, Etat.CURSEUR, Etat.INDICE, Etat.CURSEUR_ERREUR, Etat.BOUTS, Etat.TROUVE,
                    Etat.REVELATION);
        }
        return question.erreursAvantRevelation() > 1
                ? List.of(Etat.AVANT, Etat.INDICE, Etat.REVELATION)
                : List.of(Etat.AVANT, Etat.REVELATION);
    }

    @GetMapping("/controle/{jeu}/{rang}/{etat}")
    String item(@PathVariable String jeu, @PathVariable int rang, @PathVariable Etat etat, Model modele) {
        var servi = jeux.get(jeu);
        var question = servi.questions().get(rang);
        var enCours = QuestionEnCours.nouvelle(question);
        var fausses = JeuxJouablesTest.mauvaisesReponses(question);
        for (var reponse : fausses.subList(0, switch (etat) {
            case AVANT, PARTIEL, COMPLET, MARQUE, REFUS, PAQUETS, TROUVE, CURSEUR, BOUTS -> 0;
            case INDICE, CHOISI, CURSEUR_ERREUR -> 1;
            case REVELATION -> fausses.size();
        })) {
            enCours = enCours.repondre(reponse);
        }
        if (etat == Etat.BOUTS) {
            var situation = (QuestionASituer) question;
            enCours = enCours.repondre("0").repondre(String.valueOf(situation.graduations() - 1));
        }
        if (etat == Etat.TROUVE) {
            enCours = enCours.repondre(question.bonneReponse());
        }
        // Le pire en-tête : deux chiffres à l'avancement.
        modele.addAttribute("ecran",
                new Ecran(servi.jeu(), 10, 10, etat == Etat.REVELATION ? 2 : 3, enCours));
        modele.addAttribute("vue", "question");
        return "jeu/page";
    }

    @GetMapping("/controle/{jeu}/memory/{rang}/{etat}")
    String memory(@PathVariable String jeu, @PathVariable int rang, @PathVariable EtatMemory etat, Model modele) {
        var servi = jeux.get(jeu).jeu();
        var plateau = plateaux(servi).get(rang);
        modele.addAttribute("memory", EcranMemory.de(servi, jouer(plateau, etat)));
        modele.addAttribute("vue", "memory");
        return "jeu/page";
    }

    private static MemoryEnCours jouer(PlateauMemory plateau, EtatMemory etat) {
        final var memory = MemoryEnCours.nouveau(plateau);
        return switch (etat) {
            case CACHE -> memory;
            // La carte au texte le plus long.
            case UNE_CARTE -> memory.retourner(plusLongue(plateau));
            case DEUX_DIFFERENTES -> manquer(memory, plateau, 1);
            case PAIRE_TROUVEE -> trouver(memory, plateau, 1);
            // Une paire déjà dans la liste, puis l'aide avec deux cartes différentes.
            case AIDE -> manquer(trouver(memory, plateau, 1), plateau, MemoryEnCours.ESSAIS_AVANT_AIDE);
            case FIN -> trouver(memory, plateau, plateau.paires().size());
        };
    }

    private static int plusLongue(PlateauMemory plateau) {
        return IntStream.range(0, plateau.cartes().size()).boxed()
                .max(Comparator.comparingInt(carte -> plateau.cartes().get(carte).length())).orElseThrow();
    }

    private static MemoryEnCours trouver(MemoryEnCours memory, PlateauMemory plateau, int paires) {
        int trouvees = 0;
        for (int i = 0; i < plateau.cartes().size() && trouvees < paires; i++) {
            for (int j = i + 1; j < plateau.cartes().size() && !memory.trouvee(i); j++) {
                if (!memory.trouvee(j) && plateau.vontEnsemble(i, j)) {
                    memory = memory.retourner(i).retourner(j);
                    trouvees++;
                }
            }
        }
        return memory;
    }

    /** Des essais sans paire, en alternant deux couples de cartes cachées. */
    private static MemoryEnCours manquer(MemoryEnCours depart, PlateauMemory plateau, int essais) {
        var cachees = IntStream.range(0, plateau.cartes().size())
                .filter(carte -> depart.texte(carte).isEmpty()).boxed().toList();
        var couples = new ArrayList<int[]>();
        var prises = new ArrayList<Integer>();
        for (int i : cachees) {
            for (int j : cachees) {
                if (couples.size() < 2 && i < j && !prises.contains(i) && !prises.contains(j)
                        && !plateau.vontEnsemble(i, j)) {
                    couples.add(new int[] {i, j});
                    prises.add(i);
                    prises.add(j);
                }
            }
        }
        var memory = depart;
        for (int essai = 0; essai < essais; essai++) {
            var couple = couples.get(essai % couples.size());
            memory = memory.retourner(couple[0]).retourner(couple[1]);
        }
        return memory;
    }

    /** L'écran de fin avec toutes les questions du jeu à revoir. */
    @GetMapping("/controle/{jeu}/fin")
    String fin(@PathVariable String jeu, Model modele) {
        var servi = jeux.get(jeu);
        modele.addAttribute("bilan", new Bilan(servi.jeu(), 0, 10, servi.questions()));
        modele.addAttribute("vue", "fin");
        return "jeu/page";
    }
}
