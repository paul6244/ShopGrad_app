package com.example.shopgrad.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shopgrad.R
import com.example.shopgrad.ui.theme.GradientEnd
import com.example.shopgrad.ui.theme.GradientStart
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

@Composable
fun SplashScreen(
    onFinished: () -> Unit,
    modifier: Modifier = Modifier
) {
    var started by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        started = true
        delay(2800)
        onFinished()
    }

    val infinite = rememberInfiniteTransition(label = "splash")

    // --- Background: two giant gradient blobs drifting in opposite directions ---
    val drift1 by infinite.animateFloat(0f, 1f, infiniteRepeatable(tween(4000, easing = FastOutSlowInEasing), RepeatMode.Reverse), "d1")
    val drift2 by infinite.animateFloat(0f, 1f, infiniteRepeatable(tween(5000, easing = FastOutSlowInEasing), RepeatMode.Reverse), "d2")

    // --- Icon entrance ---
    val iconScale by animateFloatAsState(
        targetValue = if (started) 1f else 0.2f,
        animationSpec = spring(dampingRatio = 0.5f, stiffness = 160f),
        label = "icon_scale"
    )
    val iconAlpha by animateFloatAsState(
        targetValue = if (started) 1f else 0f,
        animationSpec = tween(500),
        label = "icon_alpha"
    )

    // --- Icon idle: float + breathing pulse ---
    val floatY by infinite.animateFloat(-12f, 12f, infiniteRepeatable(tween(1800, easing = FastOutSlowInEasing), RepeatMode.Reverse), "float")
    val pulse by infinite.animateFloat(1f, 1.06f, infiniteRepeatable(tween(1400, easing = FastOutSlowInEasing), RepeatMode.Reverse), "pulse")

    // --- Radar rings behind the icon ---
    val ringProgress by infinite.animateFloat(0f, 1f, infiniteRepeatable(tween(2200, easing = FastOutSlowInEasing), RepeatMode.Restart), "ring")

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF0F0520)),
        contentAlignment = Alignment.Center
    ) {
        // Drifting gradient orbs
        Box(
            modifier = Modifier
                .size(420.dp)
                .offset {
                    IntOffset(
                        (-140 + drift1 * 120).dp.roundToPx(),
                        (-160 + drift2 * 140).dp.roundToPx()
                    )
                }
                .alpha(0.55f)
                .background(
                    Brush.radialGradient(listOf(Color(0xFFF43F5E).copy(alpha = 0.8f), Color.Transparent)),
                    shape = CircleShape
                )
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .size(460.dp)
                .offset {
                    IntOffset(
                        (120 - drift2 * 140).dp.roundToPx(),
                        (160 - drift1 * 120).dp.roundToPx()
                    )
                }
                .alpha(0.5f)
                .background(
                    Brush.radialGradient(listOf(Color(0xFFA855F7).copy(alpha = 0.8f), Color.Transparent)),
                    shape = CircleShape
                )
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Logo with radar rings
            Box(contentAlignment = Alignment.Center) {
                // Expanding rings
                repeat(3) { i ->
                    val phase = ((ringProgress + i * 0.33f) % 1f)
                    Box(
                        modifier = Modifier
                            .size((90 + phase * 160).dp)
                            .alpha((1f - phase) * 0.5f)
                            .border(2.dp, Color.White.copy(alpha = 0.7f), CircleShape)
                    )
                }

                Image(
                    painter = painterResource(id = R.drawable.shopgrad_app_icon),
                    contentDescription = "ShopGrad logo",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .size(120.dp)
                        .scale(iconScale * pulse)
                        .alpha(iconAlpha)
                        .graphicsLayer { translationY = floatY }
                )
            }

            Spacer(modifier = Modifier.height(36.dp))

            // Brand name — each letter springs in with stagger
            Row {
                "ShopGrad".forEachIndexed { i, ch ->
                    AnimatedVisibility(
                        visible = started,
                        enter = slideInVertically(
                            animationSpec = spring(dampingRatio = 0.5f, stiffness = 220f),
                            initialOffsetY = { it * 2 }
                        ) + fadeIn(animationSpec = tween(400, delayMillis = 600 + i * 70))
                    ) {
                        Text(
                            text = ch.toString(),
                            color = Color.White,
                            fontSize = 42.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            AnimatedVisibility(
                visible = started,
                enter = fadeIn(animationSpec = tween(700, delayMillis = 1400))
            ) {
                Text(
                    text = "Everything you love, delivered",
                    color = Color.White.copy(alpha = 0.8f),
                    style = MaterialTheme.typography.bodyMedium,
                    letterSpacing = 2.sp
                )
            }

            Spacer(modifier = Modifier.height(56.dp))

            AnimatedVisibility(
                visible = started,
                enter = fadeIn(animationSpec = tween(400, delayMillis = 1700))
            ) {
                CircularProgressIndicator(
                    color = Color.White,
                    strokeWidth = 2.5.dp,
                    modifier = Modifier.size(30.dp)
                )
            }
        }
    }
}
