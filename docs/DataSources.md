# Data sources and attribution

Race data provided by [Jolpica F1](https://github.com/jolpica/jolpica-f1), retrieved 14 December 2026. The included data and its adaptations are distributed under [CC BY-NC-SA 4.0](https://creativecommons.org/licenses/by-nc-sa/4.0/). See the [Jolpica terms](https://github.com/jolpica/jolpica-f1/blob/main/TERMS.md), [API documentation](https://github.com/jolpica/jolpica-f1/tree/main/docs) and [rate limits](https://github.com/jolpica/jolpica-f1/blob/main/docs/rate_limits.md). This is an independent, non-commercial course project.

## Snapshot contents

| File | Rounds | Result entries | Use |
| --- | ---: | ---: | --- |
| [2024.json](../core/src/main/resources/data/2024.json) | 24 | 479 | Repeatable demo and tests |
| [2025.json](../core/src/main/resources/data/2025.json) | 24 | 479 | Second completed season |
| [2026.json](../core/src/main/resources/data/2026.json) | 23 | 506 | Launch season |
| [champions.json](../core/src/main/resources/data/champions.json) | 77 seasons | 77 champions | 1950 through 2026 inclusive |

The data files retain the relevant fields of Jolpica's MRData objects. Web links, timing splits, practice schedules and unused fields were removed. Each season combines the calendar, both standings and an array of result pages. The archive extracts the highest ranked driver in each season and adds the year. Race points are kept as strings so decimals are preserved. Corrections made by the provider after retrieval may differ from these snapshots.

## Example requests

- [Calendar](https://api.jolpi.ca/ergast/f1/2024.json?limit=100)
- [Driver standings](https://api.jolpi.ca/ergast/f1/2024/driverstandings.json?limit=100)
- [Constructor standings](https://api.jolpi.ca/ergast/f1/2024/constructorstandings.json?limit=100)
- [Results, first page](https://api.jolpi.ca/ergast/f1/2024/results.json?limit=100&offset=0)
- [Champion for 2020](https://api.jolpi.ca/ergast/f1/2020/driverstandings.json?limit=1)

The Java client spaces requests by 400 ms, handles a rate-limit response and applies a per-request timeout. The app caches a successful season in memory. Avoid repeated refreshes during a demo. The champions archive is fixed for this release. A season refresh updates that season only.

## Tools and assistance

The project uses Kotlin, Java, Jetpack Compose on Android and Compose Multiplatform on desktop, Gradle, kotlinx.serialization JSON, coroutines and JUnit. PlantUML generated the diagrams. Both layouts are drawn in Compose and share the same graphics. OpenAI ChatGPT/Codex generated the implementation, tests and supporting documentation from the supplied proposal and course email.
