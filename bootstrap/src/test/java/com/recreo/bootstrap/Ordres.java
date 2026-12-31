package com.recreo.bootstrap;

import com.microsoft.playwright.Page;
import java.util.List;
import java.util.Map;

/**
 * P0611 : les cibles à relier sont tirées au sort, et la mesure d'un seul ordre peut être la favorable. La page est
 * remise dans tous les ordres et mesurée dans chacun avec controle-ecran.js.
 *
 * @param ordres nombre d'ordres mesurés
 * @param bas le bas le plus bas du plateau parmi ces ordres
 * @param defauts les défauts lus dans l'un au moins de ces ordres
 */
record Ordres(int ordres, double bas, List<?> defauts) {

    /** M2m et PO6 : ce qui doit se voir sans défiler sur un plateau, scène dessinée comprise. */
    static final String PLATEAU = ".consigne, [data-element], [data-cible], [data-valider], .restants, "
            + ".plateau-support img[src*='/illustrations/']";

    static Ordres mesurer(Page page, Fenetre fenetre) {
        var lu = (Map<?, ?>) page.evaluate("""
                ([script, basLimite, plateau]) => {
                    const controle = eval(script);
                    const grille = document.querySelector('.cibles');
                    const depart = [...grille.children];
                    const defauts = new Set();
                    let ordres = 0;
                    let bas = 0;
                    const mesurer = (reste) => {
                        if (reste.length === 0) {
                            ordres++;
                            bas = Math.max(bas, ...[...document.querySelectorAll(plateau)]
                                .map((e) => e.getBoundingClientRect().bottom + window.scrollY));
                            controle(basLimite).forEach((defaut) => defauts.add(defaut));
                        }
                        for (const cible of reste) {
                            grille.append(cible);
                            mesurer(reste.filter((autre) => autre !== cible));
                        }
                    };
                    mesurer(depart);
                    grille.append(...depart);
                    return {ordres, bas, defauts: [...defauts]};
                }""", List.of(Fenetre.SCRIPT, fenetre.basLimite, PLATEAU));
        return new Ordres(((Number) lu.get("ordres")).intValue(), ((Number) lu.get("bas")).doubleValue(),
                (List<?>) lu.get("defauts"));
    }
}
