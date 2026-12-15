# Requirements Specification

F1 Hub · CP3490 Software Engineering · Fall 2026

## 1. Introduction

### 1.1 Purpose

This document describes what a fan can do in F1 Hub and how to check the app's behaviour. The [user stories](UserStories.md) and [product backlog](ProductBacklog.md) use the requirement IDs below.

### 1.2 Scope

F1 Hub is a read-only Android app. It connects the calendar to race results, driver and team profiles, standings and the drivers' title archive. The season files work offline. Older seasons and refreshed results depend on Jolpica F1.

### 1.3 Stakeholders

| Stakeholder | Role | Need |
| --- | --- | --- |
| Regular fan | Primary user | Find races and compare results across a season |
| New fan | Primary user | Understand who drove for a team and who won each championship |
| Student developer | Development | Build the Android app and check its behaviour against known races |
| Instructor | Assessment | Review the documents and try the working features |

## 2. Functional Requirements

### 2.1 Race Calendar

| ID | Requirement |
| --- | --- |
| FR-1.1 | List the selected season's races in date order with round, Grand Prix, UTC date, circuit, city and country. |
| FR-1.2 | Label each round Complete, Upcoming, Today or Awaiting results. Published results take priority over the date. |
| FR-1.3 | Highlight the first race without results dated today or later. If none remains, highlight the season finale. |

### 2.2 Driver Profiles

| ID | Requirement |
| --- | --- |
| FR-2.1 | Open a driver from Grid or Standings and show nationality, latest team and all listed teams for that season. |
| FR-2.2 | Show season points, wins and the number of Grand Prix finishes in positions 1 to 3. |
| FR-2.3 | List title years through the selected season and up to five recent results. Open a result when tapped. |

### 2.3 Constructor Profiles

| ID | Requirement |
| --- | --- |
| FR-3.1 | Open a constructor from Grid or Standings and show nationality and the season's driver line-up without duplicate names. |
| FR-3.2 | Show championship points, wins, top-three finishes and the Grands Prix won that year. |
| FR-3.3 | List earlier drivers' championship years associated with the same team name. |

### 2.4 Championship Standings

| ID | Requirement |
| --- | --- |
| FR-4.1 | Show separate Drivers and Constructors tables ordered by the published championship position, with points and wins. |
| FR-4.2 | Open the corresponding profile when a row is tapped. Show a message if the table is unavailable. |

### 2.5 World Champions

| ID | Requirement |
| --- | --- |
| FR-5.1 | List drivers' champions from 2026 back to 1950 with year, name, nationality, team or teams and points. |
| FR-5.2 | Filter by year, driver or team. Count career titles by driver across the entire archive even when filtered. |

### 2.6 Historical Race Results

| ID | Requirement |
| --- | --- |
| FR-6.1 | Find races by Grand Prix, circuit or location in Calendar and Results. Show the winner in Results when known. |
| FR-6.2 | Open the selected round and show the podium and finishing positions with driver, team, status and points. |
| FR-6.3 | If no results have been posted, keep the race details visible and explain that the results are pending. |

### 2.7 Season Selection

| ID | Requirement |
| --- | --- |
| FR-7.1 | Open the bundled 2026 season at launch. Offer years back to 1950 and label each choice Offline, Loaded or Online. |
| FR-7.2 | Use an in-memory copy first, then a bundled file if available. Keep the chosen year across Calendar, Results, Grid and Standings. |

### 2.8 Online Seasons

| ID | Requirement |
| --- | --- |
| FR-8.1 | Request the schedule, driver standings and results from Jolpica on refresh or when opening an uncached online year. Request constructor standings from 1958 onward. |
| FR-8.2 | Collect result pages and group entries by round. Show loading progress and identify the data source. |
| FR-8.3 | Keep successful downloads in memory for the session. Show an error and retain the previous season after a failed request. |

### 2.9 Search and Clear

| ID | Requirement |
| --- | --- |
| FR-9.1 | Filter Calendar, Results, Grid and Titles on the device. Ignore case, accents and surrounding spaces. |
| FR-9.2 | Show a no-matches message for an unsuccessful search. Let the fan clear the text to restore the list. |

## 3. Non-Functional Requirements

| ID | Category | Requirement | How to check it |
| --- | --- | --- | --- |
| NFR-1 | Compatibility | Support Android 8.0 (API 26) and newer. | Check the minimum SDK in the [Android build](../src/F1-Hub/app/build.gradle.kts) and open the APK on a supported device. |
| NFR-2 | Offline access | The three included seasons and title archive must work without a connection after installation. | Disable the network, restart the app and open each year and Titles. |
| NFR-3 | Responsiveness | Run requests off the UI thread with an 8-second connection timeout and a 15-second read timeout. | Check the background dispatcher in [MainActivity.kt](../src/F1-Hub/app/src/main/kotlin/pitwall/android/MainActivity.kt) and both values in [Jolpica.java](../src/F1-Hub/core/src/main/java/pitwall/Jolpica.java). |
| NFR-4 | Recovery | A failed refresh must leave the previous season usable. | With 2024 open, disconnect, refresh, dismiss the error and open Monaco. |
| NFR-5 | Accuracy | Split results must stay with the correct round and retain position order. | Check that the two parts of the 2024 Miami result combine into positions 1 to 20. |
| NFR-6 | Privacy | Search text must stay on the device. | Inspect the [local filter](../src/F1-Hub/core/src/main/kotlin/pitwall/Season.kt) and [request paths](../src/F1-Hub/core/src/main/kotlin/pitwall/Repository.kt) for any query text sent to Jolpica. |

## 4. Constraints and Assumptions

- A season download lasts for the current app session. The bundled files stay unchanged.
- Championship points come from the standings. Podium counts come from Grand Prix results.
- The title archive is separate from season downloads. Refreshing a season leaves that archive unchanged.

## 5. Glossary

| Term | Meaning in F1 Hub |
| --- | --- |
| Constructor | A Formula 1 team |
| Round | The number assigned to a Grand Prix within one season |
| Podium | A finish in first, second or third place |
| Offline | A year included in the app |
| Loaded | A year downloaded and held in memory |
| Online | A year that needs a download |

[Documentation](../README.md#documentation)
