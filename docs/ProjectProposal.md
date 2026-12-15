# F1 Hub project proposal

**CP3490 Software Engineering**

**From** Haseeb Khan

**To** Lori Hogan

## Problem

A Formula 1 fan might check one site for a race date, another for the finishing order and a third for the championship standings. Looking up an older race also means selecting the right year on each site. F1 Hub brings these records together in one Android app. For example, a fan can look up the 2024 Monaco Grand Prix and then check where its winner finished in the championship that year.

## Who will use it?

- Regular fans need a quick way to check dates, results and championship positions.
- New fans need a way to learn who drives for each team and who won past championships.
- The student developer builds and checks the app. The instructor reviews the documentation and working features.

## Proposed features

| Feature | What the fan can do |
| --- | --- |
| Race calendar | Find race dates, circuits and locations, and see which race is coming up. |
| Driver profiles | Check a driver's nationality, team, wins, podiums and points for a season. |
| Constructor profiles | See a team's drivers, points, wins, podiums and earlier achievements. |
| Championship standings | Compare positions and points in the drivers' and constructors' championships. |
| World champions | Look up past drivers' champions by year, see their teams and check their title totals. |
| Historical results | Choose a season and Grand Prix to see the winner, podium and full finishing order. |

## Technology

The Android app uses Kotlin and Jetpack Compose. It reads JSON with kotlinx.serialization and uses a Java client to request data from Jolpica F1. The project uses Android Studio, Gradle, GitHub and JUnit. The included seasons let a fan try all six features without a network connection.

[Documentation](../README.md#documentation)
