package com.recreo.adapters.web;

import com.recreo.application.Catalogue;
import com.recreo.application.Parties;
import com.recreo.application.Rayons;
import com.recreo.domain.game.Partie;
import com.recreo.domain.game.PartieMemory;
import jakarta.servlet.http.HttpSession;
import java.util.Random;
import java.util.regex.Pattern;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.server.ResponseStatusException;

/** Les écrans d'une partie. htmx ne garde que {@code #ecran} des pages qu'il reçoit (commun/page). */
@Controller
class JeuController {

    private static final String SESSION = "partie";
    private static final String PAGE = "jeu/page";

    /** Les écrans de choix où « Retour » peut ramener depuis la liste entière. */
    private static final Pattern ECRAN_DE_CHOIX =
            Pattern.compile("/(classes|matieres)(/[\\p{L}\\p{N}-]+){0,2}");

    private final Rayons rayons;
    private final Parties parties;

    JeuController(Catalogue catalogue, Rayons rayons) {
        this.rayons = rayons;
        this.parties = new Parties(catalogue, new Random());
    }

    @GetMapping("/jeux")
    String jeux(@RequestParam(required = false) String depuis, Model modele) {
        modele.addAttribute("vue", "jeux");
        modele.addAttribute("groupes", rayons.parMatiere());
        modele.addAttribute("retour",
                depuis != null && ECRAN_DE_CHOIX.matcher(depuis).matches() ? depuis : "/");
        return PAGE;
    }

    @PostMapping("/jeux/{jeu}")
    String demarrer(@PathVariable String jeu, HttpSession session) {
        var partie = parties.demarrer(jeu)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        session.setAttribute(SESSION, new PartieEnSession(partie));
        return "redirect:/partie";
    }

    @GetMapping("/partie")
    String partie(@SessionAttribute(name = SESSION, required = false) PartieEnSession enSession, Model modele) {
        afficher(enSession, modele);
        return PAGE;
    }

    @PostMapping("/partie/reponse")
    String repondre(@SessionAttribute(name = SESSION, required = false) PartieEnSession enSession,
            @RequestParam("partie") String id, @RequestParam int question, @RequestParam int essais,
            @RequestParam String reponse, Model modele) {
        boolean sansEffet = enSession != null && enSession.id().equals(id)
                && enSession.repondre(question, essais, reponse);
        afficher(enSession, modele);
        if (sansEffet && enSession.partie() instanceof Partie partie) {
            modele.addAttribute("ecran", Parties.ecran(partie).sansEffet(reponse));
        }
        return PAGE;
    }

    @PostMapping("/partie/suite")
    String continuer(@SessionAttribute(name = SESSION, required = false) PartieEnSession enSession,
            @RequestParam("partie") String id, @RequestParam int question, Model modele) {
        if (enSession != null && enSession.id().equals(id)) {
            enSession.continuer(question);
        }
        afficher(enSession, modele);
        return PAGE;
    }

    @PostMapping("/partie/carte")
    String retourner(@SessionAttribute(name = SESSION, required = false) PartieEnSession enSession,
            @RequestParam("partie") String id, @RequestParam int carte, Model modele) {
        if (enSession != null && enSession.id().equals(id)) {
            enSession.retourner(carte);
        }
        afficher(enSession, modele);
        return PAGE;
    }

    @PostMapping("/partie/paire")
    String montrerUnePaire(@SessionAttribute(name = SESSION, required = false) PartieEnSession enSession,
            @RequestParam("partie") String id, Model modele) {
        if (enSession != null && enSession.id().equals(id)) {
            enSession.montrerUnePaire();
        }
        afficher(enSession, modele);
        return PAGE;
    }

    @PostMapping("/partie/fin")
    String finir(@SessionAttribute(name = SESSION, required = false) PartieEnSession enSession,
            @RequestParam("partie") String id, Model modele) {
        if (enSession != null && enSession.id().equals(id)) {
            enSession.finir();
        }
        afficher(enSession, modele);
        return PAGE;
    }

    @GetMapping("/partie/quitter")
    String quitter(@SessionAttribute(name = SESSION, required = false) PartieEnSession enSession, Model modele) {
        afficher(enSession, modele);
        if (enSession != null && !enSession.partie().finie()) {
            modele.addAttribute("vue", "quitter");
        }
        return PAGE;
    }

    @PostMapping("/partie/arret")
    String arreter(HttpSession session) {
        session.removeAttribute(SESSION);
        return "redirect:/";
    }

    private static void afficher(PartieEnSession enSession, Model modele) {
        if (enSession == null) {
            modele.addAttribute("vue", "perdue");
            return;
        }
        var partie = enSession.partie();
        // Hors des gabarits de question, qui ne reçoivent qu'un Ecran (ADR-0008) : htmx en hérite.
        modele.addAttribute("valeursEnvoyees", "{\"partie\":\"" + enSession.id() + "\"}");
        switch (partie) {
            case Partie questions when questions.finie() -> {
                modele.addAttribute("vue", "fin");
                modele.addAttribute("bilan", Parties.bilan(questions));
            }
            case Partie questions -> {
                modele.addAttribute("vue", "question");
                modele.addAttribute("ecran", Parties.ecran(questions));
            }
            case PartieMemory memory when memory.finie() -> {
                modele.addAttribute("vue", "paires");
                modele.addAttribute("jeu", memory.jeu());
            }
            case PartieMemory memory -> {
                modele.addAttribute("vue", "memory");
                modele.addAttribute("memory", Parties.ecran(memory));
            }
        }
    }
}
