package com.recreo.adapters.content;

import com.recreo.application.Catalogue;
import com.recreo.domain.content.Descripteur;
import com.recreo.domain.content.Jeu;
import com.recreo.domain.content.Niveau;
import com.recreo.domain.content.Paquet;
import com.recreo.domain.mechanic.Mecanique;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.UnaryOperator;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.SafeConstructor;
import org.yaml.snakeyaml.error.YAMLException;

/**
 * Lit {@code catalogue.yaml} et {@code contenu/<paquet>.yaml}, au schéma de round-two. Tout est lu à la
 * construction : un contenu fautif empêche l'application de démarrer.
 */
public final class CatalogueYaml implements Catalogue {

    private final UnaryOperator<String> textes;
    private final List<Jeu> jeux;

    /** @param racine dossier du classpath, vide pour le contenu servi */
    public CatalogueYaml(String racine) {
        this(chemin -> ressource(racine + "/" + chemin));
    }

    CatalogueYaml(UnaryOperator<String> textes) {
        this.textes = textes;
        this.jeux = lireLesJeux();
    }

    @Override
    public List<Jeu> jeux() {
        return jeux;
    }

    private List<Jeu> lireLesJeux() {
        var catalogue = document("catalogue.yaml").seulement(Set.of("schema", "jeux"));
        var lus = new ArrayList<Jeu>();
        var ids = new HashSet<String>();
        for (var champs : catalogue.liste("jeux")) {
            champs.seulement(Set.of("id", "titre", "consigne", "consigneAdulte", "mecanique", "paquet",
                    "nombreDeManches"));
            try {
                var jeu = new Jeu(champs.texte("id"), champs.texte("titre"),
                        TypeDePaquet.insecable(champs.texte("consigne")),
                        champs.texteFacultatif("consigneAdulte").map(TypeDePaquet::insecable),
                        Mecanique.de(champs.texte("mecanique")),
                        paquet(champs.texte("paquet")), champs.entier("nombreDeManches"));
                if (!ids.add(jeu.id())) {
                    throw new IllegalArgumentException("deux jeux portent l'identifiant " + jeu.id());
                }
                lus.add(jeu);
            } catch (IllegalArgumentException e) {
                throw champs.erreur(e.getMessage(), e);
            }
        }
        return List.copyOf(lus);
    }

    private Paquet paquet(String id) {
        var champs = document("contenu/" + id + ".yaml");
        if (!id.equals(champs.texte("id"))) {
            throw champs.erreur("le paquet porte l'identifiant " + champs.texte("id"), null);
        }
        var type = TypeDePaquet.TYPES.get(champs.texte("type"));
        if (type == null) {
            throw champs.erreur("type de paquet inconnu : " + champs.texte("type"), null);
        }
        var cles = new HashSet<>(Set.of("schema", "id", "type", "descripteur", "lignesDeReferentiel"));
        cles.addAll(type.cles());
        champs.seulement(cles);
        var descripteur = champs.champs("descripteur")
                .seulement(Set.of("matiere", "niveau", "domaine", "competence"));
        return new Paquet(id,
                new Descripteur(descripteur.texte("matiere"), Niveau.valueOf(descripteur.texte("niveau")),
                        descripteur.texte("domaine"), descripteur.texte("competence")),
                champs.textes("lignesDeReferentiel"), type.source().apply(champs));
    }

    private Champs document(String chemin) {
        return document(chemin, textes.apply(chemin));
    }

    static Champs document(String chemin, String texte) {
        var options = new LoaderOptions();
        options.setAllowDuplicateKeys(false);
        Object brut;
        try {
            brut = new Yaml(new SafeConstructor(options)).load(texte);
        } catch (YAMLException e) {
            throw new IllegalArgumentException(chemin + " : " + e.getMessage(), e);
        }
        var document = new Champs(brut, chemin);
        if (document.entier("schema") != 1) {
            throw document.erreur("schéma inconnu", null);
        }
        return document;
    }

    static String ressource(String chemin) {
        try (var flux = CatalogueYaml.class.getResourceAsStream(chemin)) {
            if (flux == null) {
                throw new IllegalArgumentException(chemin + " : fichier introuvable");
            }
            return new String(flux.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
