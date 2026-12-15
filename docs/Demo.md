# Pitwall demonstration

## Two-minute walkthrough

Open the app before presenting. The default 2026 view uses the bundled snapshot. The following walkthrough works without a connection once the app is installed. The first two actions demonstrate the calendar and historical results together.

| Time | Action | What to explain |
| --- | --- | --- |
| 0:00–0:15 | Show the calendar and select 2024. | “Pitwall lets a fan follow one season across the calendar, results, profiles and standings. The source indicator shows that these records are available offline.” |
| 0:15–0:35 | Search Monaco and click round 8. Scroll down the results. | “The Grand Prix took place on 26 May. Charles Leclerc won, followed by Oscar Piastri and Carlos Sainz. The list includes all 20 entries, their teams, status and points.” |
| 0:35–0:50 | Open Drivers and choose Max Verstappen. | “These numbers cover 2024. Verstappen had 437 points, nine wins and 14 podiums. A podium means a top-three Grand Prix result.” |
| 0:50–1:05 | Open Constructors and choose McLaren. | “Norris and Piastri drove for McLaren. The team scored 666 points and six wins. The profile also shows its earlier drivers’ title years.” |
| 1:05–1:25 | Open Standings, then switch to Constructors. | “Verstappen won the drivers’ championship, while McLaren won the constructors’ championship. McLaren finished 14 points ahead of Ferrari.” |
| 1:25–1:40 | Open World champions and type 2020. | “The archive covers all title years from 1950 through 2026. Hamilton won in 2020 with Mercedes. Seven is his total number of titles in the archive.” |
| 1:40–2:00 | Return to Race results and type Monaco. Show the tests if time allows. | “The 2024 selection carried over. The app can refresh a season from Jolpica, and the packaged data keeps the main demo independent of the network.” |

## Screens from the desktop build

| Race results | Driver profile |
| --- | --- |
| ![Monaco](screenshots/monaco.png) | ![Driver](screenshots/driver.png) |

| Constructor profile | Constructor standings |
| --- | --- |
| ![Team](screenshots/team.png) | ![Team rankings](screenshots/teams.png) |

| Driver standings | Title lookup |
| --- | --- |
| ![Driver rankings](screenshots/drivers.png) | ![Champion search](screenshots/lewis.png) |

## Technical questions

**Why use a desktop app?** The course excludes web and iOS applications. Compose Multiplatform provides a Kotlin desktop interface, and Java supplies the HTTP client.

**How does a refresh work?** The Java client downloads JSON in the background. Kotlin reads the schedule and standings, requests successive result pages and groups them by round. A full season is stored in memory only after decoding succeeds.

**Why keep race results and championship points separate?** Championship totals also reflect events such as sprints. The app reads published points and counts Grand Prix podiums from results.

**What happens at the end of a season?** The calendar highlights the finale when no scheduled race remains. The test named `nextRaceAndStatus` uses a fixed pre-race date to demonstrate the upcoming case.

**What would be improved next?** Store downloaded seasons on disk with timestamps so a previously visited older season could be opened offline after restarting.

**What was verified?** Open [Testing](Testing.md), run the tests and show `build/reports/tests/test/index.html`. The test called `splitRaceAndPagination` demonstrates why the loader joins result pages.
