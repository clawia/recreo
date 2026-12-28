// Gestes seulement : les règles du jeu sont côté serveur.
(() => {
  const DELAI = 500;
  let minuterie;

  // V7 : pendant DELAI après l'affichage, un appui sur [data-attente] est ignoré. #jeu porte data-pret ensuite.
  const armer = () => {
    const jeu = document.getElementById('jeu');
    delete jeu.dataset.pret;
    clearTimeout(minuterie);
    minuterie = setTimeout(() => { jeu.dataset.pret = ''; }, DELAI);
  };

  const retenir = (evenement) => {
    if (evenement.type === 'keydown' && evenement.key !== 'Enter' && evenement.key !== ' ') {
      return;
    }
    const cible = evenement.target.closest('[data-attente]');
    if (cible && !cible.closest('#jeu').hasAttribute('data-pret')) {
      evenement.preventDefault();
      evenement.stopPropagation();
    }
  };

  document.addEventListener('click', retenir, true);
  document.addEventListener('keydown', retenir, true);

  // D8 : l'échange supprime le bouton actif, le focus va au verdict ou à l'énoncé, page remise en haut.
  document.addEventListener('htmx:afterSettle', () => {
    armer();
    document.querySelector('#jeu [data-focus]')?.focus({ preventScroll: true });
    window.scrollTo(0, 0);
  });

  armer();
})();
