package com.fullcontrol.tech

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

// Aane wale waqton mein is module ko update kar ke camera path detection jorhenge
object CameraPathModule {
    fun isReady(): Boolean = true
}

// Aane wale waqton mein is module ko update kar ke full mobile control jorhenge
object FullPhoneControlModule {
    fun isReady(): Boolean = true
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FullControlDottedOrbScreen()
        }
    }
}

@Composable
fun FullControlDottedOrbScreen() {
    var isActive by remember { mutableStateOf(false) }
    var tapCount by remember { mutableIntStateOf(0) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .pointerInput(Unit) {
                detectTapGestures(
                    onTap = {
                        tapCount += 1
                        if (tapCount >= 3) {
                            isActive = false
                            tapCount = 0
                        }
                    },
                    onDoubleTap = {
                        isActive = true
                        tapCount = 0
                    }
                )
            },
        contentAlignment = Alignment.Center
    ) {
        DottedTechnologyOrb(active = isActive)
    }
}

@Composable
fun DottedTechnologyOrb(active: Boolean) {
    val primaryColor = if (active) Color(0xFF00E676) else Color(0xFFFF80AB)
    val glowColor = primaryColor.copy(alpha = 0.22f)

    Canvas(modifier = Modifier.size(220.dp)) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val baseRadius = size.minDimension * 0.34f

        // Halka transparent glow circle
        drawCircle(
            color = glowColor,
            radius = baseRadius * 1.18f,
            center = center
        )

        // Outer dotted ring
        val outerDots = 24
        for (i in 0 until outerDots) {
            val angle = (2.0 * PI * i / outerDots)
            val x = center.x + (baseRadius * cos(angle)).toFloat()
            val y = center.y + (baseRadius * sin(angle)).toFloat()
            drawCircle(
                color = primaryColor,
                radius = 7f,
                center = Offset(x, y)
            )
        }

        // Inner dotted ring
        val innerDots = 12
        for (i in 0 until innerDots) {
            val angle = (2.0 * PI * i / innerDots)
            val x = center.x + ((baseRadius * 0.52f) * cos(angle)).toFloat()
            val y = center.y + ((baseRadius * 0.52f) * sin(angle)).toFloat()
            drawCircle(
                color = primaryColor.copy(alpha = 0.85f),
                radius = 5f,
                center = Offset(x, y)
            )
        }

        // Center dot
        drawCircle(
            color = primaryColor,
            radius = 10f,
            center = center
        )
    }
}
