package com.recreo.domain.mechanic;

import java.math.BigInteger;
import java.util.regex.Pattern;

/**
 * La valeur exacte d'un nombre écrit : entier avec ou sans espaces de milliers, décimal à virgule ou fraction
 * {@code a/b}. Deux écritures de même valeur sont égales.
 */
public record Nombre(BigInteger numerateur, BigInteger denominateur) implements Comparable<Nombre> {

    private static final String ESPACES = "[ \u00a0\u202f]";
    private static final Pattern DECIMAL =
            Pattern.compile("(\\d{1,3}(?:" + ESPACES + "\\d{3})+|\\d+)(?:,(\\d+))?");
    private static final Pattern FRACTION = Pattern.compile("(\\d+)/(\\d+)");

    public Nombre {
        if (denominateur.signum() == 0) {
            throw new IllegalArgumentException("une fraction n'a pas de dénominateur nul");
        }
        var commun = numerateur.gcd(denominateur);
        if (denominateur.signum() < 0) {
            commun = commun.negate();
        }
        numerateur = numerateur.divide(commun);
        denominateur = denominateur.divide(commun);
    }

    public static Nombre lire(String texte) {
        var fraction = FRACTION.matcher(texte);
        if (fraction.matches()) {
            return new Nombre(new BigInteger(fraction.group(1)), new BigInteger(fraction.group(2)));
        }
        var decimal = DECIMAL.matcher(texte);
        if (!decimal.matches()) {
            throw new IllegalArgumentException("'" + texte + "' n'est pas un nombre");
        }
        var entiere = decimal.group(1).replaceAll(ESPACES, "");
        var apres = decimal.group(2) == null ? "" : decimal.group(2);
        return new Nombre(new BigInteger(entiere + apres), BigInteger.TEN.pow(apres.length()));
    }

    public static boolean ecritEnFraction(String texte) {
        return FRACTION.matcher(texte).matches();
    }

    public Nombre moins(Nombre autre) {
        return new Nombre(
                numerateur.multiply(autre.denominateur).subtract(autre.numerateur.multiply(denominateur)),
                denominateur.multiply(autre.denominateur));
    }

    public Nombre divisePar(Nombre autre) {
        return new Nombre(numerateur.multiply(autre.denominateur), denominateur.multiply(autre.numerateur));
    }

    public boolean entier() {
        return denominateur.equals(BigInteger.ONE);
    }

    @Override
    public int compareTo(Nombre autre) {
        return numerateur.multiply(autre.denominateur).compareTo(autre.numerateur.multiply(denominateur));
    }
}
