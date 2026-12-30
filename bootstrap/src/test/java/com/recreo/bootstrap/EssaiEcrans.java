package com.recreo.bootstrap;

import java.util.List;
import org.springframework.boot.test.context.TestComponent;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

/** Écrans d'essai bâtis sur le gabarit commun. La porte reste dans les tests (ADR-0009). */
@TestComponent
@Controller
class EssaiEcrans {

    /** Image de 300 x 600 : plus haute que la place qu'elle a. */
    private static final String IMAGE = "data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' "
            + "width='300' height='600'%3E%3Crect width='300' height='600' fill='gray'/%3E%3C/svg%3E";

    private static final List<String> COURTES = List.of("vingt", "dix-huit", "trente deux");

    @GetMapping("/essai/{cas}")
    String ecran(@PathVariable String cas, Model modele) {
        var disposition = "choix";
        var propositions = COURTES;
        var etats = List.of("ouverte", "ouverte", "ouverte");
        String verdict = null;
        switch (cas) {
            case "rouleaux-ligne" -> {
                disposition = "rouleaux rouleaux--ligne rouleaux--arrivee";
                propositions = List.of("20", "18", "1000");
            }
            case "rouleaux-colonne" -> disposition = "rouleaux rouleaux--arrivee";
            case "erreur" -> {
                disposition = "rouleaux";
                etats = List.of("essayee", "ouverte", "ouverte");
                verdict = "faux";
            }
            case "revelation" -> {
                propositions = List.of("Auvergne-Rhône-Alpes", "quatre-vingt-douze",
                        "parce que l'eau peut abîmer l'intérieur du téléphone");
                etats = List.of("essayee", "juste", "fermee");
                verdict = "revele";
            }
            case "juste" -> {
                etats = List.of("juste", "fermee", "fermee");
                verdict = "juste";
            }
            default -> { }
        }
        modele.addAttribute("cas", cas);
        modele.addAttribute("disposition", disposition);
        modele.addAttribute("propositions", propositions);
        modele.addAttribute("etats", etats);
        modele.addAttribute("verdict", verdict);
        modele.addAttribute("phrase", verdict == null ? null : switch (verdict) {
            case "faux" -> "Ce n'est pas ça. Essaie encore.";
            case "revele" -> "Voici la réponse.";
            default -> "C'est juste !";
        });
        modele.addAttribute("image", IMAGE);
        return "essai/ecran";
    }

    @PostMapping("/essai/repondre")
    String repondre(Model modele) {
        return ecran("juste", modele);
    }

    @PostMapping("/essai/continuer")
    String continuer(Model modele) {
        return ecran("carte", modele);
    }
}
