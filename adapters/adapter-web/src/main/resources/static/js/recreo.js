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

    document.addEventListener('htmx:beforeRequest', () => ecran()?.removeAttribute('data-pret'));
    document.addEventListener('htmx:afterRequest', (evenement) => {
        if (!evenement.detail.successful) {
            armer();
        }
    });

    document.addEventListener('htmx:afterSettle', () => {
        armer();
        // Jamais sur "Continuer" : une touche Entrée maintenue passerait l'explication.
        const bloc = ecran()?.querySelector('[data-verdict]') ?? ecran()?.querySelector('[data-enonce], h1[tabindex]');
        bloc?.focus({preventScroll: true});
        window.scrollTo(0, 0);
    });

    // Le clavier de l'appareil couvre le bas : l'énoncé monte en haut de la fenêtre.
    document.addEventListener('focusin', (evenement) => {
        if (evenement.target.matches('[data-saisie]')) {
            ecran().querySelector('[data-enonce]')?.scrollIntoView({block: 'start'});
        }
    });

    armer();
})();
