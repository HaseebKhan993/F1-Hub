package pitwall

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.*
import androidx.compose.ui.unit.dp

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
