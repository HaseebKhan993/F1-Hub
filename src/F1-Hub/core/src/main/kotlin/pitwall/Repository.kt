package pitwall

import kotlinx.serialization.json.*
import java.time.LocalDate

private fun JsonObject.str(key: String) = getValue(key).jsonPrimitive.content
private fun JsonObject.obj(key: String) = getValue(key).jsonObject
private fun JsonObject.rows(key: String) = getValue(key).jsonArray.map { it.jsonObject }
private fun JsonObject.name() = str("givenName") + " " + str("familyName")
private fun JsonObject.standings(key: String) =
    obj("StandingsTable").rows("StandingsLists").firstOrNull()?.rows(key).orEmpty()

private fun driver(row: JsonObject): Driver {
    val d = row.obj("Driver")
    return Driver(d.str("driverId"), d.name(), d.str("nationality"),
        row.rows("Constructors").map { it.str("name") }, row.str("position").toInt(),
        row.str("points"), row.str("wins").toInt())
}

private fun team(row: JsonObject): Team {
    val t = row.obj("Constructor")
    return Team(t.str("constructorId"), t.str("name"), t.str("nationality"),
        row.str("position").toInt(), row.str("points"), row.str("wins").toInt())
}

private fun finish(row: JsonObject): Finish {
    val d = row.obj("Driver")
    val t = row.obj("Constructor")
    return Finish(row.str("position").toInt(), d.str("driverId"), d.name(), t.str("name"),
        t.str("constructorId"), row.str("status"), row.str("points"))
}

private fun resource(file: String) = checkNotNull(Season::class.java.getResourceAsStream("/data/$file.json"))
    .bufferedReader().use { Json.parseToJsonElement(it.readText()) }

object Archive {
    val years = listOf(2026, 2025, 2024)
    val champions by lazy {
        resource("champions").jsonArray.map {
            Champion(it.jsonObject.str("year").toInt(), driver(it.jsonObject))
        }.sortedByDescending { it.year }
    }
    fun bundle(year: Int): JsonObject = resource(year.toString()).jsonObject
    fun read(year: Int) = decodeSeason(year, bundle(year))
}

/** Join by round, never by array index. A single Grand Prix can cross a page boundary. */
fun decodeSeason(year: Int, bundle: JsonObject): Season {
    val schedule = bundle.obj("schedule").obj("RaceTable")
    require(schedule.str("season").toInt() == year)
    val results = bundle.rows("pages").flatMap { it.obj("RaceTable").rows("Races") }
        .groupBy { it.str("round").toInt() }
    val races = schedule.rows("Races").map { r ->
        val circuit = r.obj("Circuit")
        val location = circuit.obj("Location")
        val round = r.str("round").toInt()
        val order = results[round].orEmpty().flatMap { it.rows("Results") }
            .map(::finish).sortedBy { it.position }
        Race(round, r.str("raceName"), circuit.str("circuitName"),
            location.str("locality") + ", " + location.str("country"),
            LocalDate.parse(r.str("date")), order)
    }.sortedBy { it.date }
    require(races.isNotEmpty()) { "No schedule available." }
    require(results.keys.all { n -> races.any { it.round == n } })
    val d = bundle.obj("drivers")
    val driverRows = d.standings("DriverStandings") +
        bundle["extraDrivers"]?.jsonArray.orEmpty().flatMap { it.jsonObject.standings("DriverStandings") }
    val drivers = driverRows.map(::driver).sortedBy { it.rank }
    val teams = bundle["teams"]?.jsonObject?.standings("ConstructorStandings")
        .orEmpty().map(::team).sortedBy { it.rank }
    val round = d.obj("StandingsTable")["round"]?.jsonPrimitive?.intOrNull ?: 0
    return Season(year, races, drivers, teams, round)
}

class SeasonLoader(private val request: (String) -> String = Jolpica()::get) {
    private fun read(path: String) = Json.parseToJsonElement(request(path)).jsonObject.obj("MRData")

    fun download(year: Int): Season {
        require(year in 1950..LocalDate.now().year)
        val schedule = read("$year.json?limit=100")
        require(schedule.obj("RaceTable").rows("Races").isNotEmpty()) { "No schedule available." }
        val drivers = read("$year/driverstandings.json?limit=100")
        // A few early seasons have over 100 drivers.
        val extraDrivers = mutableListOf<JsonObject>()
        var loaded = drivers.standings("DriverStandings").size
        while (loaded < drivers.str("total").toInt()) {
            val more = read("$year/driverstandings.json?limit=100&offset=$loaded")
            val entries = more.standings("DriverStandings")
            require(entries.isNotEmpty() && more.str("offset").toInt() == loaded)
            loaded += entries.size
            extraDrivers.add(more)
        }
        val teams = if (year >= 1958) read("$year/constructorstandings.json?limit=100") else null
        val pages = mutableListOf<JsonObject>()
        var offset = 0
        do {
            val page = read("$year/results.json?limit=100&offset=$offset")
            val count = page.obj("RaceTable").rows("Races").sumOf { it.rows("Results").size }
            val total = page.str("total").toInt()
            require(page.str("offset").toInt() == offset && (count > 0 || total == 0))
            pages.add(page)
            offset += count
        } while (offset < total && pages.size < 30)
        require(offset == pages.last().str("total").toInt())
        return decodeSeason(year, buildJsonObject {
            put("schedule", schedule)
            put("drivers", drivers)
            put("extraDrivers", JsonArray(extraDrivers))
            if (teams != null) put("teams", teams)
            put("pages", JsonArray(pages))
        })
    }
}
