package com.recreo.domain.content;

import static org.junit.jupiter.api.Assertions.assertThrows;

import com.recreo.domain.mechanic.Mecanique;
import com.recreo.domain.mechanic.QuestionAComposer;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class JeuTest {

    /** M4i : les consignes restent à l'écran pendant tout le jeu. */
    @Test
    void uneConsigneQuiEcritUnMotAFormerEstRefusee() {
        assertThrows(IllegalArgumentException.class, () -> puzzle("Écris le Carre.", Optional.empty()));
        assertThrows(IllegalArgumentException.class,
                () -> puzzle("Écris le nom.", Optional.of("Pour le carré, dites le mot.")));
        puzzle("Regarde les carrés.", Optional.of("Dites ce mot."));
    }

    private static Jeu puzzle(String consigne, Optional<String> consigneAdulte) {
        var question = QuestionAComposer.ecrite("item-0", Optional.empty(), Optional.empty(), Optional.of("Le mot est carré."),
                List.of("ca", "rré"), List.of(), Optional.empty(), Optional.empty());
        var paquet = new Paquet("p", new Descripteur("m", Niveau.CP, "d", "c"), List.of(),
                new ItemsEcrits(List.of(question, question, question)));
        return new Jeu("j", "Titre", consigne, consigneAdulte, Mecanique.PUZZLE, paquet, 3);
    }
}
