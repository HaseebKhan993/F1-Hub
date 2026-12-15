# User Stories

F1 Hub · CP3490 Software Engineering · Fall 2026

Each story links to its [requirements](RequirementsSpecification.md) and has two acceptance checks. The examples use the included seasons unless an online request is specified.

## Race Calendar

### US-01

**As a** fan planning a race weekend, **I want to** find the date and circuit **so that** I know when and where the race takes place.

[Backlog item PB-02](ProductBacklog.md#prioritized-backlog) · [FR-1.1, FR-1.2, FR-1.3](RequirementsSpecification.md#21-race-calendar)

**Acceptance criteria**

- Given the 2024 season, when I open Calendar, then I see 24 rounds and Abu Dhabi as the finale.
- Given a round with no results, when its date is tomorrow, then I see Upcoming. On the race date I see Today.

## Driver Profiles

### US-02

**As a** fan following a driver, **I want to** see how often a driver reached the podium **so that** I can compare wins with other top-three finishes.

[Backlog item PB-05](ProductBacklog.md#prioritized-backlog) · [FR-2.1, FR-2.2, FR-2.3](RequirementsSpecification.md#22-driver-profiles)

**Acceptance criteria**

- Given 2024, when I open Grid → Drivers → Max Verstappen, then I see Dutch, Red Bull, 437 points, 9 wins and 14 podiums.
- Given a recent race on that profile, when I tap it, then I see the finishing order for that round.

## Constructor Profiles

### US-03

**As a** team supporter, **I want to** see the drivers and results for one team **so that** I can tell who contributed to its season.

[Backlog item PB-06](ProductBacklog.md#prioritized-backlog) · [FR-3.1, FR-3.2, FR-3.3](RequirementsSpecification.md#23-constructor-profiles)

**Acceptance criteria**

- Given 2024, when I open Grid → Constructors → McLaren, then I see Lando Norris and Oscar Piastri, 666 points, 6 wins and 21 podiums.
- Given two cars from one team in the top three, when I check the team total, then both finishes count as podiums.

## Championship Standings

### US-04

**As a** fan comparing championships, **I want to** switch from drivers to teams **so that** I can see who led each championship in the same year.

[Backlog item PB-04](ProductBacklog.md#prioritized-backlog) · [FR-4.1, FR-4.2](RequirementsSpecification.md#24-championship-standings)

**Acceptance criteria**

- Given 2024, when I switch from Drivers to Constructors in Standings, then the leader changes from Verstappen with 437 points to McLaren with 666.
- Given an online season before 1958 has loaded, when I select Constructors, then I see that no standings are available.

## World Champions

### US-05

**As a** new fan, **I want to** look up a champion by year **so that** I can see the team and how many titles that driver won.

[Backlog item PB-07](ProductBacklog.md#prioritized-backlog) · [FR-5.1, FR-5.2](RequirementsSpecification.md#25-world-champions)

**Acceptance criteria**

- Given Titles is open, when I enter 2020, then Lewis Hamilton appears with Mercedes and seven titles.
- Given a filtered list, when I clear the search, then all 77 seasons appear again.

## Historical Race Results

### US-06

**As a** fan revisiting a race, **I want to** read the whole finishing order **so that** I can find a driver who finished outside the podium.

[Backlog item PB-03](ProductBacklog.md#prioritized-backlog) · [FR-6.1, FR-6.2, FR-6.3](RequirementsSpecification.md#26-historical-race-results)

**Acceptance criteria**

- Given 2024, when I search for Monte Carlo and open Monaco, then I see Leclerc, Piastri and Sainz in that order and can scroll to position 20.
- Given a race without results, when I open it, then I see its date and circuit with a message that results have not been posted.

## Season Selection

### US-07

**As a** fan comparing seasons, **I want to** choose a year once **so that** I can switch tabs without accidentally mixing years.

[Backlog item PB-01](ProductBacklog.md#prioritized-backlog) · [FR-7.1, FR-7.2](RequirementsSpecification.md#27-season-selection)

**Acceptance criteria**

- Given a fresh launch, when I open the year picker, then 2024, 2025 and 2026 are labelled Offline.
- Given I choose 2025, when I switch from Calendar to Grid and Standings, then both still show 2025. Titles keeps its full year range.

## Online Seasons

### US-08

**As a** fan checking for updates, **I want to** refresh a season **so that** I can read newly published results without losing data if the connection fails.

[Backlog item PB-08](ProductBacklog.md#prioritized-backlog) · [FR-8.1, FR-8.2, FR-8.3](RequirementsSpecification.md#28-online-seasons)

**Acceptance criteria**

- Given an internet connection and a successful refresh, when I reopen the season picker, then that year is labelled Loaded.
- Given 2024 is open without a connection, when a refresh fails and I dismiss the error, then I can still open Monaco.

## Search and Clear

### US-09

**As a** fan using a phone keyboard, **I want to** find names without typing accents **so that** I can look up drivers quickly.

[Backlog item PB-09](ProductBacklog.md#prioritized-backlog) · [FR-9.1, FR-9.2](RequirementsSpecification.md#29-search-and-clear)

**Acceptance criteria**

- Given the 2024 driver list, when I enter perez, then Sergio Pérez appears.
- Given I enter xyz, when the app shows no matches and I tap Clear, then the full driver list returns.

[Documentation](../README.md#documentation)
