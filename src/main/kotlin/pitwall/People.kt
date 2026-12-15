package pitwall

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.Divider
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.*

@Composable
fun Profiles(s: Season, teams: Boolean) {
    var q by remember { mutableStateOf("") }
    var chosen by remember { mutableStateOf<String?>(null) }
    val people = s.drivers.filter { matches(q, it.name, it.nation, it.teams.joinToString()) }
    val constructors = s.teams.filter { matches(q, it.name, it.nation, s.lineUp(it).joinToString()) }
    val ids = if (teams) constructors.map { it.id } else people.map { it.id }
    val selected = chosen?.takeIf { it in ids } ?: ids.firstOrNull()
    Filter(if (teams) "Find a constructor or driver" else "Find a driver, nationality or team", q) {
        q = it; chosen = null
    }
    Row(Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(18.dp)) {
        Column(Modifier.weight(.4f)) {
            ScrollRows(ids, if (teams && s.teams.isEmpty()) "No constructor standings for this season."
                else if (!teams && s.drivers.isEmpty()) "No driver standings for this season."
                else "No matches. Try another search.") { id ->
                val t = constructors.find { it.id == id }
                val d = people.find { it.id == id }
                Strip(id == selected, { chosen = id }) {
                    Txt("P" + if (teams) t!!.rank else d!!.rank, 13,
                        if (id == selected) Red else Muted, true, Modifier.width(34.dp), mono = true)
                    Column(Modifier.weight(1f)) {
                        Txt(if (teams) t!!.name else d!!.name, 15, bold = true, lines = 2)
                        Txt(if (teams) t!!.nation else s.latestTeam(d!!), 13, Muted)
                    }
                }
            }
        }
        if (selected != null) Column(Modifier.weight(.6f).clip(Shape).background(Panel)
            .verticalScroll(rememberScrollState()).padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(13.dp)) {
            Label("${s.year}   /   " + if (teams) "Constructor profile" else "Driver profile", Red)
            if (teams) {
                val t = constructors.first { it.id == selected }
                Txt(t.name, 27, bold = true, lines = 2)
                Txt(t.nation, 15, Muted)
                Metrics(t.points, t.wins, s.teamPodiums(t.id))
                Label("Drivers this season")
                Txt(s.lineUp(t).joinToString("  ·  "), 16, lines = 12)
                val titles = Archive.champions.filter { it.year < s.year && t.name in it.driver.teams }
                Label("Past drivers’ titles with this team")
                Txt(titles.joinToString { it.year.toString() }.ifBlank { "None under this team name" },
                    15, lines = 8)
                val wins = s.races.filter { it.results.firstOrNull()?.teamId == t.id }
                Label("Grand Prix wins in ${s.year}")
                Txt(wins.joinToString { it.name.removeSuffix(" Grand Prix") }.ifBlank { "None" }, lines = 10)
            } else {
                val d = people.first { it.id == selected }
                Txt(d.name, 27, bold = true, lines = 2)
                Txt(d.nation + "   /   " + s.latestTeam(d), 15, Muted, lines = 2)
                Metrics(d.points, d.wins, s.driverPodiums(d.id))
                Label("Teams this season")
                Txt(d.teams.joinToString("  ·  ").ifBlank { "Unknown" }, 16, lines = 5)
                Label("World titles through ${s.year}")
                Txt(yearsWon(Archive.champions, d.id).filter { it <= s.year }
                    .joinToString().ifBlank { "None" }, 16, lines = 4)
                Label("Most recent finishes")
                s.races.asReversed().mapNotNull { r ->
                    r.results.find { it.driverId == d.id }?.let { r.name to it }
                }.take(4).forEach { (race, result) ->
                    Row { Txt(race, 14, mod = Modifier.weight(1f)); Txt("P${result.position}", 14, Mint, true) }
                }
            }
        }
    }
}

@Composable
private fun Metrics(points: String, wins: Int, podiums: Int) {
    Divider(color = Line)
    Row(Modifier.fillMaxWidth()) {
        listOf("Points" to points, "Wins" to wins, "Podiums" to podiums).forEach { (label, value) ->
            Column(Modifier.weight(1f)) { Label(label); Txt(value.toString(), 24, bold = true) }
        }
    }
    Divider(color = Line)
}

@Composable
fun Standings(s: Season) {
    var teams by remember { mutableStateOf(false) }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Action("Drivers", !teams) { teams = false }
        Action("Constructors", teams) { teams = true }
        Spacer(Modifier.weight(1f))
        Label("${s.year}   /   Round ${s.round}")
    }
    val entries = if (teams) s.teams.map { Rank(it.rank,it.name,it.nation,it.id,it.points,it.wins) }
        else s.drivers.map { d -> Rank(d.rank,d.name,s.latestTeam(d),
            s.finishes.lastOrNull { it.driverId == d.id }?.teamId.orEmpty(), d.points,d.wins) }
    val high = entries.maxOfOrNull { it.points.toFloat() }?.coerceAtLeast(1f) ?: 1f
    Label("Position   /   " + (if (teams) "Constructor" else "Driver") + "   /   Points relative to leader")
    ScrollRows(entries, "No standings published for this championship.") { e ->
        Strip {
            Txt("P${e.rank}", 15, if (e.rank == 1) Gold else Muted, true, Modifier.width(42.dp), mono = true)
            Column(Modifier.weight(1.3f)) {
                Txt(e.name, 16, bold = true, lines = 2)
                Txt(e.detail, 13, Muted)
            }
            Box(Modifier.weight(1f).height(7.dp).clip(Shape).background(Line)) {
                Box(Modifier.fillMaxHeight().fillMaxWidth((e.points.toFloat() / high).coerceIn(0f,1f))
                    .background(livery(e.id)))
            }
            Txt("${e.wins} " + if (e.wins == 1) "win" else "wins", 13, Muted, mod = Modifier.width(62.dp))
            Txt("${e.points} pts", 15, White, true, Modifier.width(85.dp))
        }
    }
}

private data class Rank(val rank: Int, val name: String, val detail: String,
                        val id: String, val points: String, val wins: Int)

@Composable
fun Champions() {
    var q by remember { mutableStateOf("") }
    val records = Archive.champions
    Filter("Search by year, champion or team", q) { q = it }
    Label("${records.last().year} – ${records.first().year}    /    Drivers’ titles    /    Career total in archive")
    val rows = records.filter { matches(q, it.year.toString(), it.driver.name, it.driver.teams.joinToString()) }
    ScrollRows(rows) { c ->
        val d = c.driver
        val count = yearsWon(records, d.id).size
        Strip {
            Txt(c.year.toString(), 17, Gold, true, Modifier.width(62.dp), mono = true)
            Column(Modifier.weight(1.1f)) {
                Txt(d.name, 15, bold = true, lines = 2)
                Txt(d.nation, 13, Muted)
            }
            Txt(d.teams.joinToString(), 14, mod = Modifier.weight(1f), lines = 2)
            Txt("${d.points} pts", 14, Muted, mod = Modifier.width(86.dp))
            Txt("$count " + if (count == 1) "title" else "titles", 14, Mint, true, Modifier.width(67.dp))
        }
    }
}
