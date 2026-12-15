# F1 Hub

F1 Hub is an Android app for finding Formula 1 races, checking results and comparing drivers and teams across seasons. The name under the app icon is **F1 Hub**. The header inside the app says **Pitwall**.

**Course** · CP3490 Software Engineering, Fall 2026 · College of the North Atlantic

**Instructor** · Lori Hogan

## Team

- Haseeb Khan (individual project)

## Problem Statement

Finding a past race can mean checking a calendar for the date, another site for the finishing order and a third for the championship standings. F1 Hub keeps the same season selected while the fan moves between those records.

## Application Context

The app opens on the 2026 calendar. The 2024, 2025 and 2026 seasons are included on the phone. A fan can also request an older season or refresh the current selection using Jolpica F1. The drivers' champions archive covers 1950 to 2026 and works offline.

## Stakeholder Analysis

Regular fans use the app to check races and rankings. New fans can look up a driver, see which team they raced for and find past champions. The student developer is responsible for the app and its documentation. The instructor evaluates the project and working features.

## Key Features

- **Race calendar** — Browse dates, circuits and locations, and find the next scheduled race.
- **Driver profiles** — Check a driver's team, nationality, points, wins and podiums.
- **Constructor profiles** — See a team's drivers, season results and earlier drivers' titles.
- **Championship standings** — Compare positions and points for drivers and teams.
- **World champions** — Search by year, driver or team and see career title counts.
- **Historical race results** — Open a Grand Prix to see its podium and full finishing order.

## Documentation

| Document | Contents |
| --- | --- |
| [Project Proposal](docs/ProjectProposal.md) | Problem, stakeholders, proposed features and technology |
| [Repository Organization](#repository-structure) | Source code, data, tests and documentation locations |
| [Requirements Specification](docs/RequirementsSpecification.md) | [Functional](docs/RequirementsSpecification.md#2-functional-requirements) and [non-functional](docs/RequirementsSpecification.md#3-non-functional-requirements) requirements |
| [User Stories](docs/UserStories.md) | Fan tasks and acceptance criteria |
| [Product Backlog](docs/ProductBacklog.md) | Priorities, stories and related requirements |
| [Use Case Diagram](docs/UseCaseDiagram.pdf) | The fan, the Android app and Jolpica F1 |
| [Activity Diagrams](docs/ActivityDiagrams.pdf) | Eight flows with actions for the fan, app and data layer |

## Running the App

1. Clone this repository or download and extract it. In [Android Studio](https://developer.android.com/studio), open **[src/F1-Hub](src/F1-Hub/)**, the folder containing `settings.gradle.kts`.
2. Set the Gradle JDK to 21. Install Android SDK Platform 35 and Build-Tools 35.0.0 in SDK Manager. Let Gradle sync with an internet connection.
3. Start a virtual phone in Device Manager or connect an Android 8.0 or newer phone with USB debugging enabled.
4. Select **app**, choose the phone and press **Run**.

**Two-feature demo** — Use the included 2024 season. No internet connection is needed after installation.

1. **PB-02 · Calendar.** Tap **2026**, choose **2024** and search for **Monaco**. Show round 8 at Circuit de Monaco on 26 May.
2. **PB-03 · Race results.** Tap **Monaco Grand Prix**. Show Charles Leclerc, Oscar Piastri and Carlos Sainz on the podium, then scroll to position 20.

## Running the Tests

From [src/F1-Hub](src/F1-Hub/), run the shared logic tests and the simulated Android UI test.

```sh
./gradlew :test :app:testDebugUnitTest
```

On Windows PowerShell, use `.\gradlew.bat :test :app:testDebugUnitTest`. The [GitHub workflow](.github/workflows/verify.yml) also builds a debug APK.

## Architecture

[MainActivity.kt](src/F1-Hub/app/src/main/kotlin/pitwall/android/MainActivity.kt) holds the selected season in a view model. [Browser.kt](src/F1-Hub/app/src/main/kotlin/pitwall/android/Browser.kt) shows lists and [Details.kt](src/F1-Hub/app/src/main/kotlin/pitwall/android/Details.kt) shows the selected record. [Repository.kt](src/F1-Hub/core/src/main/kotlin/pitwall/Repository.kt) combines race results by round. [Season.kt](src/F1-Hub/core/src/main/kotlin/pitwall/Season.kt) handles searches, podiums and team line-ups.

## Technologies Used

- Kotlin, Java, Android Studio and Jetpack Compose
- Gradle, Git and GitHub Actions
- kotlinx.serialization, JSON and the Jolpica F1 REST API
- JUnit, Robolectric and Compose UI testing

The bundled files combine and trim [Jolpica F1](https://github.com/jolpica/jolpica-f1) data under [CC BY-NC-SA 4.0](https://creativecommons.org/licenses/by-nc-sa/4.0/).

## Use of AI Tools

OpenAI ChatGPT/Codex generated the implementation, tests and documentation from the project proposal and course email. [TravelPlanner](https://github.com/nick23-jpg/TravelPlanner) was the reference for the repository layout.

## Repository Structure

| Location | Purpose |
| --- | --- |
| [README.md](README.md) and [docs](docs/) | Project overview, coursework and UML diagrams |
| [src/F1-Hub](src/F1-Hub/) | Android Studio project, Gradle settings and wrapper |
| [app/src/main](src/F1-Hub/app/src/main/) | Android screens, manifest and resources |
| [core/src/main](src/F1-Hub/core/src/main/) | Season model, [Java API client](src/F1-Hub/core/src/main/java/pitwall/Jolpica.java) and [offline JSON files](src/F1-Hub/core/src/main/resources/data/) |
| [shared-ui](src/F1-Hub/shared-ui/) | Compose graphics and team colours |
| [app/src/test](src/F1-Hub/app/src/test/) and [src/test](src/F1-Hub/src/test/) | Android interaction test and shared season tests |
| [src/main](src/F1-Hub/src/main/) | Companion desktop interface |
| [GitHub Actions](.github/workflows/verify.yml) | Build and test workflow |
