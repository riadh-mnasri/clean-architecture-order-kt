# clean-architecture-order-kt

Exemple Kotlin minimal de Clean Architecture (les quatre cercles), sur le même domaine que [hexagonal-order-kt](https://github.com/riadh-mnasri/hexagonal-order-kt) : **passer une commande**.

Ce repo est le complément direct de l'article [Clean Architecture](https://archi3-dusky.vercel.app/fr/clean-architecture) du site [archi3](https://archi3-dusky.vercel.app), qui explique le concept en détail. Ici, c'est le code complet et testé derrière les extraits de l'article.

*(English version: [README.en.md](README.en.md))*

## Ce que ça illustre

Les quatre cercles de Robert C. Martin, chacun dans son propre package :

```
src/main/kotlin/.../
  entities/           cercle 1 : règles métier les plus générales
  usecases/           cercle 2 : orchestration + input/output boundaries
  interfaceadapters/  cercle 3 : controller (traduit une requête) + presenter (formate une réponse)
  frameworksdrivers/  cercle 4 : adaptateur mémoire + point d'entrée (composition root)
```

La règle de dépendance est respectée strictement : `entities` n'importe rien, `usecases` importe seulement `entities`, `interfaceadapters` importe `usecases` et `entities`, et `frameworksdrivers` est le seul package autorisé à tout connaître (c'est la racine de composition).

À comparer avec [hexagonal-order-kt](https://github.com/riadh-mnasri/hexagonal-order-kt) : même domaine, mais l'hexagonale ne distingue pas explicitement une couche "Interface Adapters" séparée du reste du cœur applicatif. C'est la différence concrète entre les deux approches.

## Lancer

```bash
./gradlew test    # tests unitaires de chaque cercle
./gradlew run     # exécute l'exemple en ligne de commande
```

## Stack

- Kotlin 2.0 / JVM 17
- Gradle (wrapper inclus)
- JUnit 5 + AssertJ

## Licence

MIT, voir [LICENSE](LICENSE).

---

© 2026 Riadh MNASRI
