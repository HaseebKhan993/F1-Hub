package pitwall

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.*
import androidx.compose.ui.input.pointer.*
import androidx.compose.ui.semantics.*
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.*

fun Modifier.press(action: () -> Unit) =
    pointerHoverIcon(PointerIcon.Hand).clickable(onClick = action)

@Composable
fun Txt(value: String, size: Int = 14, color: Color = White, bold: Boolean = false,
        mod: Modifier = Modifier, lines: Int = 1, mono: Boolean = false) {
    Text(value, mod, color, size.sp,
        fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
        fontFamily = if (mono) FontFamily.Monospace else FontFamily.SansSerif,
        maxLines = lines, overflow = TextOverflow.Ellipsis, lineHeight = (size + 5).sp)
}
@Composable
fun Label(value: String, color: Color = Muted) = Txt(value.uppercase(), 12, color, true, mono = true)

@Composable
fun Action(title: String, strong: Boolean = false, onClick: () -> Unit) {
    Box(Modifier.clip(RoundedCornerShape(8.dp)).background(if (strong) Red else Line)
        .press(onClick).padding(horizontal = 16.dp, vertical = 11.dp)) {
        Txt(title, 14, if (strong) Ink else White, true)
    }
}

@Composable
fun Filter(hint: String, value: String, change: (String) -> Unit) {
    Row(Modifier.fillMaxWidth().height(45.dp).clip(Shape).background(Panel)
        .padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically) {
        Canvas(Modifier.size(18.dp)) {
            drawCircle(Muted, 6.dp.toPx(), Offset(7.dp.toPx(), 7.dp.toPx()), style = Stroke(1.7.dp.toPx()))
            drawLine(Muted, center * 1.26f, center * 1.92f, 2.dp.toPx())
        }
        Spacer(Modifier.width(12.dp))
        BasicTextField(value, change, Modifier.weight(1f).semantics { contentDescription = hint },
            singleLine = true, cursorBrush = SolidColor(Red), textStyle = TextStyle(White, 15.sp),
            decorationBox = { inner ->
                Box { if (value.isEmpty()) Txt(hint, 14, Muted); inner() }
            })
        if (value.isNotEmpty()) Txt("Clear", 13, Red, true, Modifier.press { change("") }.padding(6.dp))
    }
}

@Composable
fun <T> ScrollRows(data: List<T>, empty: String = "No matches. Try another search.",
                   item: @Composable (T) -> Unit) {
    if (data.isEmpty()) {
        Txt(empty, 15, Muted, mod = Modifier.padding(18.dp), lines = 4)
        return
    }
    val state = rememberLazyListState()
    LaunchedEffect(data) { state.scrollToItem(0) }
    Box(Modifier.fillMaxSize()) {
        LazyColumn(Modifier.fillMaxSize().padding(end = 9.dp), state,
            verticalArrangement = Arrangement.spacedBy(6.dp)) {
            items(data) { item(it) }
        }
        VerticalScrollbar(rememberScrollbarAdapter(state), Modifier.align(Alignment.CenterEnd).fillMaxHeight())
    }
}

@Composable
fun Strip(selected: Boolean = false, action: (() -> Unit)? = null,
          content: @Composable RowScope.() -> Unit) {
    val base = Modifier.fillMaxWidth().clip(Shape).background(if (selected) Line else Side)
    Row((if (action != null) base.press(action) else base)
        .padding(horizontal = 16.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp), content = content)
}
