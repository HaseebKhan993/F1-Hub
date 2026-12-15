package pitwall

import java.text.Normalizer
import java.time.LocalDate
import java.time.ZoneOffset

data class Finish(
    val position: Int, val driverId: String, val name: String, val team: String,
    val teamId: String, val status: String, val points: String
)

data class Race(
    val round: Int, val name: String, val circuit: String, val location: String,
    val date: LocalDate, val results: List<Finish>
) {
    fun status(today: LocalDate) = when {
        results.isNotEmpty() -> "Complete"
        date > today -> "Upcoming"
        date == today -> "Today"
        else -> "Awaiting results"
    }
}

data class Driver(
    val id: String, val name: String, val nation: String, val teams: List<String>,
    val rank: Int, val points: String, val wins: Int
)
data class Team(val id: String, val name: String, val nation: String,
                val rank: Int, val points: String, val wins: Int)
data class Champion(val year: Int, val driver: Driver)

data class Season(
    val year: Int, val races: List<Race>, val drivers: List<Driver>, val teams: List<Team>,
    val round: Int
) {
    val finishes = races.flatMap { it.results }
    val completed = races.count { it.results.isNotEmpty() }
    fun next(today: LocalDate = LocalDate.now(ZoneOffset.UTC)) =
        races.firstOrNull { it.results.isEmpty() && it.date >= today }

    fun findRaces(query: String) = races.filter { matches(query, it.name, it.circuit, it.location) }
    fun driverPodiums(id: String) = finishes.count { it.driverId == id && it.position in 1..3 }
    fun teamPodiums(id: String) = finishes.count { it.teamId == id && it.position in 1..3 }
    fun latestTeam(d: Driver) = finishes.lastOrNull { it.driverId == d.id }?.team
        ?: d.teams.lastOrNull() ?: "Unknown"
    fun lineUp(t: Team) = (finishes.filter { it.teamId == t.id }.map { it.name } +
        drivers.filter { t.name in it.teams }.map { it.name }).distinct()
}

// Ignore accents as well as case, so "Perez" finds "Pérez".
private fun plain(s: String) = Normalizer.normalize(s, Normalizer.Form.NFD)
    .replace(Regex("\\p{M}+"), "").lowercase()
fun matches(q: String, vararg fields: String) = fields.any { plain(it).contains(plain(q.trim())) }

fun yearsWon(records: List<Champion>, id: String) =
    records.filter { it.driver.id == id }.map { it.year }.sorted()
