package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.recreo.adapters.content.CatalogueYaml;
import com.recreo.adapters.content.MatieresYaml;
import com.recreo.application.Matiere;
import com.recreo.application.Rayons;
import com.recreo.domain.content.Jeu;
import com.recreo.domain.content.Niveau;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;

/** Le rangement du catalogue servi par classe et par matière. */
class RayonsTest {

    private static final Pattern HORS_MOT = Pattern.compile("[^\\p{L}\\p{N}]+");

    private final List<Jeu> servis = ContenuConfiguration.servi("").jeux();
    private final Rayons rayons = new Rayons(() -> servis, MatieresYaml.lire());

    /** A-2 : chaque couple liste ses jeux et eux seuls, la liste entière tout le catalogue. */
    @Test
    void chaqueCoupleListeSesJeuxEtEuxSeuls() {
        for (var jeu : servis) {
            var descripteur = jeu.paquet().descripteur();
            var matiere = rayons.matieres(descripteur.niveau()).stream()
                    .filter(m -> m.nom().equals(descripteur.matiere()))
                    .findFirst().orElseThrow();
            var attendus = servis.stream()
                    .filter(autre -> autre.paquet().descripteur().niveau() == descripteur.niveau())
                    .filter(autre -> autre.paquet().descripteur().matiere().equals(descripteur.matiere()))
                    .toList();
            assertEquals(attendus, rayons.jeux(descripteur.niveau(), matiere));
            assertEquals(attendus, rayons.parClasse(matiere).get(descripteur.niveau()));
        }
        var tous = rayons.parMatiere().values().stream().flatMap(List::stream).map(Jeu::id).sorted().toList();
        assertEquals(servis.stream().map(Jeu::id).sorted().toList(), tous);
    }

    /** S5-5, avec les jeux fictifs : le CM2 est après le CM1 dans les deux parcours. */
    @Test
    void leCm2VientApresLeCm1() {
        var fictifs = new CatalogueYaml("/fictif").jeux();
        var rayonsFictifs = new Rayons(() -> fictifs, MatieresYaml.lire());

        assertEquals(List.of(Niveau.CP, Niveau.CM1, Niveau.CM2), rayonsFictifs.classes());
        var matiere = rayonsFictifs.matieres(Niveau.CM2).getFirst();
        assertEquals(List.of(Niveau.CM1, Niveau.CM2), List.copyOf(rayonsFictifs.parClasse(matiere).keySet()));
    }

    @Test
    void lesMatieresSuiventLOrdreDeclareEtOntLeurPictogramme() {
        assertEquals(MatieresYaml.lire().stream().filter(rayons.matieres()::contains).toList(), rayons.matieres());
        for (Matiere matiere : MatieresYaml.lire()) {
            assertNotNull(getClass().getResource("/static/images/matieres/" + matiere.pictogramme()),
                    matiere.pictogramme());
        }
    }

    /** A-6, avec le paquet fictif de matière "Une matière". */
    @Test
    void uneMatiereSansBandeauEstRefusee() {
        assertTrue(new CatalogueYaml("/fictif-ordre").jeux().stream()
                .anyMatch(jeu -> jeu.paquet().descripteur().matiere().equals("Une matière")));

        var erreur = assertThrows(IllegalStateException.class, () -> ContenuConfiguration.servi("/fictif-ordre"));

        assertTrue(erreur.getMessage().contains("Une matière"), erreur.getMessage());
    }

    /** A-9 : dans une classe, deux titres diffèrent par un mot, ponctuation et majuscules ignorées. */
    @Test
    void lesTitresDUneClasseSontDistincts() {
        var lus = new HashMap<String, String>();
        for (var jeu : servis) {
            var mots = HORS_MOT.matcher(jeu.titre().toLowerCase(Locale.FRENCH)).replaceAll(" ").strip();
            assertNull(lus.put(jeu.paquet().descripteur().niveau() + " " + mots, jeu.id()),
                    () -> "titre en double : " + jeu.titre() + " (" + jeu.id() + ")");
        }
    }
}
