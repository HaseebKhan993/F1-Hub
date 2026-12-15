# Testing and verification

## Automated checks

The command `./gradlew :app:assembleDebug :app:testDebugUnitTest :test` completed on Linux x64 with JDK 21 and Gradle 8.12.1. The [JUnit suite](../src/test/kotlin/pitwall/SeasonTest.kt) reported **12 tests, 0 failures, 0 errors and 0 skipped**. The generated HTML report is at `build/reports/tests/test/index.html` after a local run.

| Test | What it checks | Requirement |
| --- | --- | --- |
| offlineInventory | Rounds, counts, order and consecutive finishing positions for all three snapshots | FR01, FR06, FR07 |
| nextRaceAndStatus | Upcoming, today, pending and completed-season cases using fixed dates | FR01 |
| monacoPodium | Filter by race and city, verify the podium and 20 entries | FR06 |
| emptySearch | No matches and restoring the full list | FR09 |
| driverProfile | Verstappen’s team, nationality, wins and podiums plus accented search | FR02, FR09 |
| constructorProfile | McLaren line-up, podium finishes and wins | FR03 |
| separateRankings | Championship leaders’ points and full rank sequences | FR04 |
| championsAndCounts | All 77 years, Hamilton’s seven titles and Fangio’s two teams in 1954 | FR05 |
| splitRaceAndPagination | Simulated HTTP pages reproduce 2024 with all 20 Miami entries | FR06, FR08 |
| rejectsBrokenJson | Malformed data stops decoding | FR08 |
| failurePreservesSnapshot | A simulated connection failure leaves the archive readable | FR08 |
| rejectsInvalidYearBeforeCallingService | Years before 1950 are rejected locally | FR07 |

## Android UI test

[PhoneTest.kt](../app/src/test/kotlin/pitwall/android/PhoneTest.kt) launches the real activity in a simulated Android 15 environment (Robolectric, API 35, 390 × 844 dp). Its fanJourney test passed locally in addition to the 12 logic tests. It selects 2024, searches for Monaco, scrolls to entry 20, returns to the calendar, checks Verstappen and McLaren, compares both standings, looks up Hamilton in 2020 and recovers from an empty results search. Captures are written to `app/build/phone-preview/`.

The APK signature and packaged seasons were checked separately. A simulation cannot verify physical-device installation, device-specific keyboard behaviour or the phone’s network connection. Use the manual checks below to cover those areas.

## Repeatable phone checks

Use the 2024 snapshot for M01–M06. A separate call through the Java and Kotlin loader downloaded 2024 successfully from Jolpica, with 24 races and 479 result entries. Automated tests simulate failures. M07–M09 are additional manual checks to repeat on the presentation machine.

| ID | Steps | Expected result |
| --- | --- | --- |
| M01 | Start the app. Select 2024. Search Monaco in Race calendar. | Round 8, Circuit de Monaco, Monte Carlo, 26 May 2024. |
| M02 | Open the row and scroll the result list. | Leclerc, Piastri and Sainz head the 20 entries. |
| M03 | Open Grid → Drivers and choose Verstappen. | 437 points, 9 wins and 14 podiums. |
| M04 | Open Grid → Constructors and choose McLaren. | Norris and Piastri, 666 points, 6 wins and 21 podiums. |
| M05 | Open Standings and switch between both lists. | The leaders change between Verstappen and McLaren. |
| M06 | Open Titles and search 2020. | Hamilton, Mercedes, 347 points, 7 titles. |
| M07 | Disable networking and refresh. | Failure is explained, the original season stays visible and Dismiss clears the error. |
| M08 | Restore networking and select 2023. Revisit that year. | A downloaded season appears. A second selection uses the session copy. |
| M09 | Search an unknown race and clear the search. | No stale race details appear. The list returns after clearing. |

The live service and local snapshots can diverge after corrections. A successful test run does not certify all operating systems, all historical seasons or the GitHub-hosted workflow.
