# Product Backlog

F1 Hub · CP3490 Software Engineering · Fall 2026

The first column gives the order of work. **Must** covers the main fan tasks and data access. **Should** improves how the fan searches the lists. Each story links to its acceptance criteria. The status reflects the current Android code.

## Prioritized Backlog

| Rank | ID | Item | User story | Requirements | Priority | Status |
| --- | --- | --- | --- | --- | --- | --- |
| 1 | PB-01 | Select a season | [US-07](UserStories.md#us-07) | [FR-7.1, FR-7.2](RequirementsSpecification.md#27-season-selection) | Must | Implemented |
| 2 | PB-02 | Browse the calendar | [US-01](UserStories.md#us-01) | [FR-1.1, FR-1.2, FR-1.3](RequirementsSpecification.md#21-race-calendar) | Must | Implemented |
| 3 | PB-03 | Open a Grand Prix result | [US-06](UserStories.md#us-06) | [FR-6.1, FR-6.2, FR-6.3](RequirementsSpecification.md#26-historical-race-results) | Must | Implemented |
| 4 | PB-04 | Compare standings | [US-04](UserStories.md#us-04) | [FR-4.1, FR-4.2](RequirementsSpecification.md#24-championship-standings) | Must | Implemented |
| 5 | PB-05 | View a driver profile | [US-02](UserStories.md#us-02) | [FR-2.1, FR-2.2, FR-2.3](RequirementsSpecification.md#22-driver-profiles) | Must | Implemented |
| 6 | PB-06 | View a constructor profile | [US-03](UserStories.md#us-03) | [FR-3.1, FR-3.2, FR-3.3](RequirementsSpecification.md#23-constructor-profiles) | Must | Implemented |
| 7 | PB-07 | Look up a champion | [US-05](UserStories.md#us-05) | [FR-5.1, FR-5.2](RequirementsSpecification.md#25-world-champions) | Must | Implemented |
| 8 | PB-08 | Load or refresh an online season | [US-08](UserStories.md#us-08) | [FR-8.1, FR-8.2, FR-8.3](RequirementsSpecification.md#28-online-seasons) | Must | Implemented |
| 9 | PB-09 | Filter and restore lists | [US-09](UserStories.md#us-09) | [FR-9.1, FR-9.2](RequirementsSpecification.md#29-search-and-clear) | Should | Implemented |

## How the Backlog Is Ordered

Season selection comes first because the calendar and results need a year. PB-02 and PB-03 form the [two-feature demo](../README.md#running-the-app). A fan finds Monaco in the calendar and opens the finishing order. Standings and profiles add context to those results. The title archive and online downloads extend the available history.

## Non-Functional Requirements

[Compatibility and offline use](RequirementsSpecification.md#3-non-functional-requirements) apply across the app. PB-08 also needs background requests, failure recovery and accurate page merging (NFR-3 to NFR-5). PB-09 keeps search text on the device (NFR-6).

## Definition of Done

An item is ready to demonstrate when its Android screen is reachable, the linked story's acceptance checks work and the related tests pass.

[Documentation](../README.md#documentation)
