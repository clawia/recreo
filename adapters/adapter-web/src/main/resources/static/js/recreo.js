// Gestes et affichage seulement : les règles du jeu sont côté serveur.
(() => {
    const DELAI = 500;
    let minuterie;

    const ecran = () => document.getElementById('ecran');

    // Un appui est ignoré tant que #ecran n'a pas data-pret : 500 ms après l'affichage, et pendant l'envoi.
    const armer = () => {
        clearTimeout(minuterie);
        minuterie = setTimeout(() => ecran()?.setAttribute('data-pret', ''), DELAI);
    };

    document.addEventListener('click', (evenement) => {
        const cible = evenement.target.closest('[data-garde]');
        if (cible && !ecran().hasAttribute('data-pret')) {
            evenement.preventDefault();
            evenement.stopImmediatePropagation();
        }
    }, true);

    // Associer (ADR-0008) : deux appuis, sans glisser (G1). Le script déplace et compte, le serveur juge.
    let choisi = null;
    let appui = {x: 0, y: 0, a: 0};

    const rang = (element) => Number(element.dataset.element);
    // Thymeleaf n'écrit pas un attribut vide.
    const refuse = (element, cible) => (element.dataset.refusees ?? '').split(' ').includes(cible.dataset.cible);

    const marquerLesCibles = (plateau) => {
        const relier = plateau.dataset.plateau === 'relier';
        for (const cible of plateau.querySelectorAll('[data-cible]')) {
            const prise = relier && cible.querySelector('[data-element]:disabled') !== null;
            const refusee = choisi !== null && refuse(choisi, cible);
            cible.classList.toggle('cible--refusee', refusee);
            cible.querySelector('[data-placer]').disabled = refusee || prise;
        }
    };

    const choisir = (plateau, element) => {
        choisi?.classList.remove('element--choisi');
        choisi?.removeAttribute('aria-pressed');
        choisi = element;
        element?.classList.add('element--choisi');
        element?.setAttribute('aria-pressed', 'true');
        marquerLesCibles(plateau);
    };

    // Le nom accessible d'un élément posé porte sa cible (M2n).
    const nommer = (element) => {
        const cible = element.closest('[data-cible]');
        const nom = element.dataset.nom;
        element.setAttribute('aria-label', cible
            ? `${nom}, dans ${cible.querySelector('[data-placer] span').textContent}`
            : nom + (element.classList.contains('element--A_REPLACER') ? ', à replacer' : ''));
    };

    const compter = (plateau) => {
        const restants = plateau.querySelectorAll('[data-place] > [data-element]').length;
        plateau.querySelector('[data-valider]').disabled = restants > 0;
        plateau.querySelector('.restants').textContent = restants === 0 ? ''
            : `Il reste ${restants} ${restants > 1 ? 'éléments' : 'élément'} à placer.`;
        const elements = [...plateau.querySelectorAll('[data-element]')].sort((a, b) => rang(a) - rang(b));
        plateau.querySelector('input[name=reponse]').value =
            elements.map((element) => element.closest('[data-cible]')?.dataset.cible ?? '').join(' ');
    };

    const rendre = (plateau, element) => {
        plateau.querySelector(`[data-place="${element.dataset.element}"]`).append(element);
        nommer(element);
    };

    const placer = (plateau, cible) => {
        const element = choisi;
        const occupant = plateau.dataset.plateau === 'relier'
            ? cible.querySelector('[data-depot] [data-element]') : null;
        if (refuse(element, cible) || occupant?.disabled) {
            return;
        }
        if (occupant) {
            rendre(plateau, occupant);
        }
        cible.querySelector('[data-depot]').append(element);
        nommer(element);
        choisir(plateau, null);
        compter(plateau);
        (plateau.querySelector('[data-place] > [data-element]') ?? plateau.querySelector('[data-valider]'))
            .focus({preventScroll: true});
    };

    // B8 : un second appui au même endroit dans les 500 ms est ignoré. Le clavier n'a pas d'endroit.
    document.addEventListener('click', (evenement) => {
        if (!evenement.target.closest('[data-plateau]') || evenement.detail === 0) {
            return;
        }
        const double = evenement.timeStamp - appui.a < DELAI
            && Math.hypot(evenement.clientX - appui.x, evenement.clientY - appui.y) < 30;
        if (double) {
            evenement.preventDefault();
            evenement.stopImmediatePropagation();
        } else {
            appui = {x: evenement.clientX, y: evenement.clientY, a: evenement.timeStamp};
        }
    }, true);

    // Une touche maintenue ne pose pas un élément après l'autre.
    document.addEventListener('keydown', (evenement) => {
        if (evenement.repeat && evenement.target.closest('[data-plateau]')) {
            evenement.preventDefault();
        }
    });

    document.addEventListener('click', (evenement) => {
        const plateau = evenement.target.closest('[data-plateau]');
        if (!plateau || evenement.target.closest('[data-valider]')) {
            return;
        }
        const element = evenement.target.closest('[data-element]');
        const cible = evenement.target.closest('[data-cible]');
        if (choisi && element === choisi) {
            choisir(plateau, null);
        } else if (choisi && cible) {
            placer(plateau, cible);
        } else if (element && !element.disabled) {
            if (cible) {
                rendre(plateau, element);
                compter(plateau);
                element.focus({preventScroll: true});
            } else {
                choisir(plateau, element);
            }
        }
    });

    // Memory (ADR-0008, B10) : un appui sur une carte pendant un envoi attend, puis est rejoué dans l'ordre. Sans
    // file, htmx n'envoie rien depuis un élément que la réponse précédente a retiré de la page.
    let envoi = false;
    let attente = [];

    const rejouer = () => {
        if (attente.length === 0) {
            return;
        }
        const carte = ecran()?.querySelector(`[data-carte="${attente.shift()}"]`);
        if (carte) {
            carte.click();
        } else {
            attente = [];
        }
    };

    document.addEventListener('click', (evenement) => {
        const carte = evenement.target.closest('[data-carte]');
        if (carte && envoi) {
            evenement.preventDefault();
            evenement.stopImmediatePropagation();
            attente.push(carte.dataset.carte);
        }
    }, true);

    document.addEventListener('htmx:beforeRequest', () => {
        envoi = true;
        ecran()?.removeAttribute('data-pret');
    });
    document.addEventListener('htmx:afterRequest', (evenement) => {
        if (!evenement.detail.successful) {
            envoi = false;
            attente = [];
            armer();
        }
    });

    document.addEventListener('htmx:afterSettle', () => {
        choisi = null;
        envoi = false;
        armer();
        // M3m : le focus reste sur la carte touchée, et la page ne bouge pas.
        const carte = ecran()?.querySelector('[data-focus]');
        if (carte) {
            carte.focus({preventScroll: true});
        } else {
            // Jamais sur "Continuer" : une touche Entrée maintenue passerait l'explication.
            const bloc = ecran()?.querySelector('[data-verdict]')
                ?? ecran()?.querySelector('[data-enonce], h1[tabindex]');
            bloc?.focus({preventScroll: true});
            window.scrollTo(0, 0);
        }
        rejouer();
    });

    // Le clavier de l'appareil couvre le bas : l'énoncé monte en haut de la fenêtre.
    document.addEventListener('focusin', (evenement) => {
        if (evenement.target.matches('[data-saisie]')) {
            ecran().querySelector('[data-enonce]')?.scrollIntoView({block: 'start'});
        }
    });

    armer();
})();
