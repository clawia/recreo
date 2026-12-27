# ADR-0001 - Socle Maven, Java 25 et règles d'architecture

- **Date** : 2026-12-27
- **Auteur** : `theo-archi`
- **Statut** : Acceptée

## Contexte

`DEC-0001` demande Java 25, avec repli sur 21 si le JDK ou ArchUnit ne le permettent pas, et une
mécanique séparée du contenu.

## Décision

**Java 25, sans repli.** Le JDK vient de la toolchain Maven, sans fournisseur imposé.
`VersionJavaTest` lit la version de la JVM de test et celle du bytecode, `ArchitectureTest` prouve
qu'ArchUnit lit ce bytecode. Les versions des dépendances sont dans le `pom.xml` parent.

**Cinq modules** : `domain`, `application`, `adapters/adapter-web`, `adapters/adapter-content`,
`bootstrap`. Le livrable est `bootstrap/target/recreo.jar`. Paquets Java :
`com.recreo.{domain,application,adapters.web,adapters.content,bootstrap}`.

**ArchUnit sans son moteur JUnit.** Les règles sont vérifiées dans des tests JUnit ordinaires :
la même règle s'applique à `com.recreo` et aux classes fautives du paquet `fautif`.

**Une mécanique ne dépend pas du contenu.** `domain.mechanic` définit les données qu'elle reçoit ;
`domain.content` peut dépendre de `domain.mechanic`, jamais l'inverse.

**htmx vient d'un webjar.** La page porte son empreinte SRI, le navigateur refuse un fichier modifié.
Monter la version demande de changer le `pom.xml`, l'adresse et l'empreinte de la page, et
`AccueilTest`.

**Aucun test ne nomme un paquet réel.** Un paquet de contenu est servi depuis
`adapters/adapter-content/src/main/resources/contenu/<identifiant>.yaml`. `verifier-depot.py` refuse
un fichier de `src/test` qui écrit cet identifiant hors commentaire. Un test générique parcourt tous
les paquets ou emploie un paquet fictif.

## Règles exécutables

| Règle | Où | État au sprint 0 |
|---|---|---|
| Toute classe est dans une couche | `ArchitectureTest` | garde `adapters.web` et `bootstrap` |
| Un adapter ignore `bootstrap` | `ArchitectureTest` | garde `adapters.web` |
| Les adapters s'ignorent entre eux | `ArchitectureTest` | un seul adapter a des classes, rien à opposer |
| `domain` ne connaît que Java | `ArchitectureTest` | **aucune classe à garder** |
| `application` ne connaît que `domain` | `ArchitectureTest` | **aucune classe à garder** |
| Spring seulement dans les adapters et `bootstrap` | `ArchitectureTest` | **aucune classe à garder** |
| Une mécanique ignore le contenu | `ArchitectureTest` | **aucune classe à garder** |
| Aucun test dédié à un paquet | `verifier-depot.py` | **aucun paquet à garder** |

Les quatre règles ArchUnit sans classe sont listées dans `SANS_CLASSE_A_GARDER`. Le test échoue dès
qu'une classe arrive, jusqu'à ce que la règle soit retirée de la liste.

## Conséquences

- Compiler demande un JDK 25 déclaré dans `~/.m2/toolchains.xml`. Lancer le jar demande Java 25.
- Le premier `mvn verify` télécharge les navigateurs de Playwright.
- Mesuré sur les classes `*Test` de `round-two`, le garde-fou des paquets refuse les 157 classes
  `Paquet*Test` et 25 des 181 autres, qui nomment aussi un paquet réel. Il ne voit pas un test qui
  désigne son paquet autrement, par un titre de jeu ou une ligne de référentiel, ni un paquet rangé
  hors de `contenu/`.
- Le test de débordement mesure la largeur défilable de la page. Il ne voit pas un texte coupé à
  l'intérieur d'un bloc.
