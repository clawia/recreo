package com.recreo.application;

import com.recreo.domain.content.Jeu;
import java.util.List;

public interface Catalogue {

    /** Les jeux servis, dans l'ordre du catalogue. */
    List<Jeu> jeux();
}
