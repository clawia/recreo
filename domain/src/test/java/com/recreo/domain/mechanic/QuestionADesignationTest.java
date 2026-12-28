package com.recreo.domain.mechanic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.recreo.domain.mechanic.QuestionADesignation.Cadre;
import com.recreo.domain.mechanic.QuestionADesignation.Zone;
import com.recreo.domain.mechanic.QuestionEnCours.Etat;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

class QuestionADesignationTest {

    private static List<Zone> zones(int nombre) {
        return IntStream.range(0, nombre)
                .mapToObj(i -> new Zone("z" + i, "place " + i, new Cadre(i * 20, 0, 15, 20)))
                .toList();
    }

    private static QuestionADesignation question(List<Zone> zones, String bonne, String indice, String alternatif) {
        return new QuestionADesignation("item-0", "Montre.", new Illustration("dessin", alternatif), zones, bonne,
                Optional.of(indice));
    }

    /** M10h : la troisième erreur révèle, avec quatre zones comme avec six (cinq ici, le dessin en tient cinq). */
    @Test
    void laTroisiemeErreurRevele() {
        for (int nombre : new int[] {4, 5}) {
            var enCours = QuestionEnCours.nouvelle(question(zones(nombre), "z0", "Cherche.", "Un dessin."));
            enCours = enCours.repondre("z1").repondre("z2");
            assertEquals(Etat.A_REPONDRE, enCours.etat());
            assertEquals(Etat.REVELEE, enCours.repondre("z3").etat());
        }
    }

    /** V7 : une zone déjà essayée ou inconnue ne coûte rien. */
    @Test
    void uneReponseSansEffetNEstPasUneErreur() {
        var depart = QuestionEnCours.nouvelle(question(zones(3), "z0", "Cherche.", "Un dessin."));
        assertEquals(depart, depart.repondre("ailleurs"));
        var essayee = depart.repondre("z1");
        assertEquals(essayee, essayee.repondre("z1"));
        assertEquals(Optional.empty(), essayee.question().reponseAPlacer());
    }

    @Test
    void unItemFautifEstRefuse() {
        var recouvrement = List.of(new Zone("a", "à gauche", new Cadre(0, 0, 30, 30)),
                new Zone("b", "à droite", new Cadre(29, 0, 30, 30)));
        refuse("se recouvrent", () -> question(recouvrement, "a", "Cherche.", "Un dessin."));
        refuse("n'existe pas", () -> question(zones(3), "z9", "Cherche.", "Un dessin."));
        refuse("identifiants différents",
                () -> question(List.of(zones(1).getFirst(), zones(1).getFirst()), "z0", "Cherche.", "Un dessin."));
        refuse("hors du dessin", () -> new Cadre(90, 0, 20, 20));
        refuse("l'indice contient", () -> question(zones(3), "z1", "Regarde la Place 1.", "Un dessin."));
        refuse("nomme la zone z2", () -> question(zones(3), "z1", "Cherche.", "Un dessin avec la place 2."));
    }

    private static void refuse(String motif, org.junit.jupiter.api.function.Executable fabrique) {
        var erreur = assertThrows(IllegalArgumentException.class, fabrique);
        assertTrue(erreur.getMessage().contains(motif), erreur::getMessage);
    }
}
