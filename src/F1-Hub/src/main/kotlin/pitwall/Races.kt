package pitwall

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.unit.*
import java.time.*
import java.time.format.DateTimeFormatter
import java.util.Locale

private val dateFormat = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH)
private fun Race.shortDate() = date.format(dateFormat)
private fun Race.tag() = "R" + round.toString().padStart(2, '0')

@Composable
fun CalendarView(s: Season, open: (Int) -> Unit) {
    var q by remember { mutableStateOf("") }
    val today = LocalDate.now(ZoneOffset.UTC)
    val next = s.next(today)
    val feature = next ?: s.races.last()
    Box(Modifier.fillMaxWidth().height(158.dp).clip(Shape).background(
        Brush.horizontalGradient(listOf(Panel,Color(0xff29212b),Color(0xff41212a))))
        .press { open(feature.round) }) {
        Car(Modifier.align(Alignment.CenterEnd).fillMaxWidth(.43f).fillMaxHeight())
        Column(Modifier.fillMaxWidth(.6f).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Label((if (next == null) "Season finale" else "Next race") + "   /   " + feature.tag(), Red)
            Txt(feature.name, 23, bold = true)
            Txt(feature.shortDate() + "    /    " + feature.location, 14, Muted)
            Txt(if (feature.results.isEmpty()) "View race  →" else "View results  →", 14, White, true)
        }
    }
    Filter("Find a Grand Prix, circuit or city", q) { q = it }
    val races = s.findRaces(q)
    Label("${races.size} of ${s.races.size} rounds    /    ${s.completed} complete    /    UTC dates")
    ScrollRows(races) { r ->
        Strip(action = { open(r.round) }) {
            Label(r.tag(), Red)
            Txt(r.shortDate(), 13, White, true, Modifier.width(99.dp), mono = true)
            Column(Modifier.weight(1.05f)) {
                Txt(r.name, 15, bold = true, lines = 2)
                Txt(r.location, 13, Muted, lines = 2)
            }
            Txt(r.circuit, 13, Muted, mod = Modifier.weight(1f), lines = 2)
            Txt(r.status(today), 13, if (r.results.isEmpty()) Gold else Mint, true)
            Txt("›", 19, Muted)
        }
    }
}

@Composable
fun Results(s: Season, initial: Int?) {
    var q by remember { mutableStateOf("") }
    var chosen by remember(initial) { mutableStateOf(initial) }
    val races = s.findRaces(q)
    val race = races.find { it.round == chosen } ?: races.firstOrNull()
    Filter("Search ${s.year} by Grand Prix, circuit or city", q) { q = it; chosen = null }
    Row(Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        Column(Modifier.weight(.34f)) {
            ScrollRows(races) { r ->
                Strip(r == race, { chosen = r.round }) {
                    Column {
                        Label(r.tag() + "  /  " + r.shortDate(), if (r == race) Red else Muted)
                        Txt(r.name, 14, bold = true, lines = 2)
                    }
                }
            }
        }
        if (race != null) Column(Modifier.weight(.66f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Txt(race.name, 21, bold = true, lines = 2)
            Txt(race.circuit + "  /  " + race.location, 13, Muted, lines = 2)
            if (race.results.isEmpty()) {
                Txt("Results have not been posted for this race.", 15, Gold, lines = 2)
            } else {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    race.results.filter { it.position in 1..3 }.take(3).forEach { f ->
                        Column(Modifier.weight(1f).clip(Shape).background(Panel).padding(12.dp)) {
                            Label(if (f.position == 1) "P1  Winner" else "P${f.position}",
                                if (f.position == 1) Gold else Muted)
                            Txt(f.name, 14, bold = true, lines = 2)
                        }
                    }
                }
                Label("Finishing order   /   ${race.results.size} entries")
                ScrollRows(race.results) { f ->
                    Strip {
                        Txt(f.position.toString(), 14, Muted, true, Modifier.width(23.dp))
                        Column(Modifier.weight(1f)) {
                            Txt(f.name, 14, bold = true, lines = 2)
                            Txt(f.team, 12, livery(f.teamId))
                        }
                        Txt(f.status, 13, Muted, mod = Modifier.weight(.75f), lines = 2)
                        Txt(f.points + " pts", 13, White, true)
                    }
                }
            }
        }
    }
}
