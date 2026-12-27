package fautif.domain;

import org.springframework.util.StringUtils;

class DomaineAvecSpring {

    boolean estVide(String texte) {
        return !StringUtils.hasText(texte);
    }
}
