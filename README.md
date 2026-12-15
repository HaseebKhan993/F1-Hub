# F1-Hub · Android

**CP3490 · Software Engineering term project · Haseeb Khan**

F1 Hub is a native Kotlin Android app for following Formula 1. The in-app name is **Pitwall**. Pick a year, find a Grand Prix and open its complete finishing order. Compare drivers, teams and championships across the same season. The APK includes the 2024, 2025 and 2026 seasons and the 1950–2026 title archive.

**[Android installation and demo guide](docs/RunAndDemo.md)** · [Build and APK downloads](https://github.com/HaseebKhan993/F1-Hub/actions) · [Requirements](docs/RequirementsSpecification.md)

![App calendar, search and Monaco finishing order from the Android UI test](docs/android/races.jpg)

## Run on Android

1. Clone the repository or download and extract the source. Open the folder containing `settings.gradle.kts` in Android Studio.
2. Install Android SDK Platform 35 and Build-Tools 35.0.0. Choose JDK 21 for Gradle. Connect to the internet for the first sync.
3. Start a virtual Android phone in Device Manager or connect an Android device running API 26 or newer.
4. Select the **app** configuration and the device, then click **Run**. Tap the year at the top, choose **2024**, search for **Monaco** and open round 8.

To install a prebuilt APK, sign in to GitHub, open a successful **Verify F1 Hub** workflow and download the **F1-Hub-Android** artifact. Extract it and open `app-debug.apk` on Android. This is a debug build for coursework.

## Explore the app

| Tab | What to try |
| --- | --- |
| Calendar | Find an event by Grand Prix, city or circuit. |
| Results | View the winner, podium, points and complete result order. |
| Grid | Open a driver profile, then switch to Constructors and inspect a team. |
| Standings | Switch between driver and team championships. |
| Titles | Search by year, champion or team and see career title totals. |

![Android driver profile, constructor profile and standings](docs/android/grid.jpg)

The optional refresh uses Jolpica F1. Older season data depends on provider coverage. If a download fails, the current season remains available. Screen captures in this guide come from a simulated Android 15 activity using Robolectric.

## Developer commands

Run at the project root. On Windows PowerShell replace `bash gradlew` with `.\gradlew.bat`.

```sh
bash gradlew :app:assembleDebug :app:testDebugUnitTest :test
bash gradlew :app:installDebug
```

The first command builds the APK and runs the Android UI test and shared logic tests. The second installs on a running emulator or authorised Android device. The APK is in `app/build/outputs/apk/debug/`.

## Coursework

| Material | Open |
| --- | --- |
| Planning | [Proposal](docs/ProjectProposal.md) · [Repository organisation](docs/RepositoryOrganization.md) |
| Specification | [Requirements specification](docs/RequirementsSpecification.md) · [Product backlog](docs/ProductBacklog.md) · [User stories](docs/UserStories.md) |
| Design | [Use case diagrams](docs/UseCaseDiagrams.md) · [Activity diagrams](docs/ActivityDiagrams.md) |
| Verification | [Tests](docs/Testing.md) · [Demo script](docs/Demo.md) · [Run and demo](docs/RunAndDemo.md) |
| Project notes | [Data sources and development assistance](docs/DataSources.md) · [Optional desktop version](docs/Desktop.md) |

Race data by [Jolpica F1](https://github.com/jolpica/jolpica-f1). Trimmed and combined snapshots are shared under [CC BY-NC-SA 4.0](https://creativecommons.org/licenses/by-nc-sa/4.0/). This educational project is independent of Formula 1 and its teams.
