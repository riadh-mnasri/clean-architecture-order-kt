# clean-architecture-order-kt

A minimal Kotlin example of Clean Architecture (the four circles), built on the same domain as [hexagonal-order-kt](https://github.com/riadh-mnasri/hexagonal-order-kt): **placing an order**.

This repo is the direct companion to the [Clean Architecture](https://archi3-dusky.vercel.app/en/clean-architecture) article on the [archi3](https://archi3-dusky.vercel.app) site, which explains the concept in depth. This is the full, tested code behind the article's snippets.

*(Version française : [README.md](README.md))*

## What it shows

Robert C. Martin's four circles, each in its own package:

```
src/main/kotlin/.../
  entities/           circle 1: the most general business rules
  usecases/           circle 2: orchestration + input/output boundaries
  interfaceadapters/  circle 3: controller (translates a request) + presenter (formats a response)
  frameworksdrivers/  circle 4: in-memory adapter + entry point (composition root)
```

The Dependency Rule is followed strictly: `entities` imports nothing, `usecases` only imports `entities`, `interfaceadapters` imports `usecases` and `entities`, and `frameworksdrivers` is the only package allowed to know about everything (it is the composition root).

Compare with [hexagonal-order-kt](https://github.com/riadh-mnasri/hexagonal-order-kt): same domain, but hexagonal architecture does not explicitly separate an "Interface Adapters" layer from the rest of the application core. That is the concrete difference between the two approaches.

## Run it

```bash
./gradlew test    # unit tests for each circle
./gradlew run     # runs the command-line example
```

## Stack

- Kotlin 2.0 / JVM 17
- Gradle (wrapper included)
- JUnit 5 + AssertJ

## License

MIT, see [LICENSE](LICENSE).

---

© 2026 Riadh MNASRI
