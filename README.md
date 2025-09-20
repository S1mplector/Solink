# Solink Poetry Workspace

Multi-module Java 21 + JavaFX application following Clean Architecture.

## Modules
- `solink-domain`: pure domain model (`com.solink.poetry.domain.*`). No framework deps.
- `solink-application`: use cases and ports (`com.solink.poetry.application.*`). Depends on domain only.
- `solink-infrastructure`: adapters implementing ports (`com.solink.poetry.infrastructure.*`). Depends on application.
- `solink-presentation-javafx`: JavaFX UI (`com.solink.poetry.presentation.*`). Depends on application.
- `solink-bootstrap`: composition root, wires concrete adapters and starts JavaFX.

## Build
Requirements:
- JDK 21
- Maven 3.9+

Build all:
```bash
mvn -q -DskipTests install
```

## Run (macOS Apple Silicon)
```bash
mvn -q -pl solink-bootstrap -Pmac javafx:run
```

Profiles set `javafx.platform` classifiers automatically. Use `-Pwin` or `-Plinux` on those OSes.

## Initial Use Cases
- CreatePoem: add a new poem with title, body, tags.
- ListPoems: list all poems.

## Notes
- No JPMS (module-info.java) initially to keep JavaFX friction low. Can be added later.
- No DI framework; manual wiring in `solink-bootstrap` using `ServiceLocator`.
