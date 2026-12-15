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

val Ink = Color(0xff0d1015)
val Side = Color(0xff13161e)
val Panel = Color(0xff1b202b)
val Line = Color(0xff2a303e)
val White = Color(0xfff5f7fb)
val Muted = Color(0xffadb6c9)
val Red = Color(0xffff5b50)
val Mint = Color(0xff64dfb4)
val Gold = Color(0xffffcb67)
val Shape = RoundedCornerShape(12.dp)

fun livery(id: String) = when (id) {
    "ferrari" -> Red
    "mclaren" -> Color(0xffff983a)
    "red_bull" -> Color(0xff6696ff)
    "mercedes" -> Mint
    "aston_martin" -> Color(0xff39bd97)
    "williams" -> Color(0xff44b9ff)
    "alpine" -> Color(0xffff99cd)
    "sauber" -> Color(0xff82ec66)
    "rb" -> Color(0xffa49bff)
    else -> Muted
}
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

@Composable
fun Mark() {
    Canvas(Modifier.size(35.dp, 24.dp)) {
        scale(size.width / 35f, size.height / 24f, Offset.Zero) {
            for (i in 0..2) {
                val x = i * 10f
                drawPath(Path().apply {
                    moveTo(x, 23f); lineTo(x + 9, 1f); lineTo(x + 16, 1f); lineTo(x + 7, 23f); close()
                }, if (i == 2) White else Red)
            }
        }
    }
}

// A top-down car drawn in local coordinates. Mirror each side around the centreline.
@Composable
fun Car(mod: Modifier) {
    Canvas(mod) {
        val s = minOf(size.width / 366f, size.height / 146f)
        translate(size.width / 2, size.height / 2) {
            scale(s, s, Offset.Zero) {
                for (i in -6..6) drawLine(Color(0xff34313b),
                    Offset(i * 40f - 60, 120f), Offset(i * 40f + 60, -120f), 1f)
                fun block(x: Float, y: Float, w: Float, h: Float, c: Color, r: Float = 2f) =
                    drawRoundRect(c, Offset(x,y), Size(w,h), CornerRadius(r))
                fun body(c: Color, vararg v: Int) = drawPath(Path().apply {
                    moveTo(v[0].toFloat(), v[1].toFloat())
                    for (i in 2 until v.size step 2) lineTo(v[i].toFloat(), v[i+1].toFloat())
                    close()
                }, c)
                for (sign in listOf(-1f, 1f)) scale(1f, sign, Offset.Zero) {
                    block(-148f, -1f, 18f, 51f, Ink)
                    block(138f, -1f, 20f, 57f, Ink)
                    block(151f, 2f, 6f, 53f, Red)
                    block(-144f, 0f, 4f, 49f, Red)
                    block(-150f, 48f, 24f, 4f, White)
                    block(131f, 53f, 29f, 4f, White)
                    for (x in listOf(-103f, 100f)) {
                        for (k in listOf(-1f,1f)) drawLine(Ink, Offset(x + k*28, 5f), Offset(x,49f), 4f)
                        block(x-22, 39f, 44f, 28f, Color(0xff07080c), 6f)
                        block(x-18, 42f, 36f, 2f, Line)
                        block(x-18, 60f, 36f, 1f, Line)
                        block(x-18, 64f, 36f, 1.6f, Red)
                    }
                    body(Ink,-130,-1,-104,20,-75,41,52,41,75,14,133,6,142,-1)
                    body(Color(0xffb42a30),-105,0,-69,24,-34,37,38,37,60,14,45,0)
                    body(Red,-129,-1,-60,12,-15,31,39,32,50,15,144,6,148,-1)
                    body(White,-70,7,-14,25,33,25,27,29,-16,29)
                    body(Ink,29,19,49,15,37,26,30,26)
                    block(64f, 11f, 5f, 16f, Red)
                    block(61f, 23f, 12f, 5f, Ink)
                }
                block(-95f,-3f,62f,6f,White)
                drawOval(Ink, Offset(-22f,-15f), Size(61f,30f))
                drawCircle(Gold, 10f, Offset(1f,0f))
                drawArc(White,-90f,180f,false,Offset(-14f,-14f),Size(36f,28f),style=Stroke(3f))
                block(22f,-1.5f,15f,3f,White)
                block(108f,-2f,27f,4f,White)
            }
        }
    }
}
