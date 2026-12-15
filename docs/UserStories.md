# User stories and acceptance criteria

Each story describes one fan task. The examples use the local archive so they can be checked consistently.

| ID | User story | Given | When | Then |
| --- | --- | --- | --- | --- |
| US01 | As a fan planning a weekend, I want a calendar so I can find the date and circuit of a race. | A season is loaded. | I search for Monte Carlo. | The calendar shows Monaco, its date, location and circuit. A future unpublished round is marked Upcoming. |
| US02 | As a new fan, I want a driver profile so I can understand a driver's performance. | I selected 2024. | I open Grid → Drivers and select Verstappen. | I see his nationality, Red Bull, 437 points, 9 wins and 14 podiums. |
| US03 | As a team supporter, I want a constructor profile so I can identify its drivers and achievements. | I selected 2024. | I open Grid → Constructors → McLaren. | I see Norris, Piastri, 666 points, 21 podiums and prior drivers’ title years. |
| US04 | As a fan comparing championship outcomes, I want separate standings so I can identify each leader. | I selected 2024. | I switch from Drivers to Constructors in Standings. | First place changes from Verstappen to McLaren. Positions and points appear in both lists. |
| US05 | As a fan learning the sport's history, I want to search champions by year so I can find a past winner and title count. | I opened Titles. | I enter 2020. | I see Lewis Hamilton, Mercedes, 347 points and seven career titles. |
| US06 | As a fan revisiting a race, I want the full order so I can see who finished behind the winner. | The 2024 season is selected. | I open Monaco from the calendar or results search. | Leclerc, Piastri and Sainz occupy the podium. I can scroll through 20 result entries. |
| US07 | As a fan reviewing a past season, I want to keep my selection while switching views so I can make consistent comparisons. | The app opens on 2026. | I choose offline 2025 and navigate to Drivers and Race results. | Both screens show 2025. The separate champions archive still covers all title years. |
| US08 | As a fan checking for updates, I want to refresh without losing my previous data if the service fails. | A season is displayed. | I press Refresh online. | The app shows progress, then a downloaded season, or an error that leaves the earlier season available. |
| US09 | As a fan unsure of spelling, I want a forgiving search so I can find a name without accents and recover from typos. | I open 2024 Grid → Drivers. | I type Perez, then an unknown string, then clear the field. | Pérez appears first, followed by an empty state for the unknown query and the full list after clearing. |
