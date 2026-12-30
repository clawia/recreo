package com.recreo.bootstrap;

import com.recreo.application.Bilan;
import com.recreo.application.Catalogue;
import com.recreo.application.Ecran;
import com.recreo.domain.content.Jeu;
import com.recreo.domain.mechanic.Question;
import com.recreo.domain.mechanic.QuestionAAssocier;
import com.recreo.domain.mechanic.QuestionEnCours;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;
import org.springframework.boot.test.context.TestComponent;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/** Affiche un item dans un état de R13, avec le gabarit du jeu. La porte reste dans les tests (ADR-0007). */
@TestComponent
@Controller
class ControleEcrans {

    /**
     * Les états de R13. L'indice n'existe pas quand une seule erreur révèle la réponse. PARTIEL, COMPLET, CHOISI
     * et TROUVE sont ceux d'un plateau ; les trois premiers n'existent que dans le navigateur : PARTIEL et COMPLET
     * partent de la page vide (ADR-0007), CHOISI de la page après une erreur, un élément choisi (P0610).
     */
    enum Etat { AVANT, PARTIEL, COMPLET, INDICE, CHOISI, TROUVE, REVELATION }

    private record Servi(Jeu jeu, List<Question> questions) {
    }

    private final Map<String, Servi> jeux;

    ControleEcrans(Catalogue catalogue) {
        this.jeux = catalogue.jeux().stream()
                .collect(Collectors.toMap(Jeu::id, jeu -> new Servi(jeu, questions(jeu))));
    }

    static List<Question> questions(Jeu jeu) {
        return jeu.paquet().source().questions(new Random(1));
    }

    static List<Etat> etats(Question question) {
        if (question instanceof QuestionAAssocier plateau) {
            // Sous 4 cibles, un plateau ne se révèle pas (P0503).
            return plateau.cibles().size() < 4
                    ? List.of(Etat.AVANT, Etat.PARTIEL, Etat.COMPLET, Etat.INDICE, Etat.CHOISI, Etat.TROUVE)
                    : List.of(Etat.values());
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
            case AVANT, PARTIEL, COMPLET, TROUVE -> 0;
            case INDICE, CHOISI -> 1;
            case REVELATION -> fausses.size();
        })) {
            enCours = enCours.repondre(reponse);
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

    /** L'écran de fin avec toutes les questions du jeu à revoir. */
    @GetMapping("/controle/{jeu}/fin")
    String fin(@PathVariable String jeu, Model modele) {
        var servi = jeux.get(jeu);
        modele.addAttribute("bilan", new Bilan(servi.jeu(), 0, 10, servi.questions()));
        modele.addAttribute("vue", "fin");
        return "jeu/page";
    }
}
