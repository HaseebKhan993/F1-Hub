# F1-Hub
An application for Formula 1 enthusiasts to view race calendars, driver and constructor standings, previous world champions and historical race results.

## Pitwall

**CP3490 · Software Engineering term project · Haseeb Khan**

Pitwall is a desktop Formula 1 reference app. Find a Grand Prix, read the finishing order and compare driver and constructor standings without leaving the selected season. The app opens with local data and offers an optional Jolpica F1 refresh.

**[Start here · Illustrated run and demo guide](docs/RunAndDemo.md)**

![Pitwall desktop calendar](docs/screenshots/start.png)

## Run the source project

Install a desktop [JDK 21](https://adoptium.net/temurin/releases/?version=21). Open a terminal in the directory that contains this README and `settings.gradle.kts`. Check `java -version`. Use the included Gradle wrapper. The first build needs internet access for dependencies.

| Task | Windows PowerShell | macOS or Linux |
| --- | --- | --- |
| Start the desktop app | `.\gradlew.bat run` | `bash gradlew run` |
| Run JUnit tests | `.\gradlew.bat test` | `bash gradlew test` |
| Repeat tests offline after setup | `.\gradlew.bat --offline test --rerun-tasks` | `bash gradlew --offline test --rerun-tasks` |
| Build a JAR for this computer | `.\gradlew.bat packageUberJarForCurrentOS` | `bash gradlew packageUberJarForCurrentOS` |

For Android Studio or IntelliJ IDEA, open the project root, use JDK 21 for Gradle, wait for sync and run the same command in the IDE terminal. The target is Compose Desktop on the JVM. No emulator, Android SDK, API key, database or local server is needed.

The packaged file appears in `build/compose/jars/`. Run it with `java -jar` followed by its actual filename or full path. The Gradle run task stays active until the window is closed.

## Try the six views

1. **Race calendar** · Select 2024 and search for Monaco. Click the result.
2. **Race results** · Check the podium and scroll through all 20 entries.
3. **Drivers** · Inspect Max Verstappen's team, wins, podiums and points.
4. **Constructors** · Select McLaren to see its line-up and achievements.
5. **Standings** · Switch between the two championships.
6. **World champions** · Search for 2020 to see Lewis Hamilton's record.

The offline seasons are 2024, 2025 and 2026. The archive covers drivers’ champions from 1950 through 2026. Earlier seasons use the network and depend on API coverage. **Refresh online** requests the selected season. The sidebar identifies the source. If a request fails, the previous season remains available.

## Documentation

| Project material | File |
| --- | --- |
| Scope and stakeholders | [Project proposal](docs/ProjectProposal.md) |
| Folder structure and architecture | [Repository organization](docs/RepositoryOrganization.md) |
| Functional and non-functional requirements | [Requirements specification](docs/RequirementsSpecification.md) |
| Priorities, effort and traceability | [Product backlog](docs/ProductBacklog.md) |
| Acceptance criteria | [User stories](docs/UserStories.md) |
| Actors and interactions | [Use case diagrams](docs/UseCaseDiagrams.md) |
| Decisions and alternate flows | [Activity diagrams](docs/ActivityDiagrams.md) |
| Verification and known limits | [Testing](docs/Testing.md) |
| Presentation | [Demonstration guide](docs/Demo.md) |
| Data, licence and development assistance | [Data sources](docs/DataSources.md) |

## Data credit

Race data by [Jolpica F1](https://github.com/jolpica/jolpica-f1). Trimmed and combined snapshots are shared under [CC BY-NC-SA 4.0](https://creativecommons.org/licenses/by-nc-sa/4.0/). This educational project is independent of Formula 1 and its teams.
