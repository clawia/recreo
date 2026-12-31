package com.recreo.domain.content;

import com.recreo.domain.mechanic.Illustration;
import com.recreo.domain.mechanic.QuestionAChoix;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.regex.Pattern;

/** Un mot à lire seul, dont les réponses sont des dessins (A1 à A9). */
public record MotEnImage(String mot, Illustration image, List<Distracteur> distracteurs, String indice,
        String explication) {

    /** @param nom sert aux refus, il n'arrive ni à la question ni à l'écran */
    public record Distracteur(String nom, Illustration image) {
    }

    private static final Pattern MINUSCULES = Pattern.compile("\\p{Ll}+");
    private static final String PREFIXE_D_UNE_OEUVRE = "oeuvre-";

    public MotEnImage {
        distracteurs = List.copyOf(distracteurs);
        refuserSi(!MINUSCULES.matcher(mot).matches(), "A1 : le mot s'écrit tout en lettres minuscules : " + mot);
        refuserSi(distracteurs.size() < 2 || distracteurs.size() > 3, "A2 : il faut 3 ou 4 images");

        var simple = simplifier(mot);
        var noms = new ArrayList<>(List.of(simple));
        var images = new ArrayList<>(List.of(image));
        for (var distracteur : distracteurs) {
            var nom = simplifier(distracteur.nom());
            refuserSi(noms.contains(nom), "A2 : deux noms identiques : " + distracteur.nom());
            refuserSi(!proche(simple, nom), "A2 : '" + distracteur.nom() + "' n'est pas proche de '" + mot + "'");
            noms.add(nom);
            images.add(distracteur.image());
        }
        refuserSi(noms.stream().skip(1).noneMatch(nom -> nom.charAt(0) == simple.charAt(0)),
                "A5 : aucune image fausse n'a un nom qui commence comme " + mot);
        refuserSi(distracteurs.stream().anyMatch(d -> motEntier(indice, d.nom())), "A8 : l'indice écrit un nom");

        var identifiants = new HashSet<String>();
        var textes = new HashSet<String>();
        for (var dessin : images) {
            refuserSi(!identifiants.add(dessin.id()), "A3 : deux images identiques : " + dessin.id());
            refuserSi(!textes.add(simplifier(dessin.texteAlternatif())),
                    "A3 : deux textes alternatifs identiques : " + dessin.texteAlternatif());
            refuserSi(dessin.id().startsWith(PREFIXE_D_UNE_OEUVRE),
                    "Droits : " + dessin.id() + " est une reproduction du registre");
            for (var nom : noms) {
                refuserSi(motEntier(dessin.texteAlternatif(), nom),
                        "A3 : le texte alternatif nomme '" + nom + "' : " + dessin.texteAlternatif());
                refuserSi(simplifier(dessin.id()).contains(nom),
                        "A3 : l'identifiant " + dessin.id() + " contient le nom '" + nom + "'");
            }
        }
    }

    public QuestionAChoix question(String id) {
        var images = new ArrayList<>(List.of(image));
        distracteurs.forEach(distracteur -> images.add(distracteur.image()));
        return new QuestionAChoix(id, mot, images.stream().map(Illustration::id).toList(), images, image.id(),
                Optional.of(indice), Optional.of(explication), Optional.empty(), Optional.empty(), Optional.empty(),
                Optional.empty(), Optional.empty());
    }

    /** A2 : deux lettres de suite en commun, ou la même longueur à une lettre près différente. */
    private static boolean proche(String mot, String nom) {
        for (int i = 0; i + 2 <= mot.length(); i++) {
            if (nom.contains(mot.substring(i, i + 2))) {
                return true;
            }
        }
        if (mot.length() != nom.length()) {
            return false;
        }
        int differences = 0;
        for (int i = 0; i < mot.length(); i++) {
            differences += mot.charAt(i) == nom.charAt(i) ? 0 : 1;
        }
        return differences == 1;
    }

    private static boolean motEntier(String texte, String mot) {
        return List.of(simplifier(texte).split("[^\\p{L}]+")).contains(simplifier(mot));
    }

    private static String simplifier(String texte) {
        return Normalizer.normalize(texte, Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase(Locale.FRENCH);
    }

    private static void refuserSi(boolean faute, String message) {
        if (faute) {
            throw new IllegalArgumentException(message);
        }
    }
}
