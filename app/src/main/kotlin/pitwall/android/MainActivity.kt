package pitwall.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.*
import pitwall.*
import java.time.LocalDate

class MainActivity : ComponentActivity() {
    private val model by viewModels<SeasonModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { Hub(model) }
    }
}

/** Keep the last good season and successful downloads during rotation. */
class SeasonModel : ViewModel() {
    var season by mutableStateOf<Season?>(null)
        private set
    var loading by mutableStateOf<Int?>(null)
        private set
    var message by mutableStateOf("")
    var source by mutableStateOf("Offline snapshot")
        private set
    val downloaded = mutableStateMapOf<Int, Season>()
    private val loader = SeasonLoader()

    init { load(Archive.years.first()) }

    fun load(year: Int, refresh: Boolean = false) {
        if (loading != null) return
        message = ""
        loading = year
        val cached = downloaded[year]
        val local = !refresh && cached == null && year in Archive.years
        viewModelScope.launch {
            try {
                val result = withContext(Dispatchers.IO) {
                    Archive.champions // warm up the title archive off the main thread
                    when {
                        local -> Archive.read(year)
                        cached != null && !refresh -> cached
                        else -> loader.download(year)
                    }
                }
                if (!local) downloaded[year] = result
                source = if (local) "Offline snapshot" else "Jolpica download"
                season = result
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                val advice = when {
                    e.message?.contains("requests", ignoreCase = true) == true -> "Try again later."
                    local -> "Restart the app to retry."
                    else -> "Check your internet connection."
                }
                message = "Couldn’t load $year. $advice" + (season?.let { " Still showing ${it.year}." } ?: "")
            } finally {
                loading = null
            }
        }
    }
}

enum class Tab(val label: String, val title: String, val icon: ImageVector) {
    Calendar("Calendar", "Race calendar", Icons.Default.DateRange),
    Results("Results", "Race results", Icons.Default.Search),
    Grid("Grid", "The grid", Icons.Default.Person),
    Table("Standings", "Standings", Icons.AutoMirrored.Filled.List),
    Titles("Titles", "World champions", Icons.Default.Star)
}

@Composable
fun Hub(model: SeasonModel) {
    var tab by rememberSaveable { mutableStateOf(Tab.Calendar) }
    var detail by rememberSaveable { mutableStateOf<String?>(null) }
    var picker by rememberSaveable { mutableStateOf(false) }
    val focus = LocalFocusManager.current
    fun open(target: String) { focus.clearFocus(); detail = target }
    BackHandler(enabled = detail != null || tab != Tab.Calendar) {
        if (detail != null) detail = null else tab = Tab.Calendar
    }
    MaterialTheme(colors = darkColors(primary = Red, background = Ink, surface = Panel, onSurface = White)) {
        Column(Modifier.fillMaxSize().background(Ink).safeDrawingPadding().imePadding()) {
            val season = model.season
            Row(Modifier.fillMaxWidth().padding(start = 16.dp, end = 6.dp).heightIn(min = 58.dp),
                verticalAlignment = Alignment.CenterVertically) {
                if (detail != null) {
                    IconButton(onClick = { detail = null }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back to list", tint = White)
                    }
                } else Mark()
                Text("PITWALL", color = White, fontWeight = FontWeight.Black, fontSize = 18.sp,
                    modifier = Modifier.weight(1f).padding(start = 8.dp))
                if (model.loading != null) {
                    Text("Loading ${model.loading}", color = Muted, fontSize = 13.sp)
                    CircularProgressIndicator(Modifier.padding(12.dp).size(20.dp), strokeWidth = 2.dp)
                } else if (tab != Tab.Titles && season != null) {
                    Row(Modifier.clip(Shape).background(Panel).clickable { focus.clearFocus(); picker = true }
                        .heightIn(min = 48.dp).padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Text("${season.year}", color = White, fontWeight = FontWeight.Bold)
                        Icon(Icons.Default.ArrowDropDown, "Choose season", tint = Red)
                    }
                    IconButton(onClick = { focus.clearFocus(); model.load(season.year, true) }) {
                        Icon(Icons.Default.Refresh, "Refresh online", tint = Muted)
                    }
                } else if (tab == Tab.Titles) Caption("1950 – 2026", Gold)
            }
            if (model.message.isNotEmpty()) {
                Row(Modifier.fillMaxWidth().background(Panel).padding(start = 14.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Text(model.message, color = Gold, fontSize = 13.sp, modifier = Modifier.weight(1f))
                    TextButton(onClick = {
                        if (season == null) model.load(Archive.years.first()) else model.message = ""
                    }) { Text(if (season == null) "Retry" else "Dismiss") }
                }
            }
            Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.TopCenter) {
                if (season != null) key(season.year, tab) {
                    Browser(season, tab, model.source, detail, ::open)
                }
            }
            BottomNavigation(backgroundColor = Side, elevation = 0.dp) {
                Tab.entries.forEach { item ->
                    BottomNavigationItem(selected = tab == item, onClick = {
                        focus.clearFocus()
                        detail = null
                        tab = item
                    }, icon = { Icon(item.icon, null) },
                        label = { Text(item.label, fontSize = 10.sp, maxLines = 1) },
                        selectedContentColor = Red, unselectedContentColor = Muted)
                }
            }
            if (picker) SeasonPicker(model, onDismiss = { picker = false }) {
                picker = false
                detail = null
                model.load(it)
            }
        }
    }
}

@Composable
private fun SeasonPicker(model: SeasonModel, onDismiss: () -> Unit, select: (Int) -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        Column(Modifier.clip(Shape).background(Side).padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Choose season", color = White, fontSize = 20.sp,
                    fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                IconButton(onClick = onDismiss) { Icon(Icons.Default.Close, "Close", tint = Muted) }
            }
            LazyColumn(Modifier.heightIn(max = 390.dp)) {
                items((maxOf(LocalDate.now().year, Archive.years.first()) downTo 1950).toList()) { year ->
                    Row(Modifier.fillMaxWidth().clickable { select(year) }.padding(vertical = 15.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Text("$year", color = if (model.season?.year == year) Red else White,
                            fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                        when (year) {
                            in model.downloaded -> Caption("Loaded", Mint)
                            in Archive.years -> Caption("Offline", Mint)
                            else -> Caption("Online")
                        }
                    }
                }
            }
        }
    }
}
