# CP3490 term project proposal

**Project** · Pitwall, a Formula 1 season explorer  
**Student** · Haseeb Khan  
**Instructor** · Lori Hogan  
**Format** · Individual desktop application

## Problem statement

Finding the result of a particular Grand Prix can mean searching a schedule for the correct date, opening another site for the finishing order and visiting a third for the championship table. A fan trying to understand a race in the context of a season needs to keep track of the year across all three searches. Pitwall keeps the chosen season in one desktop window and connects the calendar directly to race results.

## Stakeholders

| Stakeholder | Need | How the project addresses it |
| --- | --- | --- |
| Regular fan | Look up a result or compare standings quickly | Filter by Grand Prix, circuit or location and switch between championship tables. |
| New fan | Learn about teams, drivers and earlier champions | Show nationality, season statistics, line-ups and title history. |
| Student developer | Deliver and test a manageable product within a shortened term | Use one JVM target, read-only data and repeatable test fixtures. |
| Instructor | Evaluate design and run the project independently | Provide a reproducible build, traceable requirements, diagrams and offline data. |

## Proposed features

1. A race calendar with dates, circuits, locations and upcoming races.
2. Driver profiles with nationality, team, wins, podium finishes and points.
3. Constructor profiles with drivers, points and achievements.
4. Driver and constructor standings with positions and points.
5. Previous world champions by year with teams and title records.
6. Historical Grand Prix search by season and event with winners, podiums and finishing order.

## Technology and scope

The proposed stack includes Kotlin, Java, Android Studio, Compose Multiplatform, kotlinx.serialization, JSON, the Jolpica F1 REST API, Git, GitHub and JUnit. The proposal also listed Figma and Claude AI as possible supporting tools. The implementation targets desktop JVM. Android Studio can open the Gradle project. No Android device, web host, user accounts or iOS application are required.

The first release focuses on season statistics and Grand Prix results. Live timing, predictions, notifications and telemetry are outside scope. A local archive lets a demonstration proceed when the external service is unavailable.

## Success scenario

A fan selects 2024, finds Monaco, identifies the winner and both other podium finishers, then checks how the driver and team championships ended. The same task should work offline after setup.
