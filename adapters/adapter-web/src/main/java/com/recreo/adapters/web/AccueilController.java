package com.recreo.adapters.web;

import com.recreo.application.Matiere;
import com.recreo.application.Rayons;
import com.recreo.domain.content.Niveau;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

/** Les écrans de choix. Chacun a son adresse : rien n'est retenu d'un enfant à l'autre (AC11). */
@Controller
class AccueilController {

    private static final String PAGE = "accueil";

    private final Rayons rayons;

    AccueilController(Rayons rayons) {
        this.rayons = rayons;
    }

    @GetMapping("/")
    String accueil(Model modele) {
        modele.addAttribute("vue", "accueil");
        return PAGE;
    }

    @GetMapping("/classes")
    String classes(Model modele) {
        choix(modele, "classes", "/", "/classes");
        modele.addAttribute("classes", rayons.classes());
        return PAGE;
    }

    @GetMapping("/classes/{niveau}")
    String matieresDUneClasse(@PathVariable String niveau, Model modele) {
        var classe = classe(niveau);
        choix(modele, "matieres", "/classes", "/classes/" + niveau);
        modele.addAttribute("classe", classe);
        modele.addAttribute("matieres", rayons.matieres(classe));
        return PAGE;
    }

    @GetMapping("/classes/{niveau}/{segment}")
    String jeuxDUneClasse(@PathVariable String niveau, @PathVariable String segment, Model modele) {
        var classe = classe(niveau);
        var matiere = matiere(segment);
        var jeux = rayons.jeux(classe, matiere);
        if (jeux.isEmpty()) {
            throw introuvable();
        }
        choix(modele, "jeux", "/classes/" + niveau, "/classes/" + niveau + "/" + segment);
        modele.addAttribute("classe", classe);
        modele.addAttribute("matiere", matiere);
        modele.addAttribute("groupes", Map.of(classe, jeux));
        return PAGE;
    }

    @GetMapping("/matieres")
    String matieres(Model modele) {
        choix(modele, "matieres", "/", "/matieres");
        modele.addAttribute("matieres", rayons.matieres());
        return PAGE;
    }

    @GetMapping("/matieres/{segment}")
    String jeuxDUneMatiere(@PathVariable String segment, Model modele) {
        var matiere = matiere(segment);
        choix(modele, "jeux", "/matieres", "/matieres/" + segment);
        modele.addAttribute("matiere", matiere);
        modele.addAttribute("groupes", rayons.parClasse(matiere));
        return PAGE;
    }

    private static void choix(Model modele, String vue, String retour, String ici) {
        modele.addAttribute("vue", vue);
        modele.addAttribute("retour", retour);
        modele.addAttribute("ici", ici);
    }

    private Niveau classe(String nom) {
        return rayons.classes().stream().filter(classe -> classe.name().equals(nom)).findFirst()
                .orElseThrow(AccueilController::introuvable);
    }

    private Matiere matiere(String segment) {
        return rayons.matiere(segment).orElseThrow(AccueilController::introuvable);
    }

    private static ResponseStatusException introuvable() {
        return new ResponseStatusException(HttpStatus.NOT_FOUND);
    }
}
