package com.recreo.domain.mechanic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class QuestionADenombrerTest {

    private static final int SEUL = QuestionADenombrer.SEUL;

    private final QuestionADenombrer question = collection(21, 22, 12);

    private static QuestionADenombrer collection(int nombre, Integer... distracteurs) {
        return QuestionADenombrer.ecrite("collection-0", nombre, List.of(distracteurs), Optional.of("Un indice."));
    }

    /** Dix objets par emplacement donné, puis des objets seuls jusqu'à 21. */
    private static List<Integer> objets(int... paquets) {
        var lus = new ArrayList<Integer>();
        for (int emplacement : paquets) {
            IntStream.range(0, 10).forEach(i -> lus.add(emplacement));
        }
        while (lus.size() < 21) {
            lus.add(SEUL);
        }
        return lus;
    }

    private boolean recevable(List<Integer> emplacements, String... erreurs) {
        return question.recevable(QuestionADenombrer.reponse(21, emplacements), List.of(erreurs));
    }

    @Test
    void uneReponseAvecSesPaquetsDeDixEstRecevable() {
        assertTrue(question.recevable("21 0 0 0 0 0 0 0 0 0 0 - 2 2 2 2 2 2 2 2 2 2", List.of()));
        assertTrue(recevable(objets(0, 2)), "un emplacement vide entre deux paquets");
        assertTrue(recevable(objets(6, 3)));
    }

    @Test
    void uneReponseQuiNeTientPasM11gEstSansEffet() {
        var deNeuf = new ArrayList<>(objets(0, 1));
        deNeuf.set(0, SEUL);
        var deOnze = new ArrayList<>(objets(0, 1));
        deOnze.set(20, 0);
        assertFalse(recevable(deNeuf), "paquet de 9");
        assertFalse(recevable(deOnze), "paquet de 11");
        assertFalse(recevable(objets(0)), "onze objets seuls");
        assertFalse(recevable(objets(0, 7)), "emplacement 7");
        assertFalse(recevable(objets(0, 1).subList(0, 20)), "objet manquant");
        assertFalse(question.recevable(QuestionADenombrer.reponse(23, objets(0, 1)), List.of()), "non proposé");
        assertFalse(question.recevable("", List.of()));
        assertFalse(recevable(objets(3, 4), QuestionADenombrer.reponse(21, objets(0, 1))),
                "un nombre déjà essayé avec d'autres paquets");
    }

    @Test
    void dixObjetsSeulsSontRefuses() {
        var trente = collection(30, 31, 20);
        var lus = IntStream.range(0, 30).mapToObj(i -> i < 20 ? i / 10 : SEUL).toList();
        assertFalse(trente.recevable(QuestionADenombrer.reponse(30, lus), List.of()));
        assertTrue(trente.recevable(trente.bonneReponse(), List.of()));
    }

    @ParameterizedTest
    @CsvSource({"47, 46, 74, 4 paquets de dix et 7", "40, 41, 30, 4 paquets de dix"})
    void laPhraseRelieLesPaquetsAuNombre(int nombre, int un, int autre, String debut) {
        assertEquals(Optional.of(debut + "\u00a0: " + nombre), collection(nombre, un, autre).explication());
    }

    @Test
    void laBonneReponseEstRecevableEtJuste() {
        var grande = collection(79, 78, 69);
        assertTrue(grande.recevable(grande.bonneReponse(), List.of()));
        assertTrue(grande.juste(grande.bonneReponse()));
        assertEquals(7, grande.paquets());
        assertEquals(9, grande.seuls());
    }

    @Test
    void leMelangeNeChangeQueLOrdreDesNombres() {
        var tirages = IntStream.range(0, 30).mapToObj(i -> question.melangee(new Random(i)).propositions())
                .distinct().toList();
        assertTrue(tirages.size() > 1);
        assertTrue(tirages.stream().allMatch(t -> t.size() == 3 && t.containsAll(List.of(21, 22, 12))));
    }
}
