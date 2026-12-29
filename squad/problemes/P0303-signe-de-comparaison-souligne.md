# P0303 - Un signe "<" placé dans l'énoncé et souligné se lit "≤"

- Statut : résolu
- Trouvé par `lea-dev`, le 2026-12-28, sprint s01
- Propriétaire : `lea-dev`, pour appliquer la décision de `nadia-prof`

## Symptôme

À la confirmation et à la révélation, la réponse remplace "___" en gras souligné (design, section 4.3). Avec
"<" ou ">", l'enfant voit "8 ≤ 15" ou "15 ≥ 8".

## Preuve

Capture à 360 px de `cp-comparer-nombres` (textes de `69d13a14`), item 1, à la révélation : "8 ___ 15" affiche
un "<" gras avec un trait dessous.

## Cause

Le soulignement de `.reponse-placee` touche le bas du signe.

## Correction

**Acceptée par `nadia-prof`, le 2026-12-28, à appliquer.** "≤" est un autre signe, que la compétence du paquet
(<, >, =) ne contient pas : l'énoncé complété doit montrer exactement le signe choisi.

- Quand la réponse placée est "<", ">" ou "=" : gras, fond `--designe`, **aucun soulignement**, à la
  confirmation et à la révélation. "=" est compris, car souligné il montre trois traits.
- Toute autre réponse placée reste en gras souligné (design, section 4.3).

Base : page jetable hors dépôt, `recreo.css` et Andika, énoncé à 40 px sur `--paille`. Les trois signes se
lisent sans trait ajouté et le fond se voit. Contraste de l'encre : 10,35 (design, section 3). Dans les paquets
servis, seuls les 24 items de `cp-comparer-nombres` placent un de ces signes dans l'énoncé. Il n'a pas de mot
désigné, donc le fond n'y a pas deux sens.

**Vérifié par `nadia-prof` en jouant, le 2026-12-29** : `cp-comparer-nombres`, à 360 et 744 px, montre "<", ">" et "="
sans trait dessous. Les trois signes ont été vus à la révélation aux deux fenêtres.
