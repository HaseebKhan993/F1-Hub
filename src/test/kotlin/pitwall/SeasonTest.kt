package pitwall

import kotlinx.serialization.json.*
import org.junit.Assert.*
import org.junit.Test
import java.time.LocalDate

class SeasonTest {
    private val season = Archive.read(2024)

    @Test fun offlineInventory() {
        val totals = mapOf(2024 to (24 to 479), 2025 to (24 to 479), 2026 to (23 to 506))
        for ((year, expected) in totals) {
            val s = Archive.read(year)
            assertEquals(expected.first, s.completed)
            assertEquals(expected.second, s.finishes.size)
            assertEquals(s.races.sortedBy { it.date }, s.races)
            s.races.forEach { race ->
                assertEquals((1..race.results.size).toList(), race.results.map { it.position })
            }
        }
    }

    @Test fun nextRaceAndStatus() {
        val future = season.races.first().copy(results = emptyList())
        val sample = season.copy(races = listOf(future))
        assertEquals(future, sample.next(LocalDate.of(2024,3,1)))
        assertEquals("Upcoming", future.status(future.date.minusDays(1)))
        assertEquals("Today", future.status(future.date))
        assertEquals("Awaiting results", future.status(future.date.plusDays(1)))
        assertNull(season.next(LocalDate.of(2025,1,1)))
    }

    @Test fun monacoPodium() {
        val race = season.findRaces("  mOnAcO ").single()
        assertEquals(listOf("Charles Leclerc","Oscar Piastri","Carlos Sainz"),
            race.results.take(3).map { it.name })
        assertEquals(20, race.results.size)
        assertEquals(race, season.findRaces("Monte Carlo").single())
    }

    @Test fun emptySearch() {
        assertTrue(season.findRaces("NoSuchTrack").isEmpty())
        assertEquals(24, season.findRaces("").size)
    }

    @Test fun driverProfile() {
        val d = season.drivers.first()
        assertEquals("Max Verstappen", d.name)
        assertEquals("Dutch", d.nation)
        assertEquals("Red Bull", season.latestTeam(d))
        assertEquals(9, d.wins)
        assertEquals(14, season.driverPodiums(d.id))
        assertTrue(matches("perez", "Sergio Pérez"))
    }

    @Test fun constructorProfile() {
        val t = season.teams.first()
        assertEquals("McLaren", t.name)
        assertEquals(setOf("Lando Norris","Oscar Piastri"), season.lineUp(t).toSet())
        assertEquals(21, season.teamPodiums(t.id))
        assertEquals(6, t.wins)
    }

    @Test fun separateRankings() {
        assertEquals("437", season.drivers.first().points)
        assertEquals("666", season.teams.first().points)
        assertEquals((1..24).toList(), season.drivers.map { it.rank })
        assertEquals((1..10).toList(), season.teams.map { it.rank })
    }

    @Test fun championsAndCounts() {
        val records = Archive.champions
        assertEquals((2026 downTo 1950).toList(), records.map { it.year })
        assertEquals("Lewis Hamilton", records.single { it.year == 2020 }.driver.name)
        assertEquals(7, yearsWon(records, "hamilton").size)
        assertEquals(2, records.single { it.year == 1954 }.driver.teams.size)
    }

    @Test fun splitRaceAndPagination() {
        val fixture = Archive.bundle(2024)
        val requests = mutableListOf<String>()
        val loaded = SeasonLoader { path ->
            requests.add(path)
            val data = when {
                "driverstandings" in path -> fixture.getValue("drivers")
                "constructorstandings" in path -> fixture.getValue("teams")
                "results" in path -> fixture.getValue("pages").jsonArray.single {
                    it.jsonObject["offset"]!!.jsonPrimitive.content == path.substringAfter("offset=")
                }
                else -> fixture.getValue("schedule")
            }
            buildJsonObject { put("MRData", data) }.toString()
        }.download(2024)
        assertEquals(8, requests.size)
        assertEquals(20, loaded.findRaces("Miami").single().results.size)
        assertEquals(loaded, season)
    }

    @Test fun rejectsBrokenJson() {
        assertThrows(IllegalArgumentException::class.java) { SeasonLoader { "{" }.download(2024) }
    }

    @Test fun failurePreservesSnapshot() {
        assertThrows(java.io.IOException::class.java) {
            SeasonLoader { throw java.io.IOException("Offline") }.download(2024)
        }
        assertEquals(season, Archive.read(2024))
    }

    @Test fun rejectsInvalidYearBeforeCallingService() {
        assertThrows(IllegalArgumentException::class.java) {
            SeasonLoader { error("Should not request data") }.download(1949)
        }
    }
}
