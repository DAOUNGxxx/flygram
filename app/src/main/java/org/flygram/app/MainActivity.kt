package org.flygram.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.*
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.*
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { Login() }
    }
}

private fun DrawScope.poly(color: Color, vararg p: Float) {
    val path = Path().apply {
        moveTo(p[0], p[1])
        for (i in 2 until p.size step 2) lineTo(p[i], p[i + 1])
        close()
    }
    drawPath(path, color)
}

private fun Modifier.glass(backdrop: Backdrop, radius: Dp, tint: Color) = drawBackdrop(
    backdrop = backdrop,
    shape = { RoundedCornerShape(radius) },
    effects = {
        vibrancy()
        blur(3.dp.toPx())
        lens(20.dp.toPx(), 40.dp.toPx())
    },
    onDrawSurface = { drawRect(tint) }
)

@Composable
private fun Login() {
    val backdrop = rememberLayerBackdrop()
    var phone by remember { mutableStateOf("+7 ") }
    val white = TextStyle(color = Color.White, fontSize = 18.sp)

    Box(Modifier.fillMaxSize()) {
        Box(Modifier.fillMaxSize().layerBackdrop(backdrop).background(Color(0xFF0832FF)).drawBehind {
            val w = size.width
            val h = size.height
            poly(Color(0xFF3D63FF), 0f, 0f, w * .65f, 0f, 0f, h * .4f)
            poly(Color(0xFF001DA8), w, h * .15f, w, h * .65f, w * .2f, h * .65f)
            poly(Color(0xFF5B7CFF), 0f, h * .55f, w * .75f, h, 0f, h)
            poly(Color(0xFF00148A), w, h * .6f, w, h, w * .45f, h)
            val s = minOf(w, h) / 900f
            withTransform({
                translate(w / 2 - 512 * s, h * .04f - 160 * s)
                scale(s, s, Offset.Zero)
            }) {
                poly(Color(0xFFD6DFFF), 435f, 190f, 555f, 386f, 350f, 443f)
                poly(Color(0xFFB9C8FF), 395f, 600f, 505f, 722f, 420f, 815f)
                poly(Color.White, 115f, 510f, 825f, 310f, 910f, 345f, 800f, 372f, 605f, 840f, 395f, 600f)
            }
        })
        Column(
            Modifier.align(Alignment.BottomCenter).safeDrawingPadding().padding(20.dp)
                .widthIn(max = 420.dp).fillMaxWidth()
                .glass(backdrop, 36.dp, Color.White.copy(alpha = .12f))
                .verticalScroll(rememberScrollState()).padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            BasicText("FlyGram", style = white.copy(fontSize = 38.sp, fontWeight = FontWeight.Bold))
            BasicText("Сложен, чтобы летать", style = white)
            BasicTextField(
                value = phone,
                onValueChange = { phone = it },
                textStyle = white,
                singleLine = true,
                cursorBrush = SolidColor(Color.White),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                modifier = Modifier.fillMaxWidth()
                    .background(Color(0x55000A50), RoundedCornerShape(28.dp))
                    .padding(horizontal = 22.dp, vertical = 16.dp)
            )
            Box(
                Modifier.fillMaxWidth().height(58.dp)
                    .glass(backdrop, 29.dp, Color(0x660832FF))
                    .clickable { },
                contentAlignment = Alignment.Center
            ) { BasicText("Получить код", style = white.copy(fontWeight = FontWeight.Bold)) }
        }
    }
}
