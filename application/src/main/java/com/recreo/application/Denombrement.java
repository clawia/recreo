package com.recreo.application;

import com.recreo.domain.mechanic.QuestionADenombrer;
import com.recreo.domain.mechanic.QuestionEnCours;
import com.recreo.domain.mechanic.QuestionEnCours.Etat;
import java.util.List;
import java.util.stream.IntStream;

/**
 * Une collection telle qu'elle s'affiche entre deux envois (ADR-0014) : les paquets sont ceux de la dernière réponse.
 *
 * @param emplacements les 7 emplacements de paquet, toujours servis
 * @param fini la collection est trouvée ou révélée
 */
public record Denombrement(List<Objet> objets, List<Emplacement> emplacements, List<Nombre> nombres, boolean fini) {

    /** @param emplacement celui de son paquet, {@link QuestionADenombrer#SEUL} s'il est seul */
    public record Objet(int rang, int emplacement) {

        public boolean groupe() {
            return emplacement != QuestionADenombrer.SEUL;
        }
    }

    public record Emplacement(int rang, boolean plein) {
    }

    /**
     * @param etat ouverte, essayee, juste ou fermee
     * @param reponse ce que son appui envoie, vide tant que les paquets ne sont pas finis
     */
    public record Nombre(String texte, String etat, String reponse) {
    }

    static Denombrement de(QuestionEnCours encours) {
        var question = (QuestionADenombrer) encours.question();
        boolean fini = encours.etat() != Etat.A_REPONDRE;
        var places = encours.derniereReponse().map(QuestionADenombrer::emplacements).orElse(List.of());
        var objets = IntStream.range(0, question.nombre())
                .mapToObj(i -> new Objet(i, places.isEmpty() ? QuestionADenombrer.SEUL : places.get(i)))
                .toList();
        var emplacements = IntStream.range(0, QuestionADenombrer.EMPLACEMENTS)
                .mapToObj(e -> new Emplacement(e, objets.stream().anyMatch(o -> o.emplacement() == e)))
                .toList();
        boolean repondable = objets.stream().filter(o -> !o.groupe()).count() < QuestionADenombrer.DIX;
        var nombres = question.propositions().stream()
                .map(n -> {
                    String texte = String.valueOf(n);
                    boolean essayee = encours.erreurs().stream().anyMatch(r -> r.startsWith(texte + " "));
                    String etat = fini && n == question.nombre() ? "juste"
                            : essayee ? "essayee" : fini ? "fermee" : "ouverte";
                    return new Nombre(texte, etat, repondable && etat.equals("ouverte")
                            ? QuestionADenombrer.reponse(n, objets.stream().map(Objet::emplacement).toList())
                            : "");
                })
                .toList();
        return new Denombrement(objets, emplacements, nombres, fini);
    }
}
