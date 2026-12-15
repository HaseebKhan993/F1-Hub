# Optional desktop build

For the Android project, see the [phone guide](RunAndDemo.md). The shared Gradle build also needs Android SDK 35 installed. Use the desktop JAR to run without development tools.

Pitwall is the desktop app in this repository. Use a Windows, macOS or Linux computer. You can review these screenshots on a phone. To interact with the app, launch the desktop window using either route below.

[Run the project](#1-run-the-project) · [Rehearse the demo](#2-rehearse-the-demo) · [Test end to end](#3-test-end-to-end) · [Troubleshooting](#4-troubleshooting)

![Opening screen showing the season menu and race calendar](screenshots/start.png)

## 1. Run the project

### Start here

1. Install [Temurin JDK 21](https://adoptium.net/temurin/releases/?version=21). Choose your operating system and processor. Use AArch64 for Apple silicon Macs or x64 for Intel Macs and most Windows laptops.
2. Open PowerShell on Windows or Terminal on macOS or Linux. Run the commands below. Both should report version 21.

```sh
java -version
javac -version
```

### Route A · Run the source from GitHub

1. Open [HaseebKhan993/F1-Hub](https://github.com/HaseebKhan993/F1-Hub). Choose **Code → Download ZIP** and extract it. Alternatively, if you have Git, run `git clone https://github.com/HaseebKhan993/F1-Hub.git` and then `cd F1-Hub`.
2. Open the folder containing **gradlew**, **gradlew.bat**, **settings.gradle.kts**, **src** and **docs**. A GitHub ZIP usually extracts to **F1-Hub-main**.
3. In Android Studio or IntelliJ IDEA, select **File → Open**, choose that folder, set the Gradle JDK to 21 and open the IDE terminal. You can also use PowerShell or Terminal directly. To change folders, type `cd` followed by a space, drag the extracted folder into the terminal and press Enter.
4. Connect to the internet for the first build. Run the first command for your operating system. Wait for **BUILD SUCCESSFUL**, then run the second command.

**Windows PowerShell**

```powershell
.\gradlew.bat :clean :test
.\gradlew.bat run
```

**macOS or Linux**

```sh
bash gradlew :clean :test
bash gradlew run
```

5. A window titled **Pitwall / Formula 1 season explorer** opens. Leave the terminal open. The run command finishes when you close the window.
6. Open `build/reports/tests/test/index.html` in a browser to show the JUnit results. The expected result is **12 tests, 0 failures**. This report is generated on your computer.
7. To start offline after the first successful build and run, use `bash gradlew --offline run` on macOS or Linux, or `.\gradlew.bat --offline run` on Windows.

### Route B · Run a packaged JAR

If you have the separate **Pitwall-Demo.zip**, extract it. Open the folder with **Pitwall.jar**, open a terminal there and run this command.

```sh
java -jar Pitwall.jar
```

To build your own JAR from the repository, run `bash gradlew packageUberJarForCurrentOS` on macOS or Linux, or `.\gradlew.bat packageUberJarForCurrentOS` on Windows. Open `build/compose/jars/`. Type `java -jar` followed by a space, drag the generated JAR into the terminal and press Enter. Its name includes the operating system and architecture.

## 2. Rehearse the demo

Allow about two minutes. Use the bundled **2024** snapshot for consistent results. Keep the network demonstration until the end.

### 01 · Choose a season

Open **Race calendar → Season 2026 → 2024**. Check for **24 of 24 rounds** and **Offline snapshot**. The app highlights the finale when no upcoming race remains.

> “Fans can look up one season across the calendar, results, driver profiles and championship standings.”

![Season menu with offline years and online years](screenshots/season-menu.png)

### 02 · Find Monaco

Type `monaco` in the calendar search. Point to **R08**, **26 May 2024**, **Monte Carlo, Monaco** and **Circuit de Monaco**. Click the matching row.

![The calendar narrowed to the Monaco Grand Prix](screenshots/calendar-search.png)

### 03 · Show the podium and remaining results

Check the top three. Scroll down **inside the right-hand results list** to see position 20. Each entry includes team, result status and points.

> “Charles Leclerc won, Oscar Piastri was second and Carlos Sainz was third. The complete result includes drivers who retired.”

![Monaco podium and finishing order](screenshots/monaco.png)

![End of the Monaco classification](screenshots/classification.png)

### 04 · Read driver statistics

Open **Drivers → Max Verstappen**. Check **437 points, 9 wins and 14 podiums**. Try entering `perez` to find Sergio Pérez without typing an accent.

> “The app counts top-three Grand Prix finishes for podiums. The points come from the championship table, which can include sprint points.”

![2024 driver profile](screenshots/driver.png)

### 05 · Inspect a constructor

Open **Constructors → McLaren**. Show Lando Norris and Oscar Piastri, **666 points, 6 wins and 21 podiums**. Point out the earlier drivers’ titles associated with the team.

![McLaren profile and line-up](screenshots/team.png)

### 06 · Compare championships

Open **Standings**. Look at Drivers, then click **Constructors** inside the standings view.

> “Max Verstappen won the drivers’ championship. McLaren won the constructors’ championship with 666 points, 14 ahead of Ferrari.”

![Driver championship](screenshots/drivers.png)

![Constructor championship](screenshots/teams.png)

### 07 · Look up a champion

Open **World champions** and enter `2020`. Show Lewis Hamilton, Mercedes and 347 points. The **7 titles** figure is his career total in the archive. The archive covers 1950–2026 independently of the active season.

![2020 title lookup](screenshots/lewis.png)

### 08 · Finish with the test report

Return to **Race results**. Type `monaco` and show that 2024 is still selected. Open the JUnit report from Route A. Show [the automated tests](../src/test/kotlin/pitwall/SeasonTest.kt) if asked how results are checked.

> “A race can be split across two API responses. The loader groups the entries by round before displaying them. The pagination test checks that all 20 Miami results are preserved.”

## 3. Test end to end

Tick these off during your own rehearsal. Use a fresh launch for the offline steps.

- [ ] **Launch** — The window opens with the 2026 calendar and an offline source label.
- [ ] **Change year** — Select 2025, then 2024. Both open without requesting data.
- [ ] **Open a race** — Click Monaco from the calendar. Confirm the podium and scroll to P20.
- [ ] **Inspect profiles** — Check Verstappen and McLaren against the figures above.
- [ ] **Compare standings** — Switch from the driver table to the constructor table.
- [ ] **Search the archive** — Search 2020 and check Hamilton’s title count.
- [ ] **Recover from no matches** — In Race results enter `xyz`. Check that the old details disappear. Click **Clear**, then search Monaco again.
- [ ] **Simulate a failed refresh** — With 2024 open, disconnect from Wi-Fi and select **Refresh online**. Wait for the message. Click **Dismiss** and check that the 2024 calendar is still usable.
- [ ] **Load an earlier year** — Reconnect, then select 2023 from the calendar. Wait for **Jolpica download**. Open the menu, confirm **Loaded**, switch to 2024 and return to 2023. The downloaded copy lasts until the app closes.
- [ ] **Verify the build** — Run the tests and check the local report. Close and reopen the app to confirm the default season returns.

![2023 downloaded into the session cache](screenshots/cached-season.png)

## 4. Troubleshooting

| Symptom | What to do |
| --- | --- |
| Java or javac is missing | Install a full JDK 21, reopen the terminal and check both version commands. |
| The terminal cannot find gradlew | Use `dir` in PowerShell or `ls` in Terminal. Switch into the folder containing the wrapper files. |
| Unable to access jarfile | Extract the ZIP. Check the filename and current directory, or drag the JAR into the terminal after `java -jar `. |
| Android Studio asks for a device | Use the Gradle run command in the terminal. This command starts the companion desktop JVM target. |
| Downloads fail during setup | Complete the first build on a working network. The packaged demo can start offline if Java is already installed. |
| An online year fails to load | Check connectivity, wait if the service limits requests and use 2024 for the rest of the demo. |
| The results list looks short | Scroll inside the results pane. Clear any search to restore the full list. |

## 5. Coursework index

| Material | Open |
| --- | --- |
| Project scope and organisation | [Proposal](ProjectProposal.md) · [Repository organisation](RepositoryOrganization.md) |
| Requirements and delivery | [Functional and non-functional requirements](RequirementsSpecification.md) · [Backlog](ProductBacklog.md) · [Stories](UserStories.md) |
| UML | [Use case diagrams](UseCaseDiagrams.md) · [Activity diagrams](ActivityDiagrams.md) |
| Verification and presentation | [Testing](Testing.md) · [Demo script](Demo.md) · [GitHub Actions](https://github.com/HaseebKhan993/F1-Hub/actions) |
| Sources and attribution | [Data sources and assistance](DataSources.md) |

Data by [Jolpica F1](https://github.com/jolpica/jolpica-f1). Adapted data is licensed under [CC BY-NC-SA 4.0](https://creativecommons.org/licenses/by-nc-sa/4.0/).
