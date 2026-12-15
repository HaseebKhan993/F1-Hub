package pitwall

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.*
import androidx.compose.ui.window.*
import kotlinx.coroutines.*
import java.awt.Dimension
import java.time.LocalDate

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Pitwall  /  Formula 1 season explorer",
        state = rememberWindowState(width = 1180.dp, height = 770.dp)) {
        window.minimumSize = Dimension(980, 620)
        MaterialTheme(colors = darkColors(primary = Red, background = Ink, surface = Panel)) {
            Pitwall()
        }
    }
}

enum class Page(val title: String) {
    CALENDAR("Race calendar"), DRIVERS("Drivers"), TEAMS("Constructors"),
    TABLE("Standings"), CHAMPIONS("World champions"), RESULTS("Race results")
}

@Composable
fun Pitwall() {
    var page by remember { mutableStateOf(Page.CALENDAR) }
    var season by remember { mutableStateOf(Archive.read(2026)) }
    var selectedRound by remember { mutableStateOf<Int?>(null) }
    val scope = rememberCoroutineScope()
    val loader = remember { SeasonLoader() }
    val online = remember { mutableMapOf<Int, Season>() }
    var busy by remember { mutableStateOf<Int?>(null) }
    var error by remember { mutableStateOf("") }
    var menu by remember { mutableStateOf(false) }
    var source by remember { mutableStateOf("Offline snapshot") }

    fun load(year: Int, refresh: Boolean) {
        if (busy != null) return
        error = ""
        busy = year
        scope.launch {
            try {
                val cached = online[year]
                val archive = !refresh && cached == null && year in Archive.years
                val result = when {
                    archive -> withContext(Dispatchers.IO) { Archive.read(year) }
                    !refresh && cached != null -> cached
                    else -> withContext(Dispatchers.IO) { loader.download(year) }.also { online[year] = it }
                }
                source = if (archive) "Offline snapshot" else "Jolpica download"
                selectedRound = null
                season = result
            } catch (e: Exception) {
                if (e is CancellationException) throw e
                val reason = when (e) {
                    is java.net.http.HttpTimeoutException -> "The request timed out."
                    is java.net.ConnectException -> "Check your internet connection."
                    is java.io.IOException -> e.message ?: "Connection failed."
                    else -> "No usable data returned."
                }
                error = "Could not load $year. $reason Showing ${season.year}."
            } finally {
                busy = null
            }
        }
    }

    Row(Modifier.fillMaxSize().background(Ink)) {
        Column(Modifier.fillMaxHeight().width(218.dp).background(Side).padding(16.dp)) {
            Row(Modifier.padding(start = 10.dp, top = 14.dp, bottom = 38.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Mark()
                Spacer(Modifier.width(10.dp))
                Txt("PITWALL", 23, bold = true)
            }
            Box(Modifier.padding(start = 12.dp, bottom = 14.dp)) { Label("Season explorer") }
            Page.entries.forEachIndexed { i, p ->
                val active = p == page
                Row(Modifier.fillMaxWidth().clip(Shape).background(if (active) Line else Side)
                    .press { page = p; selectedRound = null }.padding(vertical = 15.dp, horizontal = 9.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Txt("0${i + 1}", 12, if (active) Red else Muted, true, mono = true)
                    Spacer(Modifier.width(11.dp))
                    Txt(p.title, 14, if (active) White else Muted, active, lines = 2)
                }
                Spacer(Modifier.height(4.dp))
            }
            Spacer(Modifier.weight(1f))
            Divider(color = Line)
            Column(Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Label(if (page == Page.CHAMPIONS) "Title archive" else source, Mint)
                Txt("Data by Jolpica F1", 13, Muted)
                Txt("CC BY-NC-SA 4.0", 12, Muted)
            }
        }
        Column(Modifier.fillMaxSize().padding(horizontal = 28.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(15.dp)) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Txt(page.title, 29, White, true, Modifier.weight(1f))
                if (page != Page.CHAMPIONS) {
                    if (busy != null) {
                        CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp)
                        Txt("Loading $busy…", 14, Muted)
                    } else {
                        Box {
                            Action("Season  ${season.year}   ▾") { menu = true }
                            DropdownMenu(menu, { menu = false }, Modifier.width(215.dp).heightIn(max = 345.dp)) {
                                for (year in LocalDate.now().year downTo 1950) {
                                    DropdownMenuItem(onClick = { menu = false; load(year, false) }) {
                                        Txt(year.toString(), 16, White, true, Modifier.weight(1f))
                                        Label(when (year) {
                                            in online -> "Loaded"
                                            in Archive.years -> "Offline"
                                            else -> "Online"
                                        }, if (year in Archive.years) Mint else Muted)
                                    }
                                }
                            }
                        }
                        Action("Refresh online", true) { load(season.year, true) }
                    }
                }
            }
            if (error.isNotEmpty() && page != Page.CHAMPIONS) {
                Strip { Txt(error, 14, Gold, mod = Modifier.weight(1f), lines = 3)
                    Action("Dismiss") { error = "" } }
            }
            key(page,season) {
                when (page) {
                    Page.CALENDAR -> CalendarView(season) { selectedRound = it; page = Page.RESULTS }
                    Page.DRIVERS -> Profiles(season, false)
                    Page.TEAMS -> Profiles(season, true)
                    Page.TABLE -> Standings(season)
                    Page.CHAMPIONS -> Champions()
                    Page.RESULTS -> Results(season, selectedRound)
                }
            }
        }
    }
}
