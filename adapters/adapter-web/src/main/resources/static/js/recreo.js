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

    // Plateaux (ADR-0008, ADR-0011) : deux appuis suffisent (G1). Le script déplace et compte, le serveur juge.
    // "classer" met plusieurs éléments par cible, "relier" et "ranger" un seul.
    let choisi = null;
    let appui = {x: 0, y: 0, a: 0};

    const rang = (element) => Number(element.dataset.element);
    // Thymeleaf n'écrit pas un attribut vide.
    const refuse = (element, cible) => (element.dataset.refusees ?? '').split(' ').includes(cible.dataset.cible);

    const marquerLesCibles = (plateau) => {
        const unSeul = plateau.dataset.plateau !== 'classer';
        for (const cible of plateau.querySelectorAll('[data-cible]')) {
            const prise = unSeul && cible.querySelector('[data-element]:disabled') !== null;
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

    const ranger = (plateau) => plateau.dataset.plateau === 'ranger';

    // Le nom accessible d'un élément posé porte sa cible (M2n) ou son rang (G9).
    const nommer = (element) => {
        const cible = element.closest('[data-cible]');
        const nom = element.dataset.nom;
        const plateau = element.closest('[data-plateau]');
        const ou = () => ranger(plateau)
            ? `place ${Number(cible.dataset.cible) + 1} sur ${plateau.querySelectorAll('[data-cible]').length}`
            : `dans ${cible.querySelector('[data-placer] span').textContent}`;
        element.setAttribute('aria-label', cible
            ? `${nom}, ${ou()}`
            : nom + (element.classList.contains('element--A_REPLACER') ? ', à replacer' : ''));
    };

    // Une suite compte ses places vides : des tuiles en trop restent dans la réserve.
    const restants = (plateau) => ranger(plateau)
        ? [...plateau.querySelectorAll('[data-depot]')].filter((depot) => !depot.querySelector('[data-element]')).length
        : plateau.querySelectorAll('[data-place] > [data-element]').length;

    // La réponse d'une suite donne la tuile de chaque place, celle d'un tri la cible de chaque élément.
    const reponse = (plateau) => ranger(plateau)
        ? [...plateau.querySelectorAll('[data-cible]')]
            .map((place) => place.querySelector('[data-element]')?.dataset.element ?? '').join(' ')
        : [...plateau.querySelectorAll('[data-element]')].sort((a, b) => rang(a) - rang(b))
            .map((element) => element.closest('[data-cible]')?.dataset.cible ?? '').join(' ');

    const compter = (plateau) => {
        const reste = restants(plateau);
        const [un, plusieurs, verbe] = ranger(plateau)
            ? ['place', 'places', 'remplir'] : ['élément', 'éléments', 'placer'];
        plateau.querySelector('[data-valider]').disabled = reste > 0;
        plateau.querySelector('.restants').textContent = reste === 0 ? ''
            : `Il reste ${reste} ${reste > 1 ? plusieurs : un} à ${verbe}.`;
        plateau.querySelector('input[name=reponse]').value = reponse(plateau);
    };

    const rendre = (plateau, element) => {
        plateau.querySelector(`[data-place="${element.dataset.element}"]`).append(element);
        nommer(element);
    };

    const placer = (plateau, cible) => {
        const element = choisi;
        const occupant = plateau.dataset.plateau !== 'classer'
            ? cible.querySelector('[data-depot] [data-element]') : null;
        if (refuse(element, cible) || occupant?.disabled) {
            return;
        }
        const depart = element.closest('[data-cible]');
        if (occupant && occupant !== element) {
            // T2 : deux places s'échangent, sauf si celle de départ est refusée à l'élément délogé.
            if (depart && !refuse(occupant, depart)) {
                depart.querySelector('[data-depot]').append(occupant);
                nommer(occupant);
            } else {
                rendre(plateau, occupant);
            }
        }
        cible.querySelector('[data-depot]').append(element);
        nommer(element);
        choisir(plateau, null);
        compter(plateau);
        ((restants(plateau) > 0 ? plateau.querySelector('[data-place] > [data-element]') : null)
            ?? plateau.querySelector('[data-valider]'))
            .focus({preventScroll: true});
    };

    // T1 : le glisser s'ajoute aux deux appuis. Sous 8 px de mouvement, c'est un appui. Lâché hors d'une place,
    // sur une place prise ou refusée, l'élément revient d'où il vient (G2).
    const SEUIL = 8;
    let glisse = null;
    let glisseFini = false;

    const lacher = () => {
        glisse.element.classList.remove('element--glisse');
        glisse.element.style.translate = '';
        glisse = null;
    };

    document.addEventListener('pointerdown', (evenement) => {
        const element = evenement.target.closest('[data-glisser] [data-element]:not(:disabled)');
        if (element && !glisse && evenement.button === 0 && ecran().hasAttribute('data-pret')) {
            glisse = {element, pointeur: evenement.pointerId, x: evenement.clientX, y: evenement.clientY, parti: false};
        }
    });

    document.addEventListener('pointermove', (evenement) => {
        if (evenement.pointerId !== glisse?.pointeur) {
            return;
        }
        const x = evenement.clientX - glisse.x;
        const y = evenement.clientY - glisse.y;
        if (!glisse.parti) {
            if (Math.hypot(x, y) < SEUIL) {
                return;
            }
            glisse.parti = true;
            glisse.element.classList.add('element--glisse');
            choisir(glisse.element.closest('[data-plateau]'), glisse.element);
        }
        evenement.preventDefault();
        glisse.element.style.translate = `${x}px ${y}px`;
    });

    document.addEventListener('pointerup', (evenement) => {
        if (evenement.pointerId !== glisse?.pointeur) {
            return;
        }
        const {element, parti} = glisse;
        if (!parti) {
            glisse = null;
            return;
        }
        const plateau = element.closest('[data-plateau]');
        const cible = document.elementFromPoint(evenement.clientX, evenement.clientY)?.closest('[data-cible]');
        lacher();
        if (cible && plateau.contains(cible)) {
            placer(plateau, cible);
        }
        if (choisi) {
            choisir(plateau, null);
        }
        // Le clic qui suit un glisser n'est pas un appui.
        glisseFini = true;
        setTimeout(() => { glisseFini = false; });
    });

    document.addEventListener('pointercancel', (evenement) => {
        if (evenement.pointerId === glisse?.pointeur) {
            const plateau = glisse.element.closest('[data-plateau]');
            lacher();
            choisir(plateau, null);
        }
    });

    document.addEventListener('click', (evenement) => {
        if (glisseFini && evenement.detail !== 0) {
            evenement.preventDefault();
            evenement.stopImmediatePropagation();
        }
    }, true);

    // Dénombrer (ADR-0014) : marquer, grouper et défaire ne vivent que dans la page. Le serveur revérifie.
    const denombrement = () => document.querySelector('[data-plateau="denombrer"]');

    const objets = (plateau) => [...plateau.querySelectorAll('[data-objet]')];

    // M11d : un objet s'annonce par sa ligne et sa place, qui dépendent du nombre de colonnes affiché.
    const nommerLesObjets = () => {
        const plateau = denombrement();
        if (!plateau) {
            return;
        }
        const colonnes = getComputedStyle(plateau.querySelector('.collection')).gridTemplateColumns.split(' ').length;
        objets(plateau).forEach((objet, k) => objet.setAttribute('aria-label',
            `Ligne ${Math.floor(k / colonnes) + 1}, place ${k % colonnes + 1}`));
    };

    const marquer = (objet, marque) => objet.setAttribute('aria-pressed', String(marque));

    // M11g : les nombres s'activent quand il reste moins de dix objets hors des paquets.
    const compterLesSeuls = (plateau, refus) => {
        const tous = objets(plateau);
        const repondable = tous.filter((objet) => !objet.classList.contains('objet--groupe')).length < 10;
        const emplacements = tous.map((objet) => objet.dataset.emplacement ?? '-').join(' ');
        for (const nombre of plateau.querySelectorAll('[data-nombre]')) {
            const ouvert = repondable && !nombre.dataset.essaye;
            nombre.value = ouvert ? `${nombre.dataset.nombre} ${emplacements}` : '';
            nombre.disabled = !ouvert;
        }
        plateau.querySelector('[data-message="refus"]').classList.toggle('invisible', !refus);
        plateau.querySelector('[data-message="attente"]').classList.toggle('invisible', refus || repondable);
    };

    const grouper = (plateau) => {
        const marques = objets(plateau).filter((objet) => objet.getAttribute('aria-pressed') === 'true');
        const libre = plateau.querySelector('[data-paquet].invisible');
        if (marques.length !== 10 || !libre) {
            compterLesSeuls(plateau, true);
            return;
        }
        for (const objet of marques) {
            objet.dataset.emplacement = libre.dataset.paquet;
            objet.classList.add('objet--groupe');
            marquer(objet, false);
        }
        libre.classList.remove('invisible');
        compterLesSeuls(plateau, false);
    };

    const defaire = (plateau, paquet) => {
        const rendus = objets(plateau).filter((objet) => objet.dataset.emplacement === paquet.dataset.paquet);
        for (const objet of rendus) {
            delete objet.dataset.emplacement;
            objet.classList.remove('objet--groupe');
            marquer(objet, true);
        }
        paquet.classList.add('invisible');
        compterLesSeuls(plateau, false);
        rendus[0].focus({preventScroll: true});
    };

    document.addEventListener('click', (evenement) => {
        const plateau = evenement.target.closest('[data-plateau="denombrer"]');
        const bouton = evenement.target.closest('button');
        if (!plateau || !bouton) {
            return;
        }
        if (bouton.matches('[data-objet]')) {
            marquer(bouton, bouton.getAttribute('aria-pressed') !== 'true');
            compterLesSeuls(plateau, false);
        } else if (bouton.matches('[data-grouper]')) {
            grouper(plateau);
        } else if (bouton.matches('[data-paquet]')) {
            defaire(plateau, bouton);
        }
    });

    // Droite graduée (ADR-0016) : le bouton radio coché est le curseur, sans calcul de position (M7c).
    const graduations = (droite) => [...droite.querySelectorAll('input[type=radio]')];

    const cocher = (radio) => {
        radio.checked = true;
        radio.dispatchEvent(new Event('change', {bubbles: true}));
    };

    // La graduation active suivante d'un côté du curseur : les essayées sont sautées, rien au bout.
    const voisine = (droite, sens) => {
        const radios = graduations(droite);
        for (let k = radios.findIndex((radio) => radio.checked) + sens; k >= 0 && k < radios.length; k += sens) {
            if (!radios[k].disabled) {
                return radios[k];
            }
        }
        return null;
    };

    // M7g : rien n'est actif tant qu'aucun curseur n'est posé.
    document.addEventListener('change', (evenement) => {
        const droite = evenement.target.closest('[data-droite]');
        if (droite) {
            droite.querySelectorAll('[data-valider], [data-pas]').forEach((bouton) => { bouton.disabled = false; });
            droite.querySelector('.choisir')?.classList.add('invisible');
        }
    });

    document.addEventListener('click', (evenement) => {
        const pas = evenement.target.closest('[data-pas]');
        const radio = pas && voisine(pas.closest('[data-droite]'), Number(pas.dataset.pas));
        if (radio) {
            cocher(radio);
        }
    });

    // M7n : la flèche du navigateur reviendrait au premier bout après le dernier.
    document.addEventListener('keydown', (evenement) => {
        const sens = {ArrowLeft: -1, ArrowRight: 1}[evenement.key];
        const droite = evenement.target.closest('[data-droite]');
        if (!sens || !droite || !evenement.target.matches('input[type=radio]')) {
            return;
        }
        evenement.preventDefault();
        const radio = graduations(droite).some((r) => r.checked) ? voisine(droite, sens) : evenement.target;
        if (radio) {
            cocher(radio);
            radio.focus({preventScroll: true});
        }
    });

    // M11m : « Quitter » ouvre le dialogue de l'écran quand il en a un, et la page reste.
    document.addEventListener('click', (evenement) => {
        const quitter = evenement.target.closest('.quitter');
        const dialogue = ecran()?.querySelector('[data-quitter]');
        if (quitter && dialogue?.showModal) {
            evenement.preventDefault();
            dialogue.addEventListener('close', () => quitter.focus(), {once: true});
            dialogue.showModal();
        }
    });

    window.addEventListener('resize', nommerLesObjets);
    nommerLesObjets();

    // B8 : un second appui au même endroit dans les 500 ms est ignoré. Le clavier n'a pas d'endroit. Au
    // dénombrement, deux objets voisins sont à moins de 30 px : on compare les boutons (M11l).
    let dernier = {bouton: null, a: 0};
    document.addEventListener('click', (evenement) => {
        if (!evenement.target.closest('[data-plateau]') || evenement.detail === 0) {
            return;
        }
        if (evenement.target.closest('[data-plateau="denombrer"]')) {
            const bouton = evenement.target.closest('button');
            if (bouton && bouton === dernier.bouton && evenement.timeStamp - dernier.a < DELAI) {
                evenement.preventDefault();
                evenement.stopImmediatePropagation();
            } else {
                dernier = {bouton, a: evenement.timeStamp};
            }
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
        const plateau = evenement.target.closest('[data-plateau]:not([data-plateau="denombrer"])');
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
        glisse = null;
        envoi = false;
        armer();
        nommerLesObjets();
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
