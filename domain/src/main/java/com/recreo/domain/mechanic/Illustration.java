package com.recreo.domain.mechanic;

/** {@code id} est un identifiant, pas un chemin : l'adapter web sait où est le fichier. */
public record Illustration(String id, String texteAlternatif) {
}
