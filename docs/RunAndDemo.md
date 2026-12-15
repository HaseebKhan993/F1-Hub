# F1 Hub · Android setup and demo

**F1 Hub** is the name under the launcher icon. **Pitwall** is the name inside the app. The Android app is the `app` module. Use a phone running Android 8.0 (API 26) or newer, or an Android Studio virtual device. An iPhone can display this guide, but cannot install an Android APK.

[Install the APK](#1-install-the-apk) · [Use Android Studio](#2-run-the-source-in-android-studio) · [Demo](#3-two-minute-phone-demo) · [Tests](#4-run-the-tests)

![Android calendar, search and race result](android/races.jpg)

## 1. Install the APK

This is the shortest route for trying the app on an Android phone.

1. Download the supplied debug APK to your Android phone. If you received a ZIP, extract it in Files first. The installable file ends in `.apk`.
2. Open **Files → Downloads** and tap the APK. Verify it came from this project. If Android asks for installation permission, allow only the app you used to open the file, then return to the installer. You can turn that permission off after installation.
3. Tap **Install → Open**. The app opens to the 2026 race calendar. It needs no account, Java installation on your phone or internet connection for the bundled seasons.
4. For a reproducible demonstration, tap **2026** in the top bar and select **2024**. Leave the refresh button alone until the end.

**Get an APK from GitHub.** Sign in, open [Actions](https://github.com/HaseebKhan993/F1-Hub/actions), select a successful **Verify F1 Hub** run and download **F1-Hub-Android** under Artifacts. Extract the ZIP to find `app-debug.apk`. If an artifact expires, build from source below. The green Code button downloads source files.

**Installation conflicts.** Different computers and CI runs can sign debug builds with different keys. If Android reports a signature conflict, use a build from the same signing environment or remove only the earlier F1 Hub test installation before reinstalling. Removing it clears its local app data. Keep Play Protect enabled.

## 2. Run the source in Android Studio

This route works even if you only have an iPhone and a laptop.

1. Install [Android Studio](https://developer.android.com/studio) on a laptop. In **SDK Manager**, install Android SDK Platform 35, Android SDK Build-Tools 35.0.0 and Android SDK Platform-Tools. Install Android Emulator if using a virtual phone.
2. On [GitHub](https://github.com/HaseebKhan993/F1-Hub), choose **Code → Download ZIP** and extract the ZIP. Alternatively, use Git.

```sh
git clone https://github.com/HaseebKhan993/F1-Hub.git
cd F1-Hub
```

3. In Android Studio choose **File → Open**. Select the outer project folder containing `settings.gradle.kts`, `gradlew`, `app` and `core`. Use JDK 21 for Gradle. Keep the internet connected during the first sync and wait for it to finish.
4. Choose your target.

   - **Virtual phone** — Open **Tools → Device Manager**, create a phone such as a Pixel, select an Android 15 (API 35) system image matching the computer, and start it. Wait until its home screen appears.
   - **Physical Android** — Enable Developer options and USB debugging on your phone. Connect it with a USB data cable, approve your own computer when prompted and select it in the device menu. Turn USB debugging off after the demonstration if you no longer need it.

5. Select **app** in the run configuration and the Android device in the device menu. Click the green **Run ▶** button. Android Studio builds, installs and opens F1 Hub. The desktop Gradle task `run` launches a different window.
6. Confirm you see **Calendar**, **Results**, **Grid**, **Standings** and **Titles** at the bottom. Grid contains both driver and constructor profiles.

For another way to try the APK, start an [Android emulator](https://developer.android.com/studio/run/emulator) and drag the extracted APK onto its screen. Open F1 Hub from the app drawer.

## 3. Two-minute phone demo

**Opening line** — “F1 Hub lets a fan explore a season, check race results and compare championships in one Android app. I’ll use the saved 2024 season so the demo works offline.”

| Time | Tap or type | What to show |
| --- | --- | --- |
| 0:00 | **Calendar → 2026 → 2024** | Point out the saved season, race dates, circuits and locations. The finale appears because this season has finished. |
| 0:15 | Search `monaco`, then tap **Monaco Grand Prix** | Round 8 was on 26 May. Leclerc, Piastri and Sainz finished on the podium. Scroll down to entry 20. |
| 0:35 | **Grid → Drivers → Max Verstappen** | Show Red Bull, nationality, 437 points, 9 wins and 14 podiums. |
| 0:50 | Tap **Back → Constructors → McLaren** | Show Norris and Piastri, 666 points, 6 wins, 21 podiums and past drivers’ titles. |
| 1:05 | **Standings → Drivers**, then **Constructors** | Verstappen led the drivers. McLaren finished 14 points ahead of Ferrari. |
| 1:25 | **Titles** and enter `2020` | Hamilton won with Mercedes. Seven is the number of career titles recorded for him. |
| 1:40 | **Results** and enter `xyz`, clear with **×**, then type `monaco` | Unmatched text has a clear response. Selecting a race shows the same details as the calendar. |
| 1:55 | Return to **Calendar** | Point to the refresh icon. The phone can download a season from Jolpica and keep it in memory. |

![Android driver, team and standings screens](android/grid.jpg)

![Constructor standings, title search and race search](android/history.jpg)

**Optional network checks** — With the phone online, select 2023. Wait for **Jolpica download** and check that the year menu says **Loaded**. For the fallback test, select 2024, switch on airplane mode with Wi-Fi off, tap the refresh icon, dismiss the error and open a saved event. Restore the phone's network settings afterwards.

## 4. Run the tests

Open the Android Studio terminal at the project root. The first test run needs internet access for Gradle and Robolectric.

**Windows PowerShell**

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :test
```

**macOS or Linux**

```sh
bash gradlew :app:assembleDebug :app:testDebugUnitTest :test
```

- The installable debug APK is in `app/build/outputs/apk/debug/app-debug.apk`.
- The simulated phone test report is in `app/build/reports/tests/testDebugUnitTest/index.html`. Captures are generated in `app/build/phone-preview/`.
- The shared logic test report is in `build/reports/tests/test/index.html`.
- To install on a connected emulator or authorised Android phone, run `bash gradlew :app:installDebug` on macOS or Linux, or `.\gradlew.bat :app:installDebug` in PowerShell. Then tap F1 Hub.

## 5. Explain the design

- **Android UI** — Kotlin and Jetpack Compose draw the phone screens. The view model keeps season data across rotation.
- **Data** — A Java HTTPS client fetches Jolpica JSON in the background. Kotlin groups results by round, including races split across pages.
- **Statistics** — Published standings provide points. The app counts top-three Grand Prix results for podiums. Sprint points help explain why adding only race points can give a different total.
- **Offline use** — The APK includes the 2024–26 seasons and the 1950–2026 drivers’ title archive. Earlier season downloads are session-only.

## Troubleshooting

| Problem | Check |
| --- | --- |
| No Run configuration | Open the folder with `settings.gradle.kts`, finish sync and choose **app**. |
| No target device | Start a virtual device or connect and authorise an Android phone. |
| SDK location missing | Install API 35 in SDK Manager and use Android Studio to open the project. |
| Only a desktop window appears | Select the Android **app** target. The desktop JAR cannot be installed on Android. |
| No data from a live refresh | Keep the current season, check your connection and try later. Repeated refreshes may trigger rate limits. |

[Requirements](RequirementsSpecification.md) · [Stories](UserStories.md) · [Backlog](ProductBacklog.md) · [Use cases](UseCaseDiagrams.md) · [Activities](ActivityDiagrams.md) · [Testing](Testing.md) · [Data sources](DataSources.md) · [Optional desktop guide](Desktop.md)
