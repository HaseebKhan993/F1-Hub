package pitwall.android

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import pitwall.*

@Composable
fun Details(s: Season, selection: String, layout: Modifier, open: (String) -> Unit) {
    val id = selection.substringAfter('/')
    LazyColumn(layout.testTag("details"), contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        when (selection.substringBefore('/')) {
            "race" -> {
                val r = s.races.firstOrNull { it.round.toString() == id }
                if (r == null) item { Note("Race unavailable. Go back to the list.") }
                else {
                    item {
                        Caption("Round ${r.round}   /   ${r.date.format(formatDate)}", Red)
                        Name(r.name, 25)
                        Note(r.circuit + " · " + r.location)
                    }
                    if (r.results.isEmpty()) item { Note("Results have not been posted for this race.") }
                    else {
                        item {
                            Column(Modifier.fillMaxWidth().clip(Shape).background(Panel).padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Caption("Podium", Gold)
                                r.results.filter { it.position in 1..3 }.forEach { f ->
                                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                                        Name("P${f.position}", 16, if (f.position == 1) Gold else Muted)
                                        Name(f.name)
                                    }
                                }
                            }
                        }
                        item { Caption("Finishing order   /   ${r.results.size} entries") }
                        items(r.results) { f ->
                            CardRow {
                                Name(f.position.toString(), 15, Muted)
                                Column(Modifier.weight(1f)) {
                                    Name(f.name)
                                    Name(f.team, 13, livery(f.teamId))
                                    Note(f.status)
                                }
                                Name("${f.points} pts", 14)
                            }
                        }
                    }
                }
            }
            "driver" -> {
                val d = s.drivers.find { it.id == id }
                if (d == null) item { Note("Driver unavailable. Go back to the list.") }
                else {
                    item {
                        Caption("${s.year}   /   Driver profile", Red)
                        Name(d.name, 26)
                        Note("${d.nation} · ${s.latestTeam(d)}")
                    }
                    item { Metrics(d.points, d.wins, s.driverPodiums(id)) }
                    item { Info("Teams this season", d.teams.joinToString()) }
                    item { Info("World titles through ${s.year}", yearsWon(Archive.champions, id)
                        .filter { it <= s.year }.joinToString()) }
                    item { Caption("Recent results") }
                    val recent = s.races.asReversed().mapNotNull { r ->
                        r.results.find { it.driverId == id }?.let { r to it }
                    }.take(5)
                    items(recent) { (r, f) ->
                        CardRow({ open("race/${r.round}") }) {
                            Column(Modifier.weight(1f)) { Name(r.name); Note(f.status) }
                            Name("P${f.position}", 16, Mint)
                        }
                    }
                }
            }
            "team" -> {
                val t = s.teams.find { it.id == id }
                if (t == null) item { Note("Team unavailable. Go back to the list.") }
                else {
                    item {
                        Caption("${s.year}   /   Constructor profile", Red)
                        Name(t.name, 26)
                        Note(t.nation)
                    }
                    item { Metrics(t.points, t.wins, s.teamPodiums(id)) }
                    item { Info("Drivers this season", s.lineUp(t).joinToString(" · ")) }
                    item {
                        Info("Past drivers’ titles with this team", Archive.champions
                            .filter { it.year < s.year && t.name in it.driver.teams }.joinToString { it.year.toString() })
                    }
                    item { Info("Grand Prix wins in ${s.year}", s.races
                        .filter { it.results.firstOrNull()?.teamId == id }
                        .joinToString { it.name.removeSuffix(" Grand Prix") }) }
                }
            }
        }
    }
}

@Composable
private fun Info(title: String, value: String) {
    Column(Modifier.fillMaxWidth().clip(Shape).background(Side).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Caption(title)
        Name(value.ifBlank { "None" }, 15)
    }
}

@Composable
private fun Metrics(points: String, wins: Int, podiums: Int) {
    Row(Modifier.fillMaxWidth().clip(Shape).background(Panel).padding(14.dp)) {
        listOf("Points" to points, "Wins" to wins, "Podiums" to podiums).forEach { (title, value) ->
            Column(Modifier.weight(1f)) { Caption(title); Name(value.toString(), 24) }
        }
    }
}
