# Requirements specification

**CP3490 · Pitwall · Release 1.0**  
This specification covers a single-user, read-only Android app and its optional desktop companion. The fan is the primary actor. Jolpica F1 supplies external records. The instructor can reproduce the same tasks as a fan.

## Repository organization

The [repository map](RepositoryOrganization.md) defines the root files, source packages, test location, data files and diagram conventions. The [backlog](ProductBacklog.md) links each feature to its [user story](UserStories.md), the use cases and the [verification plan](Testing.md).

## Functional requirements

| ID | Required behaviour | Acceptance check |
| --- | --- | --- |
| FR01 | Show the selected season in date order with round, event, UTC date, circuit, location and status. Highlight the next scheduled race without results or the finale if none remains. | The 2024 snapshot shows 24 rounds. A simulated date before Bahrain identifies it as upcoming. |
| FR02 | Display driver nationality, latest team in that season, all listed teams, points, wins and podium finishes. | Max Verstappen in 2024 has 437 points, 9 wins and 14 podiums. |
| FR03 | Display a constructor’s nationality, season drivers, points, wins, podiums and prior drivers’ titles associated with that team name. | McLaren in 2024 has Norris and Piastri, 666 points and 6 wins. |
| FR04 | Switch between separate driver and constructor standings sorted by published position, preserving championship points. | The two 2024 leaders are Verstappen and McLaren. |
| FR05 | Show previous drivers’ champions by season, with nationality, teams, points and total titles in the archive. Support year, name and team search. | Searching 2020 returns Hamilton, Mercedes and seven career titles. |
| FR06 | Search the active season by Grand Prix, circuit or location. Open a round from the calendar or results list and show the winner, podium, finishing order, status and points where available. | Monaco 2024 shows Leclerc, Piastri and Sainz in that order, followed by the remaining entries. |
| FR07 | Retain the selected year across the season views. Provide offline 2024–26 data and allow online requests for earlier years from 1950. | Switch to 2024, visit Drivers, then Standings. Both retain 2024. Champions covers all years. |
| FR08 | Refresh the active season over HTTPS, combine paginated responses and label the data source. Keep the prior season on a failed download. | The fixture for 2024 joins 479 result rows. An unavailable service gives an error while the existing data remains accessible. |
| FR09 | Support case- and accent-insensitive searches, an empty state and clearing a search. | Perez matches Pérez. An unknown circuit gives no matches. Clearing restores the list. |

## Non-functional requirements

These are acceptance targets. Recorded observations and remaining platform checks appear in [Testing](Testing.md).

| ID | Quality | Measurable target | Verification |
| --- | --- | --- | --- |
| NFR01 | Portability | Build a debug APK with the Gradle wrapper, JDK 21 and Android SDK 35. Support API 26 and above. | Check the APK manifest and run on an Android phone or virtual device. |
| NFR02 | Availability | All six views must work for each bundled season with the network disabled after initial setup. | Disconnect, restart and perform M01–M06 for each year. |
| NFR03 | Responsiveness | Network work must run off the UI thread, with a visible loading state and a 15-second HTTP read timeout. | Review the coroutine and Java client. Navigate during a refresh. |
| NFR04 | Usability | At 390 × 844 dp, keep five navigation tabs visible. Make all six features accessible, with Drivers and Constructors grouped under Grid. | Use the phone walkthrough, vertical scrolling and Back. |
| NFR05 | Data integrity | Preserve fractional points, merge split races and distinguish unpublished results from zero points. | Check the 2021 champion’s 395.5 points, Miami 2024 and a race with no results. |
| NFR06 | Privacy | No account, API secret, telemetry or search string sent to the service. Only season and pagination parameters leave the app. | Review the request paths and search functions. |
| NFR07 | Maintainability | A single test command must run the regression suite using local data without an API connection once dependencies are cached. | Run the offline test command from the README. |

## Rules and boundaries

- “Team” refers to a constructor. A driver who changed teams has a latest race team and a list of season teams. An earlier year never uses today’s roster.
- Points and wins come from published standings. The app counts one podium per top-three Grand Prix result. Sprint points can contribute to championship totals, so the app does not reconstruct the championship from race points.
- The championship archive covers 1950–2026. A title is counted by driver ID. A constructor profile lists previous drivers’ title years under the same team name. Historical renames are not merged.
- Dates use UTC. A race without results is labelled Upcoming, Today or Awaiting results according to its date. A published result takes priority.
- Historical records depend on API coverage. For years before 1958, no constructor standings are requested. Switching to Titles always shows the bundled archive.
