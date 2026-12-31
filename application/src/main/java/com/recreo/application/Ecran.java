package com.recreo.application;

import com.recreo.domain.content.Jeu;
import com.recreo.domain.mechanic.Disposition;
import com.recreo.domain.mechanic.Mecanique;
import com.recreo.domain.mechanic.QuestionASaisir;
import com.recreo.domain.mechanic.QuestionEnCours;
import com.recreo.domain.mechanic.Segment;
import java.util.List;
import java.util.Optional;
import java.util.Random;

/**
 * Tout ce qu'un gabarit de question affiche. Il ne lit ni la session ni le hasard, donc le jeu et le
 * contrôle d'écran emploient le même gabarit (ADR-0009).
 *
 * @param numero rang de la question, à partir de 1
 */
public record Ecran(Jeu jeu, int numero, int total, int coeurs, QuestionEnCours question,
        Optional<String> reponseSansEffet) {

    public Ecran(Jeu jeu, int numero, int total, int coeurs, QuestionEnCours question) {
        this(jeu, numero, total, coeurs, question, Optional.empty());
    }

    /** Le mot de l'avancement (M2n). */
    public String unite() {
        return Ecran.unite(jeu);
    }

    static String unite(Jeu jeu) {
        if (jeu.mecanique() == Mecanique.DENOMBRER) {
            return "Collection";
        }
        return jeu.mecanique().enPlateaux() ? "Plateau" : "Question";
    }

    /** L'énoncé à afficher. En texte à trou, le trou encore vide est un emplacement (M6g). */
    public List<Segment> phrase() {
        var segments = question.segments();
        return jeu.mecanique() == Mecanique.TEXTE_A_TROU ? Segment.isolerTrou(segments) : segments;
    }

    /** Pour la mécanique associer seulement. */
    public Plateau plateau() {
        return Plateau.de(question);
    }

    /** Pour les mécaniques glisser-déposer et puzzle. */
    public Rangee rangee() {
        return Rangee.de(question);
    }

    /** Pour la mécanique dénombrer seulement. */
    public Denombrement denombrement() {
        return Denombrement.de(question);
    }

    /** Pour la mécanique droite graduée seulement. */
    public DroiteGraduee droite() {
        return DroiteGraduee.de(question);
    }

    /** Le même écran après un envoi qui n'a rien coûté (V7). */
    public Ecran sansEffet(String reponse) {
        return new Ecran(jeu, numero, total, coeurs, question, Optional.of(reponse));
    }

    /** M9j, lu sur tout le paquet. */
    public boolean clavierNumerique() {
        return QuestionASaisir.clavierNumerique(jeu.paquet().source().questions(new Random(0)));
    }

    /** Lue sur tout le paquet. L'ordre du tirage n'y change rien, d'où la graine fixe. */
    public Disposition disposition() {
        return Disposition.de(jeu.paquet().source().questions(new Random(0)));
    }
}
