package com.recreo.domain.content;

import com.recreo.domain.mechanic.Mecanique;
import com.recreo.domain.mechanic.QuestionAChoix;
import com.recreo.domain.mechanic.QuestionAComposer;
import com.recreo.domain.mechanic.QuestionASituer;
import java.util.Optional;
import java.util.List;
import java.util.Random;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/** Une entrée du catalogue : un paquet joué avec une mécanique. */
public record Jeu(
        String id,
        String titre,
        String consigne,
        Optional<String> consigneAdulte,
        Mecanique mecanique,
        Paquet paquet,
        int nombreDeManches) {

    private static final int PLATEAUX_AU_MOINS = 3;
    private static final int PLATEAUX_AU_PLUS = 5;
    private static final Pattern TROU = Pattern.compile("_+");

    public Jeu {
        var manches = paquet.source().toutes(new Random(0));
        for (var manche : manches) {
            if (!mecanique.manche().isInstance(manche)) {
                throw new IllegalArgumentException("la mécanique " + mecanique.id() + " ne sait pas jouer "
                        + manche.id() + " du paquet " + paquet.id());
            }
        }
        // M7f : la partie s'arrête quand les valeurs sont épuisées.
        if (mecanique == Mecanique.DROITE_GRADUEE) {
            var valeurs = manches.stream().map(manche -> ((QuestionASituer) manche).valeur()).distinct().count();
            if (nombreDeManches > valeurs) {
                throw new IllegalArgumentException("le paquet " + paquet.id() + " n'a que " + valeurs
                        + " valeurs différentes à placer");
            }
        }
        // E9 pour les plateaux.
        if (mecanique.enPlateaux() && (nombreDeManches < PLATEAUX_AU_MOINS
                || nombreDeManches > Math.min(PLATEAUX_AU_PLUS, manches.size()))) {
            throw new IllegalArgumentException("une partie à " + mecanique.id() + " compte " + PLATEAUX_AU_MOINS + " à "
                    + PLATEAUX_AU_PLUS + " plateaux, sans dépasser ceux du paquet " + paquet.id());
        }
        // M11a : toutes les collections sont jouées.
        if (mecanique == Mecanique.DENOMBRER && nombreDeManches != manches.size()) {
            throw new IllegalArgumentException("une partie à denombrer joue toutes les collections du paquet "
                    + paquet.id() + " : " + manches.size());
        }
        if (mecanique == Mecanique.MEMORY && nombreDeManches != 1) {
            throw new IllegalArgumentException("une partie de memory compte un seul plateau");
        }
        // M4i : les consignes restent à l'écran pendant tout le jeu.
        if (mecanique == Mecanique.PUZZLE) {
            var consignes = Stream.concat(Stream.of(consigne), consigneAdulte.stream()).toList();
            for (var manche : manches) {
                var question = (QuestionAComposer) manche;
                if (consignes.stream().anyMatch(question::motEcritDans)) {
                    throw new IllegalArgumentException("une consigne du jeu " + id + " écrit le mot "
                            + question.mot());
                }
            }
        }
        if (mecanique == Mecanique.TEXTE_A_TROU) {
            manches.forEach(manche -> verifierLeTrou(paquet, (QuestionAChoix) manche));
        }
    }

    /** M6a : un seul trou, et le mot juste peut s'y écrire. */
    private static void verifierLeTrou(Paquet paquet, QuestionAChoix question) {
        var trous = TROU.matcher(question.enonce()).results().map(MatchResult::group).toList();
        if (!trous.equals(List.of("___")) || question.propositionsEnImages()) {
            throw new IllegalArgumentException("un texte à trou a un seul trou \"___\" et des mots à y mettre : "
                    + paquet.id() + " " + question.id());
        }
    }
}
