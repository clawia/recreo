// Lit la position réelle des textes et des éléments (ADR-0009) et rend la liste des défauts.
// basLimite : le bas "sans défiler" de la fenêtre (ADR-0009).
(basLimite) => {
    const defauts = [];
    const vue = document.documentElement.clientWidth;
    const visible = (e) => e.checkVisibility({visibilityProperty: true});
    const nom = (e) => `${e.tagName.toLowerCase()}.${e.getAttribute('class') ?? ''} "${e.textContent.trim().slice(0, 30)}"`;
    // ADR-0019 : un texte pour le lecteur d'écran, réduit à 1 px et entièrement découpé, n'affiche rien.
    const pourLecteur = (e) => {
        const vocal = e.closest('.vocal');
        const boite = vocal?.getBoundingClientRect();
        return vocal && boite.width <= 1 && boite.height <= 1 && getComputedStyle(vocal).clipPath === 'inset(50%)';
    };
    const croisent = (a, b) => Math.min(a.right, b.right) - Math.max(a.left, b.left) > 1
        && Math.min(a.bottom, b.bottom) - Math.max(a.top, b.top) > 1;

    if (document.documentElement.scrollWidth > vue) {
        defauts.push('defilement horizontal');
    }

    for (const image of document.images) {
        if (visible(image) && image.naturalWidth === 0) {
            defauts.push(`image absente : ${image.getAttribute('src').slice(0, 60)}`);
        }
    }

    // M2l : une œuvre à associer est dessinée sur 148 px de large au moins. Son cadre peut être plus large qu'elle.
    for (const image of document.querySelectorAll('[data-element] img[src*="/oeuvres/"]')) {
        const boite = image.getBoundingClientRect();
        const large = getComputedStyle(image).objectFit === 'contain' && image.naturalWidth > 0
            ? image.naturalWidth * Math.min(boite.width / image.naturalWidth, boite.height / image.naturalHeight)
            : boite.width;
        if (visible(image) && large < 147.5) {
            defauts.push(`oeuvre de ${Math.round(large)} px de large`);
        }
    }

    // P0502 : sous 700 px, trois images au choix sont sur une ligne.
    const choisir = [...document.querySelectorAll('.choix.oeuvres > *')].filter((e) => visible(e) && e.querySelector('img'));
    const lignesDImages = new Set(choisir.map((e) => Math.round(e.getBoundingClientRect().top))).size;
    if (vue < 700 && choisir.length === 3 && lignesDImages > 1) {
        defauts.push(`images au choix sur ${lignesDImages} lignes`);
    }

    // A6, U7, P1080 : chaque image au choix finit au-dessus du bas limite, à la révélation aussi en paysage (P1101).
    const fini = document.querySelector('.verdict--juste, .verdict--revele');
    for (const choix of fini && window.innerWidth <= window.innerHeight ? [] : choisir) {
        const bas = choix.getBoundingClientRect().bottom + window.scrollY;
        if (bas > basLimite + 1) {
            defauts.push(`image au choix a ${Math.round(bas)} px pour ${basLimite}`);
        }
    }
    // A6 : un dessin au choix est dessiné sur 148 px de large au moins.
    for (const image of document.querySelectorAll('.choix.oeuvres img[src*="/illustrations/"]')) {
        const boite = image.getBoundingClientRect();
        const large = getComputedStyle(image).objectFit === 'contain' && image.naturalWidth > 0
            ? image.naturalWidth * Math.min(boite.width / image.naturalWidth, boite.height / image.naturalHeight)
            : boite.width;
        if (visible(image) && large < 147.5) {
            defauts.push(`dessin au choix de ${Math.round(large)} px de large`);
        }
    }

    // U11 : en paysage, la question d'un texte support de 70 mots au plus finit au-dessus du bas limite.
    const texteSupport = document.querySelector('.jeu:not(.jeu--trou) .jeu-question > .support');
    // Un support en image ou en tableau garde l'ancienne disposition.
    if (texteSupport && !fini && window.innerWidth > window.innerHeight
            && !texteSupport.parentElement.querySelector(':scope > img, :scope > table')
            && texteSupport.textContent.trim().split(/\s+/).length <= 70) {
        const bas = document.querySelector('.jeu .enonce-carte').getBoundingClientRect().bottom + window.scrollY;
        if (bas > basLimite + 1) {
            defauts.push(`question a ${Math.round(bas)} px pour ${basLimite}`);
        }
    }

    // Textes : hors de l'écran, sortis de leur bloc, mot sur deux lignes, trop petits (D3, D5).
    const boites = [];
    const marcheur = document.createTreeWalker(document.body, NodeFilter.SHOW_TEXT);
    for (let texte = marcheur.nextNode(); texte; texte = marcheur.nextNode()) {
        const parent = texte.parentElement;
        if (!texte.textContent.trim() || parent.closest('script') || !visible(parent) || pourLecteur(parent)) {
            continue;
        }
        const taille = parseFloat(getComputedStyle(parent).fontSize);
        if (taille < 20) {
            defauts.push(`texte de ${taille} px : ${nom(parent)}`);
        }
        // ADR-0009 : question 28 px (24 si enonce--longue, B2), consigne 24, proposition courte 28.
        const minimum = parent.matches('.jeu .enonce--longue, .jeu .enonce--longue *, .jeu .consigne, .jeu .consigne *')
            ? 24
            : (parent.matches('.categorie-nom')
                ? 24
                : (parent.matches('.jeu .enonce, .jeu .enonce *')
                    || parent.matches('.carte-texte')
                    || (parent.matches('.proposition-texte, .element-texte, .cible-nom')
                        && texte.textContent.trim().length <= 20) ? 28 : 20));
        if (taille >= 20 && taille < minimum) {
            defauts.push(`texte de ${taille} px, ${minimum} attendus : ${nom(parent)}`);
        }
        const bloc = parent.closest('button, a, p, li, td, th, summary, h1, h2, div, body');
        const cadre = bloc.getBoundingClientRect();
        // La zone des glyphes d'Andika dépasse l'interligne : on mesure la hauteur de ligne.
        const interligne = parseFloat(getComputedStyle(parent).lineHeight);
        const plage = document.createRange();
        plage.selectNodeContents(texte);
        for (const glyphes of plage.getClientRects()) {
            const marge = Math.max(0, (glyphes.height - (interligne || glyphes.height)) / 2);
            const ligne = {left: glyphes.left, right: glyphes.right,
                top: glyphes.top + marge, bottom: glyphes.bottom - marge};
            boites.push({element: parent, rect: ligne});
            if (ligne.left < -1 || ligne.right > vue + 1) {
                defauts.push(`texte hors de l'ecran : ${nom(parent)}`);
            }
            if (ligne.left < cadre.left - 1 || ligne.right > cadre.right + 1) {
                defauts.push(`texte sorti de son bloc : ${nom(bloc)}`);
            }
        }
        // P0884 : un signe double ou un guillemet ne passe pas seul à la ligne.
        for (const signe of texte.textContent.matchAll(/[^\s] (?=[:;!?»])|« (?=[^\s])/g)) {
            const hauts = [signe.index, signe.index + signe[0].length].map((rang) => {
                plage.setStart(texte, rang);
                plage.setEnd(texte, rang + 1);
                return plage.getBoundingClientRect().top;
            });
            if (Math.abs(hauts[1] - hauts[0]) > 5) {
                defauts.push(`signe seul en debut de ligne : ${nom(parent)}`);
            }
        }
        if (!parent.closest('[data-coupure-permise]')) {
            for (const mot of texte.textContent.matchAll(/[^\s-]+/g)) {
                plage.setStart(texte, mot.index);
                plage.setEnd(texte, mot.index + mot[0].length);
                if (new Set([...plage.getClientRects()].map((r) => Math.round(r.top))).size > 1) {
                    defauts.push(`mot coupe : ${mot[0]}`);
                }
            }
        }
    }
    // P0893 : au puzzle, 2 px au moins entre le texte d'une tuile et sa bordure dessinée, dans tous les états.
    for (const mot of document.querySelectorAll('.suite--mot .element .element-texte')) {
        const tuile = mot.closest('.element');
        const style = getComputedStyle(tuile);
        // Un contour rentré dessine la bordure au même endroit qu'une bordure.
        const epaisseur = Math.max(parseFloat(style.borderLeftWidth),
            style.outlineStyle === 'none' ? 0 : -parseFloat(style.outlineOffset));
        const boite = tuile.getBoundingClientRect();
        const plage = document.createRange();
        plage.selectNodeContents(mot);
        const texte = plage.getBoundingClientRect();
        const ecart = Math.min(texte.left - boite.left, boite.right - texte.right) - epaisseur;
        if (visible(mot) && ecart < 1.9) {
            defauts.push(`tuile serree : ${mot.textContent.trim()}`);
        }
    }
    // P1161 : une tuile révélée garde le contour double de la légende, pas celui d'une tuile juste.
    for (const tuile of document.querySelectorAll('.element--REPONSE')) {
        const style = getComputedStyle(tuile);
        const trait = style.outlineStyle === 'none' ? style.borderTopStyle : style.outlineStyle;
        if (visible(tuile) && trait !== 'double') {
            defauts.push(`tuile revelee au contour d'une juste : ${tuile.textContent.trim()}`);
        }
    }
    // P1160 : les retours à la ligne du gabarit ne s'affichent pas entre les blocs d'un support.
    for (const bloc of document.querySelectorAll('.support, .support *')) {
        if (visible(bloc) && bloc.childElementCount && getComputedStyle(bloc).whiteSpace.startsWith('pre')
                && [...bloc.childNodes].some((n) => n.nodeType === Node.TEXT_NODE && /^\s*\n\s*$/.test(n.textContent))) {
            defauts.push(`lignes vides dans le support : ${nom(bloc)}`);
        }
    }
    // P0883 : deux images d'une liste à revoir ne sont pas collées.
    const revues = [...document.querySelectorAll('.rangement img')].filter(visible)
        .map((image) => image.getBoundingClientRect());
    revues.forEach((a, i) => {
        if (revues.slice(i + 1).some((b) => Math.min(a.right, b.right) > Math.max(a.left, b.left)
                && Math.max(b.top - a.bottom, a.top - b.bottom) < 4)) {
            defauts.push('images collees');
        }
    });
    // M3m : le texte d'une carte tient sur deux lignes.
    for (const texte of document.querySelectorAll('.carte-texte')) {
        const plage = document.createRange();
        plage.selectNodeContents(texte);
        const lignes = new Set([...plage.getClientRects()].map((r) => Math.round(r.top))).size;
        if (visible(texte) && lignes > 2) {
            defauts.push(`carte sur ${lignes} lignes : ${nom(texte)}`);
        }
    }
    // AC12 : le nom d'une entrée, d'une classe, d'une matière ou d'un jeu tient sur deux lignes.
    for (const texte of document.querySelectorAll('.nom')) {
        const plage = document.createRange();
        plage.selectNodeContents(texte);
        const lignes = new Set([...plage.getClientRects()].map((r) => Math.round(r.top))).size;
        if (visible(texte) && lignes > 2) {
            defauts.push(`nom sur ${lignes} lignes : ${nom(texte)}`);
        }
    }
    // M3a : le plateau entier du memory se voit sans défiler.
    for (const carte of document.querySelectorAll('[data-carte]')) {
        const bas = carte.getBoundingClientRect().bottom + window.scrollY;
        if (bas > basLimite + 1) {
            defauts.push(`carte a ${Math.round(bas)} px pour ${basLimite}`);
        }
    }
    // E7 : après une réponse, le verdict entier, indice compris, se voit sans défiler.
    for (const verdict of document.querySelectorAll('[data-verdict]')) {
        const bas = verdict.getBoundingClientRect().bottom + window.scrollY;
        if (bas > basLimite + 1) {
            defauts.push(`verdict a ${Math.round(bas)} px pour ${basLimite}`);
        }
    }
    for (const e of document.body.querySelectorAll('*')) {
        const style = getComputedStyle(e);
        // Le champ de saisie fait défiler une réponse longue : elle se lit en entier dans la liste des refus (M9k).
        const defile = e.matches('input[data-saisie]');
        if (visible(e) && !e.closest('.bande') && !pourLecteur(e)
                && ((!defile && style.overflowX !== 'visible' && e.scrollWidth > e.clientWidth + 1)
                || (style.overflowY !== 'visible' && e.scrollHeight > e.clientHeight + 1))) {
            defauts.push(`contenu masque : ${nom(e)}`);
        }
    }

    // Droite graduée : M7j, U3, U4 et M7k.
    for (const droite of document.querySelectorAll('.droite')) {
        const colonnes = [...droite.querySelectorAll('[data-graduation]')].map((c) => c.getBoundingClientRect());
        const largeurs = colonnes.map((c) => c.width);
        if (Math.max(...largeurs) - Math.min(...largeurs) > 1) {
            defauts.push('graduations inegales');
        }
        for (const ecrit of droite.querySelectorAll('[data-sous]')) {
            const colonne = droite.querySelector(`[data-graduation="${ecrit.dataset.sous}"]`).getBoundingClientRect();
            const boite = ecrit.getBoundingClientRect();
            if (Math.abs(boite.left + boite.right - colonne.left - colonne.right) / 2 > 1) {
                defauts.push(`nombre non centre : ${ecrit.textContent.trim()}`);
            }
        }
        const entourees = droite.querySelectorAll('.croix--entouree').length;
        if (droite.querySelector('.croix') && !droite.querySelector('.graduation--JUSTE') && entourees !== 1) {
            defauts.push(`croix entourees : ${entourees}`);
        }
    }
    for (const e of fini ? [] : document.querySelectorAll('[data-droite] :is(.enonce-carte, .droite, [data-valider])')) {
        const bas = e.getBoundingClientRect().bottom + window.scrollY;
        if (bas > basLimite + 1) {
            defauts.push(`droite a ${Math.round(bas)} px pour ${basLimite}`);
        }
    }

    // Cibles : 48 x 48 et 8 px d'écart (D4).
    const cibles = [...document.querySelectorAll('button, a[href], summary, input')].filter(visible);
    cibles.forEach((cible, i) => {
        const a = cible.getBoundingClientRect();
        if (a.width < 47.5 || a.height < 47.5) {
            defauts.push(`cible de ${Math.round(a.width)} x ${Math.round(a.height)} : ${nom(cible)}`);
        }
        for (const autre of cibles.slice(i + 1)) {
            const b = autre.getBoundingClientRect();
            const ecart = Math.max(b.left - a.right, a.left - b.right, b.top - a.bottom, a.top - b.bottom);
            // ADR-0016 : les boutons radio d'une même droite se touchent, M7c applique D4 à la bande.
            const memeDroite = cible.matches('[data-droite] [data-graduation] input')
                && autre.matches('[data-droite] [data-graduation] input')
                && cible.closest('[data-droite]') === autre.closest('[data-droite]');
            if (ecart < 7.5 && !memeDroite) {
                defauts.push(`cibles trop proches : ${nom(cible)} et ${nom(autre)}`);
            }
        }
    });

    // Superpositions. Exceptions : un bouton de zone, et ce qu'il porte, sur son dessin ; le bouton radio d'une
    // graduation sur ce que porte sa colonne.
    for (const e of document.querySelectorAll('button, a[href], input, img, svg, div:empty, span:empty')) {
        if (visible(e) && !e.closest('.bande')) {
            boites.push({element: e, rect: e.getBoundingClientRect()});
        }
    }
    const zoneSurDessin = (x, y) => x.element.closest('.zone') && y.element.matches('.dessin > img');
    const radioSurColonne = (x, y) => x.element.matches('[data-graduation] > input')
        && x.element.parentElement.contains(y.element);
    boites.forEach((a, i) => {
        for (const b of boites.slice(i + 1)) {
            if (!a.element.contains(b.element) && !b.element.contains(a.element) && croisent(a.rect, b.rect)
                    && !zoneSurDessin(a, b) && !zoneSurDessin(b, a)
                    && !radioSurColonne(a, b) && !radioSurColonne(b, a)) {
                defauts.push(`superposition : ${nom(a.element)} et ${nom(b.element)}`);
            }
        }
    });
    return [...new Set(defauts)];
}
