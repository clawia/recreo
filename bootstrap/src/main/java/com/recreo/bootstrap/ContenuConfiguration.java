package com.recreo.bootstrap;

import com.recreo.adapters.content.CatalogueYaml;
import com.recreo.adapters.content.MatieresYaml;
import com.recreo.application.Catalogue;
import com.recreo.application.Matiere;
import com.recreo.application.Rayons;
import java.util.stream.Collectors;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
class ContenuConfiguration {

    @Bean
    Catalogue catalogue() {
        return servi("");
    }

    @Bean
    Rayons rayons(Catalogue catalogue) {
        return new Rayons(catalogue, MatieresYaml.lire());
    }

    /** A-6 : un jeu servi dont la matière n'a pas de bandeau déclaré empêche le démarrage. */
    static Catalogue servi(String racine) {
        var catalogue = new CatalogueYaml(racine);
        var declarees = MatieresYaml.lire().stream().map(Matiere::nom).collect(Collectors.toSet());
        for (var jeu : catalogue.jeux()) {
            var matiere = jeu.paquet().descripteur().matiere();
            if (!declarees.contains(matiere)) {
                throw new IllegalStateException("matieres.yaml : aucune ligne pour la matière \"" + matiere
                        + "\" du paquet " + jeu.paquet().id());
            }
        }
        return catalogue;
    }
}
