package pitwall.android

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.text.*
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.*
import pitwall.*
import java.time.*
import java.time.format.DateTimeFormatter
import java.util.Locale

val formatDate: DateTimeFormatter = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH)

@Composable
fun Caption(text: String, color: Color = Muted) {
    Text(text.uppercase(), color = color, fontSize = 11.sp, fontWeight = FontWeight.Bold,
        letterSpacing = 1.sp)
}

@Composable
fun Name(text: String, size: Int = 16, color: Color = White) {
    Text(text, fontSize = size.sp, color = color, fontWeight = FontWeight.Bold)
}

@Composable
fun Note(text: String) { Text(text, color = Muted, fontSize = 13.sp, lineHeight = 18.sp) }

@Composable
fun CardRow(action: (() -> Unit)? = null, content: @Composable RowScope.() -> Unit) {
    val base = Modifier.fillMaxWidth().clip(Shape).background(Side)
    Row((if (action != null) base.clickable(onClick = action) else base).padding(15.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp),
        content = content)
}

@Composable
private fun Search(query: String, hint: String, update: (String) -> Unit) {
    val focus = LocalFocusManager.current
    Row(Modifier.fillMaxWidth().clip(Shape).background(Panel).padding(start = 14.dp).heightIn(min = 50.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Default.Search, null, tint = Muted)
        BasicTextField(query, update, modifier = Modifier.weight(1f).padding(horizontal = 10.dp)
            .testTag("search"), textStyle = TextStyle(color = White, fontSize = 16.sp),
            singleLine = true, cursorBrush = SolidColor(Red),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = { focus.clearFocus() }),
            decorationBox = { field -> Box { if (query.isEmpty()) Note(hint); field() } })
        if (query.isNotEmpty()) IconButton(onClick = { update(""); focus.clearFocus() }) {
            Icon(Icons.Default.Close, "Clear", tint = Muted)
        }
    }
}

@Composable
private fun Switch(teams: Boolean, select: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().clip(Shape).background(Panel).padding(4.dp)) {
        listOf("Drivers", "Constructors").forEachIndexed { i, title ->
            val selected = teams == (i == 1)
            Box(Modifier.weight(1f).clip(Shape).background(if (selected) Red else Panel)
                .clickable { select(i == 1) }.heightIn(min = 48.dp), contentAlignment = Alignment.Center) {
                Name(title, 14, if (selected) Ink else White)
            }
        }
    }
}

@Composable
private fun Hero(r: Race, next: Boolean, open: () -> Unit) {
    Column(Modifier.fillMaxWidth().clip(Shape).background(
        Brush.linearGradient(listOf(Panel, Color(0xff3d2029)))).clickable(onClick = open).padding(16.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Caption(if (next) "Next race" else "Season finale", Red)
            Caption("Round ${r.round}", White)
        }
        Car(Modifier.fillMaxWidth().height(100.dp).clip(Shape))
        Name(r.name, 21)
        Note("${r.date.format(formatDate)}   /   ${r.location}")
    }
}

@Composable
fun Browser(s: Season, tab: Tab, source: String, detail: String?, open: (String) -> Unit) {
    var teams by rememberSaveable { mutableStateOf(false) }
    var query by rememberSaveable { mutableStateOf("") }
    val list = rememberLazyListState()
    val layout = Modifier.widthIn(max = 680.dp).fillMaxSize()
    if (detail != null) {
        Details(s, detail, layout, open)
        return
    }
    val today = LocalDate.now(ZoneOffset.UTC)
    val next = s.next(today)
    val hint = when (tab) {
        Tab.Calendar, Tab.Results -> "Grand Prix, circuit or city"
        Tab.Titles -> "Year, driver or team"
        else -> if (teams) "Constructor or driver" else "Driver, team or nationality"
    }
    val races = remember(s, query) { s.findRaces(query) }
    LazyColumn(layout.testTag("browse"), state = list,
        contentPadding = PaddingValues(16.dp, 6.dp, 16.dp, 24.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item {
            Name(tab.title, 28)
            Spacer(Modifier.height(4.dp))
            Note(if (tab == Tab.Titles) "Drivers’ titles by season   /   Career totals"
                else "$source   /   Jolpica F1")
        }
        if (tab == Tab.Grid || tab == Tab.Table) item {
            Switch(teams) { teams = it; query = "" }
        }
        if (tab != Tab.Table) item { Search(query, hint) { query = it } }
        when (tab) {
            Tab.Calendar, Tab.Results -> {
                if (tab == Tab.Calendar && query.isBlank()) item {
                    val race = next ?: s.races.last()
                    Hero(race, next != null) { open("race/${race.round}") }
                }
                item { Caption("${races.size} of ${s.races.size} rounds   /   UTC dates") }
                if (races.isEmpty()) item { Empty() }
                items(races) { r ->
                    CardRow({ open("race/${r.round}") }) {
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Caption("R${r.round.toString().padStart(2,'0')}  /  ${r.date.format(formatDate)}", Red)
                                Caption(r.status(today), if (r.results.isEmpty()) Gold else Mint)
                            }
                            Name(r.name, 17)
                            Note(r.circuit + " · " + r.location)
                            if (tab == Tab.Results && r.results.isNotEmpty())
                                Name("Winner   ${r.results.first().name}", 14, Gold)
                        }
                    }
                }
            }
            Tab.Grid, Tab.Table -> {
                if (tab == Tab.Table) item { Caption("${s.year}    /    Round ${s.round}    /    Points") }
                if (teams) {
                    val rows = s.teams.filter { matches(query, it.name, it.nation, s.lineUp(it).joinToString()) }
                    if (rows.isEmpty()) item { Empty(s.teams.isEmpty()) }
                    items(rows) { t ->
                        Rank(t.rank, t.name, if (tab == Tab.Table) "${t.wins} wins" else t.nation,
                            t.points, livery(t.id)) { open("team/${t.id}") }
                    }
                } else {
                    val rows = s.drivers.filter { matches(query, it.name, it.nation, it.teams.joinToString()) }
                    if (rows.isEmpty()) item { Empty(s.drivers.isEmpty()) }
                    items(rows) { d ->
                        val id = s.finishes.lastOrNull { it.driverId == d.id }?.teamId.orEmpty()
                        Rank(d.rank, d.name, s.latestTeam(d), d.points, livery(id)) { open("driver/${d.id}") }
                    }
                }
            }
            Tab.Titles -> {
                val rows = Archive.champions.filter {
                    matches(query, it.year.toString(), it.driver.name, it.driver.teams.joinToString())
                }
                if (rows.isEmpty()) item { Empty() }
                items(rows) { c ->
                    val d = c.driver
                    val count = yearsWon(Archive.champions, d.id).size
                    CardRow {
                        Name(c.year.toString(), 17, Gold)
                        Column(Modifier.weight(1f)) {
                            Name(d.name)
                            Note(d.teams.joinToString())
                            Note("${d.nation} · ${d.points} pts")
                        }
                        Name("$count " + if (count == 1) "title" else "titles", 14, Mint)
                    }
                }
            }
        }
        item { Note("Race data © Jolpica F1 · CC BY-NC-SA 4.0") }
    }
}

@Composable
private fun Empty(unavailable: Boolean = false) {
    Note(if (unavailable) "No standings for this season." else "No matches. Try another search.")
}

@Composable
private fun Rank(rank: Int, name: String, subtitle: String, points: String, color: Color, action: () -> Unit) {
    CardRow(action) {
        Name("P$rank", 14, if (rank == 1) Gold else Muted)
        Box(Modifier.size(4.dp, 34.dp).background(color, Shape))
        Column(Modifier.weight(1f)) { Name(name); Note(subtitle) }
        Name("$points pts", 14)
    }
}
