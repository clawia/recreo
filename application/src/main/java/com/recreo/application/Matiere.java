package com.recreo.application;

/**
 * Une ligne de {@code matieres.yaml}. {@code nom} est la valeur exacte du descripteur des paquets ;
 * {@code segment} sert dans les adresses et dans la classe CSS qui porte la teinte.
 */
public record Matiere(String nom, String libelle, String pictogramme, String segment) {
}
