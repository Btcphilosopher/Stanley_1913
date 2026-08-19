package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.CustomizationState
import com.example.model.StanleyColor
import kotlin.math.cos
import kotlin.math.sin

@OptIn(ExperimentalTextApi::class)
@Composable
fun Stanley3DTumblerCanvas(
    customization: CustomizationState,
    modifier: Modifier = Modifier,
    rotationYAngle: Float = 0f,
    onRotationChange: ((Float) -> Unit)? = null,
    zoomScale: Float = 1.0f,
    isAutoRotating: Boolean = false,
    showDimensions: Boolean = false
) {
    var manualAngle by remember { mutableFloatStateOf(rotationYAngle) }
    var scale by remember { mutableFloatStateOf(zoomScale) }

    val infiniteTransition = rememberInfiniteTransition(label = "autoRotate")
    val autoAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(12000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "autoSpin"
    )

    val currentAngle = if (isAutoRotating) (manualAngle + autoAngle) % 360f else manualAngle
    val textMeasurer = rememberTextMeasurer()

    val tumblerColor = remember(customization.selectedColor) {
        Color(android.graphics.Color.parseColor(customization.selectedColor.hexCode))
    }

    val bootColor = remember(customization.bootColor) {
        customization.bootColor?.let { Color(android.graphics.Color.parseColor(it.hexCode)) }
    }

    Box(
        modifier = modifier
            .pointerInput(Unit) {
                detectTransformGestures { _, pan, zoom, _ ->
                    manualAngle = (manualAngle + pan.x * 0.8f) % 360f
                    onRotationChange?.invoke(manualAngle)
                    scale = (scale * zoom).coerceIn(0.7f, 1.4f)
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height
            val centerX = width / 2f
            val centerY = height / 2f

            val baseWidth = (width * 0.38f) * scale
            val baseHeight = (height * 0.58f) * scale

            // Radians for 3D rotation projection
            val rad = Math.toRadians(currentAngle.toDouble())
            val cosRad = cos(rad).toFloat()
            val sinRad = sin(rad).toFloat()

            // Outer shadow / pedestal ground reflection
            drawOval(
                brush = Brush.radialGradient(
                    colors = listOf(Color.Black.copy(alpha = 0.25f), Color.Transparent),
                    center = Offset(centerX, centerY + baseHeight / 2 + 18.dp.toPx()),
                    radius = baseWidth * 0.8f
                ),
                topLeft = Offset(centerX - baseWidth * 0.8f, centerY + baseHeight / 2 + 5.dp.toPx()),
                size = Size(baseWidth * 1.6f, 26.dp.toPx())
            )

            val tumblerTop = centerY - baseHeight * 0.42f
            val tumblerBottom = centerY + baseHeight * 0.42f
            val cupTopWidth = baseWidth
            val cupBottomWidth = baseWidth * 0.72f // Tapered silhouette fit for cup holders!

            val cupPath = Path().apply {
                moveTo(centerX - cupTopWidth / 2, tumblerTop)
                lineTo(centerX + cupTopWidth / 2, tumblerTop)
                lineTo(centerX + cupBottomWidth / 2, tumblerBottom)
                lineTo(centerX - cupBottomWidth / 2, tumblerBottom)
                close()
            }

            // --- 1. CUP BODY SHADING & POWDER COATING ---
            // Realistic cylindrical metallic shading
            val bodyGradient = Brush.horizontalGradient(
                0.0f to tumblerColor.darken(0.35f),
                0.15f to tumblerColor.darken(0.15f),
                0.35f to tumblerColor,
                0.55f to tumblerColor.lighten(0.25f), // Specular highlight strip
                0.80f to tumblerColor,
                1.0f to tumblerColor.darken(0.40f),
                startX = centerX - cupTopWidth / 2,
                endX = centerX + cupTopWidth / 2
            )

            drawPath(path = cupPath, brush = bodyGradient)

            // Metallic rim top
            drawOval(
                brush = Brush.horizontalGradient(
                    listOf(Color(0xFFE0E0E0), Color(0xFFFFFFFF), Color(0xFF9E9E9E))
                ),
                topLeft = Offset(centerX - cupTopWidth / 2, tumblerTop - 6.dp.toPx()),
                size = Size(cupTopWidth, 12.dp.toPx())
            )

            // --- 2. ERGONOMIC HANDLE ---
            // Handle revolves in 3D around the cup (front or side)
            val handleXOffset = cupTopWidth / 2 + 14.dp.toPx()
            val handleVisible = cosRad > -0.7f // visible when handle is facing side/front
            val handleInFront = sinRad > 0f

            fun drawHandle() {
                val handleTopY = tumblerTop + baseHeight * 0.12f
                val handleBottomY = tumblerTop + baseHeight * 0.48f
                val handleOuterX = centerX + handleXOffset * cosRad

                val handlePath = Path().apply {
                    moveTo(centerX + (cupTopWidth / 2 - 4.dp.toPx()) * cosRad, handleTopY)
                    cubicTo(
                        centerX + handleXOffset * 1.3f * cosRad, handleTopY - 10.dp.toPx(),
                        centerX + handleXOffset * 1.3f * cosRad, handleBottomY + 10.dp.toPx(),
                        centerX + (cupBottomWidth / 2 + 4.dp.toPx()) * cosRad, handleBottomY
                    )
                }

                drawPath(
                    path = handlePath,
                    color = Color(0xFF222528),
                    style = Stroke(width = 16.dp.toPx(), cap = StrokeCap.Round)
                )
                // Handle inner grip insert accent
                drawPath(
                    path = handlePath,
                    color = tumblerColor.lighten(0.1f),
                    style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round)
                )
            }

            if (!handleInFront && handleVisible) {
                drawHandle()
            }

            // --- 3. FLOWSTATE LID & STRAW ---
            val lidHeight = 22.dp.toPx()
            val lidTopY = tumblerTop - lidHeight
            drawRoundRect(
                brush = Brush.horizontalGradient(
                    listOf(Color(0xFFDCDCDC), Color(0xFFF5F5F5), Color(0xFFB0B0B0))
                ),
                topLeft = Offset(centerX - cupTopWidth / 2 - 2.dp.toPx(), lidTopY),
                size = Size(cupTopWidth + 4.dp.toPx(), lidHeight),
                cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
            )

            // FlowState rotating cover indicator
            drawCircle(
                color = Color(0xFF2A2E32),
                radius = 8.dp.toPx(),
                center = Offset(centerX + 12.dp.toPx() * cosRad, lidTopY + lidHeight / 2)
            )

            // Reusable Straw
            val strawX = centerX - 10.dp.toPx() * cosRad
            val strawTopY = lidTopY - 48.dp.toPx()
            drawLine(
                color = Color(0xEEFFFFFF),
                start = Offset(strawX, lidTopY),
                end = Offset(strawX, strawTopY),
                strokeWidth = 7.dp.toPx(),
                cap = StrokeCap.Round
            )

            // Straw Topper Accessory if selected
            if (customization.strawTopper != "Standard") {
                val topperColor = when (customization.strawTopper) {
                    "Flower Topper" -> Color(0xFFE05282)
                    "Bear Topper" -> Color(0xFF1E3A2B)
                    else -> Color(0xFFD4AF37)
                }
                drawCircle(
                    color = topperColor,
                    radius = 12.dp.toPx(),
                    center = Offset(strawX, strawTopY + 10.dp.toPx())
                )
                drawCircle(
                    color = Color.White,
                    radius = 4.dp.toPx(),
                    center = Offset(strawX, strawTopY + 10.dp.toPx())
                )
            }

            // --- 4. ENGRAVING & PERSONALISATION (FRONT FACE) ---
            // Rendered if front face is pointing toward camera (sinRad > -0.3)
            val frontVisibility = sinRad // 1 when facing camera, -1 when facing away
            if (frontVisibility > -0.2f) {
                val alpha = ((frontVisibility + 0.2f) / 1.2f).coerceIn(0f, 1f)
                val textX = centerX + (currentAngle % 360f - 180f) * 0.2f // subtle parallax
                val textY = centerY - baseHeight * 0.05f

                val textToEngrave = when {
                    customization.engravingText.isNotEmpty() -> customization.engravingText
                    customization.monogramInitials.isNotEmpty() -> customization.monogramInitials
                    customization.jerseyNumber.isNotEmpty() -> "#" + customization.jerseyNumber
                    else -> "STANLEY 1913"
                }

                // Laser-engraved stainless steel look (silver metallic contrast)
                val textLayoutResult = textMeasurer.measure(
                    text = AnnotatedString(textToEngrave),
                    style = TextStyle(
                        fontSize = if (textToEngrave.length <= 3) 32.sp else 20.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.SansSerif,
                        color = Color(0xFFD8DCDA).copy(alpha = alpha),
                        shadow = Shadow(
                            color = Color.Black.copy(alpha = 0.4f * alpha),
                            offset = Offset(2f, 2f),
                            blurRadius = 4f
                        )
                    )
                )

                val textWidth = textLayoutResult.size.width
                val textHeight = textLayoutResult.size.height

                // Engraved border plate if monogram or text
                drawRoundRect(
                    color = Color.White.copy(alpha = 0.15f * alpha),
                    topLeft = Offset(centerX - textWidth / 2 - 12.dp.toPx(), textY - 8.dp.toPx()),
                    size = Size(textWidth.toFloat() + 24.dp.toPx(), textHeight.toFloat() + 16.dp.toPx()),
                    cornerRadius = CornerRadius(8.dp.toPx()),
                    style = Stroke(width = 1.5.dp.toPx())
                )

                drawText(
                    textMeasurer = textMeasurer,
                    text = textToEngrave,
                    topLeft = Offset(centerX - textWidth / 2, textY),
                    style = TextStyle(
                        fontSize = if (textToEngrave.length <= 3) 32.sp else 20.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.SansSerif,
                        color = Color(0xFFE8ECEB).copy(alpha = alpha)
                    )
                )

                // Render Graphic Symbol if chosen
                if (customization.graphicType != "None") {
                    val graphicY = textY - 36.dp.toPx()
                    val symbol = when (customization.graphicType) {
                        "Compass" -> "🧭"
                        "Pine Tree" -> "🌲"
                        "Flower Power" -> "🌸"
                        "Retro Sun" -> "☀️"
                        else -> "★"
                    }
                    val symbolLayout = textMeasurer.measure(
                        text = AnnotatedString(symbol),
                        style = TextStyle(fontSize = 28.sp)
                    )
                    drawText(
                        textMeasurer = textMeasurer,
                        text = symbol,
                        topLeft = Offset(centerX - symbolLayout.size.width / 2, graphicY)
                    )
                }
            }

            // Handle in front
            if (handleInFront && handleVisible) {
                drawHandle()
            }

            // --- 5. SILICONE PROTECTIVE BOOT ---
            if (bootColor != null) {
                val bootHeight = 36.dp.toPx()
                val bootPath = Path().apply {
                    moveTo(centerX - cupBottomWidth / 2 - 2.dp.toPx(), tumblerBottom - bootHeight)
                    lineTo(centerX + cupBottomWidth / 2 + 2.dp.toPx(), tumblerBottom - bootHeight)
                    lineTo(centerX + cupBottomWidth / 2, tumblerBottom + 2.dp.toPx())
                    lineTo(centerX - cupBottomWidth / 2, tumblerBottom + 2.dp.toPx())
                    close()
                }
                drawPath(
                    path = bootPath,
                    brush = Brush.horizontalGradient(
                        listOf(bootColor.darken(0.2f), bootColor, bootColor.lighten(0.2f))
                    )
                )
            }

            // --- 6. STANLEY WINGED BEAR BRAND LOGO EMBLEM ---
            val logoY = tumblerTop + 18.dp.toPx()
            val logoText = textMeasurer.measure(
                text = AnnotatedString("STANLEY"),
                style = TextStyle(
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 2.sp,
                    color = Color.White.copy(alpha = 0.85f)
                )
            )
            drawText(
                textMeasurer = textMeasurer,
                text = "STANLEY",
                topLeft = Offset(centerX - logoText.size.width / 2, logoY)
            )
        }

        // Overlay rotation instruction indicator
        if (manualAngle == 0f && !isAutoRotating) {
            Box(
                modifier = Modifier
                    .padding(bottom = 12.dp)
                    .align(Alignment.BottomCenter)
            ) {
                Text(
                    text = "👈 Drag to rotate 360° 👉",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black.copy(alpha = 0.6f)
                )
            }
        }
    }
}

private fun Color.darken(factor: Float): Color {
    return Color(
        red = (this.red * (1 - factor)).coerceIn(0f, 1f),
        green = (this.green * (1 - factor)).coerceIn(0f, 1f),
        blue = (this.blue * (1 - factor)).coerceIn(0f, 1f),
        alpha = this.alpha
    )
}

private fun Color.lighten(factor: Float): Color {
    return Color(
        red = (this.red + (1 - this.red) * factor).coerceIn(0f, 1f),
        green = (this.green + (1 - this.green) * factor).coerceIn(0f, 1f),
        blue = (this.blue + (1 - this.blue) * factor).coerceIn(0f, 1f),
        alpha = this.alpha
    )
}
