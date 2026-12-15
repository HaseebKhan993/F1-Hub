# Repository organization

The repository root is the folder containing `settings.gradle.kts`. All paths below are relative to that folder.

| Path | Responsibility |
| --- | --- |
| [README.md](../README.md) | Entry point, setup, feature overview and document index |
| [build.gradle.kts](../build.gradle.kts), [settings.gradle.kts](../settings.gradle.kts), [gradle.properties](../gradle.properties) | JVM target, Kotlin and Compose plugins, dependencies and project settings |
| [gradle/wrapper](../gradle/wrapper), [gradlew](../gradlew), [gradlew.bat](../gradlew.bat) | Versioned Gradle launcher, including its required small wrapper JAR |
| [app](../app) | Android application, manifest, mobile UI, view model and phone tests |
| [core/src/main/kotlin/pitwall](../core/src/main/kotlin/pitwall) | Shared data model, archive reader, season loader and searches |
| [shared-ui](../shared-ui) | Compose branding, race car and team colours |
| [src/main/kotlin/pitwall](../src/main/kotlin/pitwall) | Companion desktop UI |
| [core/src/main/java/pitwall](../core/src/main/java/pitwall) | HTTPS client, timeouts and throttling |
| [core/src/main/resources/data](../core/src/main/resources/data) | Offline JSON snapshots and champions |
| [src/test/kotlin/pitwall](../src/test/kotlin/pitwall) | Repeatable JUnit tests with no network dependency |
| [docs](.) | Proposal, requirements, backlog, stories, diagrams, testing and demo |
| [diagrams](diagrams) and [screenshots](screenshots) | PlantUML sources, rendered PNG files and Android and desktop captures |
| [.github/workflows/verify.yml](../.github/workflows/verify.yml) | Android and desktop test and packaging workflow for GitHub Actions |
| [.gitignore](../.gitignore) and [.gitattributes](../.gitattributes) | Build exclusions, line endings and binary handling |

## Data flow

1. `MainActivity.kt` opens the Android interface. Its `SeasonModel` loads the default offline season in the background and keeps the selected data when the device rotates.
2. `Repository.kt` parses JSON with kotlinx.serialization. The offline files contain trimmed Jolpica response objects. Online data passes through the same decoder.
3. `Jolpica.java` fetches HTTPS responses on a background dispatcher. The loader joins different pages by round and sorts the finishers by position.
4. `Season.kt` calculates podiums, line-ups, upcoming races and search matches. On Android, `Browser.kt` lists the available records and `Details.kt` shows individual results and profiles. The desktop build uses `Main.kt`, `Races.kt` and `People.kt`.
5. A successful refresh replaces the selected season and remains in memory for the session. A failed refresh leaves the previous season untouched. Downloads last for the current session.

## Version control

Keep source, wrapper files, tests, diagrams and documentation under version control. Generated build directories and machine-specific IDE settings are excluded. Each later change should have a descriptive commit and a passing test run. Preserve existing commits when integrating with a course repository.
