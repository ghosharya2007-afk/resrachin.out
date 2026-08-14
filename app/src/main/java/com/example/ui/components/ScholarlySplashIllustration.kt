package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke

/**
 * High-fidelity graphic novel style vector illustration of the conference room research exchange.
 * Features:
 * - Hand in teal sleeve passing a spiral-bound research report across a sunlit wooden table.
 * - Smiling professional colleague in grey blazer receiving the notebook.
 * - Colleague packing briefcase near whiteboard in background.
 * - Architecture: large sunlit windows, track lights, glass partitions, and conference chairs.
 */
@Composable
fun ScholarlySplashIllustration(
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "sunbeamPulse")
    val sunbeamAlpha by infiniteTransition.animateFloat(
        initialValue = 0.18f,
        targetValue = 0.28f,
        animationSpec = infiniteRepeatable(
            animation = tween(2400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "sunbeam"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        // Palette Definition matching the reference art
        val skyWindow = Color(0xFFDCEEFB)
        val windowFrame = Color(0xFFC7D9E5)
        val wallBg = Color(0xFFD4E7ED)
        val floorBg = Color(0xFFE8ECEF)
        val tableWoodLight = Color(0xFFF7D9AA)
        val tableWoodBase = Color(0xFFE9BF86)
        val tableWoodDark = Color(0xFFCB9B63)
        val tableWoodStripe = Color(0xFFBF8A50)
        val inkBlack = Color(0xFF1E242B)
        val inkDark = Color(0xFF2B333D)

        // Sunlight
        val sunbeamColor = Color(0xFFFFF9DE).copy(alpha = sunbeamAlpha)

        // People & clothing colors
        val skinTealArm = Color(0xFFB57D48)
        val tealSleeve = Color(0xFF0D9488)
        val tealSleeveShadow = Color(0xFF0F766E)
        val tealSleeveHighlight = Color(0xFF14B8A6)

        val womanSkin = Color(0xFFD08A55)
        val womanSkinShadow = Color(0xFFB36B38)
        val womanSkinHighlight = Color(0xFFE2A06E)
        val womanLip = Color(0xFF9E483B)
        val womanHair = Color(0xFF1F1B18)
        val womanBlazer = Color(0xFF86929D)
        val womanBlazerShadow = Color(0xFF6B7782)
        val womanBlazerLight = Color(0xFFA2ACB5)
        val womanShirt = Color(0xFFFFFFFF)

        val bgPersonHair = Color(0xFF7A4329)
        val bgPersonSkin = Color(0xFFE8B699)
        val bgPersonShirt = Color(0xFF1E3A6D)
        val bgPersonPants = Color(0xFF658A9E)
        val briefcaseLeather = Color(0xFF5E3929)
        val folderManila = Color(0xFFF2CE78)

        val chairDark = Color(0xFF3B4856)
        val chairMetal = Color(0xFF8C9BAE)
        val whiteboardFrame = Color(0xFFB3C5D1)

        // 1. Room Background Wall & Window
        drawRect(color = wallBg, size = size)

        // Left Windows
        val windowWidth = w * 0.28f
        drawRect(
            color = skyWindow,
            topLeft = Offset(0f, 0f),
            size = Size(windowWidth, h * 0.65f)
        )
        // Window Mullions (vertical & horizontal frame bars)
        drawLine(
            color = windowFrame,
            start = Offset(windowWidth * 0.35f, 0f),
            end = Offset(windowWidth * 0.35f, h * 0.65f),
            strokeWidth = 6f
        )
        drawLine(
            color = windowFrame,
            start = Offset(windowWidth * 0.72f, 0f),
            end = Offset(windowWidth * 0.72f, h * 0.65f),
            strokeWidth = 6f
        )
        drawLine(
            color = windowFrame,
            start = Offset(0f, h * 0.25f),
            end = Offset(windowWidth, h * 0.25f),
            strokeWidth = 8f
        )

        // 2. Ceiling track lighting fixture
        val trackY = h * 0.08f
        drawLine(
            color = inkBlack,
            start = Offset(w * 0.35f, trackY),
            end = Offset(w * 0.75f, trackY),
            strokeWidth = 4f
        )
        // Spotlights hanging from track
        val spotX1 = w * 0.44f
        val spotX2 = w * 0.58f
        val spotX3 = w * 0.68f
        listOf(spotX1, spotX2, spotX3).forEach { sx ->
            drawLine(color = inkBlack, start = Offset(sx, trackY), end = Offset(sx, trackY + 16f), strokeWidth = 3f)
            drawRoundRect(
                color = inkBlack,
                topLeft = Offset(sx - 10f, trackY + 16f),
                size = Size(20f, 12f),
                cornerRadius = CornerRadius(4f, 4f)
            )
        }

        // 3. Whiteboard on back wall
        val wbLeft = w * 0.35f
        val wbTop = h * 0.16f
        val wbWidth = w * 0.28f
        val wbHeight = h * 0.22f
        drawRoundRect(
            color = Color.White,
            topLeft = Offset(wbLeft, wbTop),
            size = Size(wbWidth, wbHeight),
            cornerRadius = CornerRadius(4f, 4f)
        )
        drawRoundRect(
            color = whiteboardFrame,
            topLeft = Offset(wbLeft, wbTop),
            size = Size(wbWidth, wbHeight),
            cornerRadius = CornerRadius(4f, 4f),
            style = Stroke(width = 4f)
        )
        // Diagram lines on whiteboard (Bar chart, pie chart, nodes)
        drawLine(color = Color(0xFF6B8A9E), start = Offset(wbLeft + 20f, wbTop + 35f), end = Offset(wbLeft + 70f, wbTop + 25f), strokeWidth = 2.5f)
        drawLine(color = Color(0xFF6B8A9E), start = Offset(wbLeft + 70f, wbTop + 25f), end = Offset(wbLeft + 110f, wbTop + 45f), strokeWidth = 2.5f)
        drawCircle(color = Color(0xFF8DAA91), radius = 14f, center = Offset(wbLeft + wbWidth - 45f, wbTop + 40f), style = Stroke(width = 2.5f))
        drawRect(color = Color(0xFFD4A373).copy(alpha = 0.7f), topLeft = Offset(wbLeft + 25f, wbTop + 75f), size = Size(18f, 25f))
        drawRect(color = Color(0xFF8DAA91).copy(alpha = 0.7f), topLeft = Offset(wbLeft + 50f, wbTop + 65f), size = Size(18f, 35f))

        // 4. Background Colleague packing folder into briefcase
        val bgPersonCx = w * 0.67f
        val bgPersonCy = h * 0.28f
        // Head & hair
        drawCircle(color = bgPersonHair, radius = 24f, center = Offset(bgPersonCx, bgPersonCy - 30f))
        drawCircle(color = bgPersonSkin, radius = 16f, center = Offset(bgPersonCx - 3f, bgPersonCy - 26f))
        // White collar
        drawCircle(color = Color.White, radius = 10f, center = Offset(bgPersonCx, bgPersonCy - 8f))
        // Navy blue sweater
        val bgTorso = Path().apply {
            moveTo(bgPersonCx - 22f, bgPersonCy - 6f)
            lineTo(bgPersonCx + 22f, bgPersonCy - 6f)
            lineTo(bgPersonCx + 28f, bgPersonCy + 75f)
            lineTo(bgPersonCx - 26f, bgPersonCy + 75f)
            close()
        }
        drawPath(path = bgTorso, color = bgPersonShirt)
        drawPath(path = bgTorso, color = inkBlack, style = Stroke(width = 3f))

        // Arms reaching into bag
        val bgArm = Path().apply {
            moveTo(bgPersonCx + 18f, bgPersonCy + 10f)
            lineTo(bgPersonCx + 35f, bgPersonCy + 45f)
            lineTo(bgPersonCx + 15f, bgPersonCy + 65f)
        }
        drawPath(path = bgArm, color = inkBlack, style = Stroke(width = 5f, cap = StrokeCap.Round))

        // Manila folder & briefcase in background
        drawRoundRect(
            color = folderManila,
            topLeft = Offset(bgPersonCx - 5f, bgPersonCy + 42f),
            size = Size(38f, 32f),
            cornerRadius = CornerRadius(3f, 3f)
        )
        drawRoundRect(
            color = inkBlack,
            topLeft = Offset(bgPersonCx - 5f, bgPersonCy + 42f),
            size = Size(38f, 32f),
            cornerRadius = CornerRadius(3f, 3f),
            style = Stroke(width = 2.5f)
        )
        // Leather Briefcase
        drawRoundRect(
            color = briefcaseLeather,
            topLeft = Offset(bgPersonCx - 10f, bgPersonCy + 65f),
            size = Size(54f, 40f),
            cornerRadius = CornerRadius(4f, 4f)
        )
        drawRoundRect(
            color = inkBlack,
            topLeft = Offset(bgPersonCx - 10f, bgPersonCy + 65f),
            size = Size(54f, 40f),
            cornerRadius = CornerRadius(4f, 4f),
            style = Stroke(width = 3f)
        )

        // 5. Background Conference Chairs (Left and middle)
        val chairLeft = Path().apply {
            moveTo(w * 0.04f, h * 0.38f)
            lineTo(w * 0.18f, h * 0.38f)
            lineTo(w * 0.16f, h * 0.65f)
            lineTo(w * 0.02f, h * 0.65f)
            close()
        }
        drawPath(path = chairLeft, color = chairDark)
        drawPath(path = chairLeft, color = inkBlack, style = Stroke(width = 3f))
        // Metallic armrest
        drawLine(color = chairMetal, start = Offset(w * 0.03f, h * 0.52f), end = Offset(w * 0.16f, h * 0.52f), strokeWidth = 5f, cap = StrokeCap.Round)

        // 6. Large Sunlit Angled Meeting Table (Perspective from bottom-left to bottom-right)
        val tablePath = Path().apply {
            moveTo(0f, h * 0.52f)
            lineTo(w, h * 0.72f)
            lineTo(w, h)
            lineTo(0f, h)
            close()
        }
        // Base wood color
        drawPath(path = tablePath, color = tableWoodBase)

        // Table Wood Grain Slats / Perspective Lines
        for (i in 0..14) {
            val startX = (w / 14f) * i
            drawLine(
                color = tableWoodStripe.copy(alpha = 0.35f),
                start = Offset(startX, h * 0.52f + (h * 0.20f) * (startX / w)),
                end = Offset(startX * 1.15f - 40f, h),
                strokeWidth = 2.5f
            )
        }

        // Table Edge Bevel Highlight & Shadow
        drawLine(
            color = tableWoodLight,
            start = Offset(0f, h * 0.52f),
            end = Offset(w, h * 0.72f),
            strokeWidth = 5f
        )
        drawLine(
            color = inkBlack,
            start = Offset(0f, h * 0.52f),
            end = Offset(w, h * 0.72f),
            strokeWidth = 3f
        )

        // 7. Diagonal Sunbeam Stream across the room
        val sunbeamPath = Path().apply {
            moveTo(0f, h * 0.05f)
            lineTo(w * 0.52f, h * 0.22f)
            lineTo(w * 0.35f, h)
            lineTo(0f, h)
            close()
        }
        drawPath(path = sunbeamPath, color = sunbeamColor)

        // 8. Foreground Left Arm & Hand (Teal Sleeve passing the book)
        val armPath = Path().apply {
            moveTo(-20f, h * 0.05f)
            lineTo(w * 0.16f, h * 0.24f)
            lineTo(w * 0.22f, h * 0.38f)
            lineTo(w * 0.12f, h * 0.44f)
            lineTo(-20f, h * 0.28f)
            close()
        }
        drawPath(path = armPath, color = tealSleeve)
        drawPath(path = armPath, color = tealSleeveShadow.copy(alpha = 0.5f), style = Stroke(width = 8f))
        drawPath(path = armPath, color = inkBlack, style = Stroke(width = 4f, join = StrokeJoin.Round))

        // Left Arm Cuff / Wrist & Hand holding book
        val wristX = w * 0.18f
        val wristY = h * 0.40f
        val handX = w * 0.30f
        val handY = h * 0.46f

        val leftHandPath = Path().apply {
            moveTo(wristX, wristY)
            lineTo(handX, handY)
            lineTo(handX + 18f, handY + 12f)
            lineTo(handX - 10f, handY + 32f)
            lineTo(wristX - 25f, wristY + 18f)
            close()
        }
        drawPath(path = leftHandPath, color = skinTealArm)
        drawPath(path = leftHandPath, color = inkBlack, style = Stroke(width = 3.5f, join = StrokeJoin.Round))

        // Thumb gripping the binder cover
        val thumbPath = Path().apply {
            moveTo(handX - 15f, handY + 5f)
            quadraticTo(handX + 15f, handY - 10f, handX + 24f, handY + 6f)
            quadraticTo(handX + 5f, handY + 18f, handX - 15f, handY + 14f)
            close()
        }
        drawPath(path = thumbPath, color = skinTealArm)
        drawPath(path = thumbPath, color = inkBlack, style = Stroke(width = 3f))

        // 9. Spiral Bound Research Notebook / Binder
        val bookCenter = Offset(w * 0.45f, h * 0.53f)
        val bookW = w * 0.34f
        val bookH = h * 0.19f

        // Cast shadow of the book on the wooden table
        val bookShadow = Path().apply {
            moveTo(bookCenter.x - bookW * 0.46f, bookCenter.y - bookH * 0.35f + 14f)
            lineTo(bookCenter.x + bookW * 0.55f + 12f, bookCenter.y - bookH * 0.35f + 14f)
            lineTo(bookCenter.x + bookW * 0.42f + 12f, bookCenter.y + bookH * 0.55f + 14f)
            lineTo(bookCenter.x - bookW * 0.56f, bookCenter.y + bookH * 0.55f + 14f)
            close()
        }
        drawPath(path = bookShadow, color = inkBlack.copy(alpha = 0.22f))

        // Book Cover / Stack
        val bookCover = Path().apply {
            moveTo(bookCenter.x - bookW * 0.46f, bookCenter.y - bookH * 0.42f)
            lineTo(bookCenter.x + bookW * 0.52f, bookCenter.y - bookH * 0.32f)
            lineTo(bookCenter.x + bookW * 0.38f, bookCenter.y + bookH * 0.48f)
            lineTo(bookCenter.x - bookW * 0.58f, bookCenter.y + bookH * 0.36f)
            close()
        }
        drawPath(path = bookCover, color = Color.White)
        drawPath(path = bookCover, color = inkBlack, style = Stroke(width = 3.5f, join = StrokeJoin.Round))

        // Stack thickness (lower edge)
        val bookSpine = Path().apply {
            moveTo(bookCenter.x - bookW * 0.58f, bookCenter.y + bookH * 0.36f)
            lineTo(bookCenter.x + bookW * 0.38f, bookCenter.y + bookH * 0.48f)
            lineTo(bookCenter.x + bookW * 0.38f, bookCenter.y + bookH * 0.54f)
            lineTo(bookCenter.x - bookW * 0.58f, bookCenter.y + bookH * 0.42f)
            close()
        }
        drawPath(path = bookSpine, color = Color(0xFFE2E8F0))
        drawPath(path = bookSpine, color = inkBlack, style = Stroke(width = 3f))

        // Colored document index tabs (cyan and blue tabs on side)
        val tab1 = Path().apply {
            moveTo(bookCenter.x + bookW * 0.42f, bookCenter.y + bookH * 0.12f)
            lineTo(bookCenter.x + bookW * 0.49f, bookCenter.y + bookH * 0.16f)
            lineTo(bookCenter.x + bookW * 0.46f, bookCenter.y + bookH * 0.28f)
            lineTo(bookCenter.x + bookW * 0.39f, bookCenter.y + bookH * 0.24f)
            close()
        }
        drawPath(path = tab1, color = Color(0xFF0284C7)) // Deep blue tab
        drawPath(path = tab1, color = inkBlack, style = Stroke(width = 2f))

        val tab2 = Path().apply {
            moveTo(bookCenter.x + bookW * 0.39f, bookCenter.y + bookH * 0.26f)
            lineTo(bookCenter.x + bookW * 0.45f, bookCenter.y + bookH * 0.30f)
            lineTo(bookCenter.x + bookW * 0.42f, bookCenter.y + bookH * 0.42f)
            lineTo(bookCenter.x + bookW * 0.36f, bookCenter.y + bookH * 0.38f)
            close()
        }
        drawPath(path = tab2, color = Color(0xFF06B6D4)) // Cyan tab
        drawPath(path = tab2, color = inkBlack, style = Stroke(width = 2f))

        // Spiral Rings along the top/left edge of notebook
        for (i in 0..11) {
            val fraction = i / 11f
            val ringX = (bookCenter.x - bookW * 0.46f) * (1f - fraction) + (bookCenter.x - bookW * 0.58f) * fraction - 6f
            val ringY = (bookCenter.y - bookH * 0.42f) * (1f - fraction) + (bookCenter.y + bookH * 0.36f) * fraction
            drawCircle(
                color = inkBlack,
                radius = 5.5f,
                center = Offset(ringX, ringY),
                style = Stroke(width = 2.5f)
            )
        }

        // Note lines and checkmarks on binder cover
        for (i in 0..4) {
            val lineYOffset = -bookH * 0.22f + i * 16f
            drawLine(
                color = Color(0xFF64748B),
                start = Offset(bookCenter.x - bookW * 0.22f, bookCenter.y + lineYOffset),
                end = Offset(bookCenter.x + bookW * 0.24f, bookCenter.y + lineYOffset + 8f),
                strokeWidth = 2.5f,
                cap = StrokeCap.Round
            )
        }

        // 10. Stack of Index / Business Cards on the table
        val cardX = w * 0.56f
        val cardY = h * 0.82f
        val cardW = w * 0.16f
        val cardH = h * 0.08f

        drawRoundRect(
            color = Color.White,
            topLeft = Offset(cardX, cardY),
            size = Size(cardW, cardH),
            cornerRadius = CornerRadius(4f, 4f)
        )
        drawRoundRect(
            color = inkBlack,
            topLeft = Offset(cardX, cardY),
            size = Size(cardW, cardH),
            cornerRadius = CornerRadius(4f, 4f),
            style = Stroke(width = 2.5f)
        )
        // Geometric corner mark on card
        drawLine(color = Color(0xFF64748B), start = Offset(cardX + 10f, cardY + 12f), end = Offset(cardX + 22f, cardY + 12f), strokeWidth = 2f)
        drawLine(color = Color(0xFF64748B), start = Offset(cardX + 10f, cardY + 12f), end = Offset(cardX + 10f, cardY + 22f), strokeWidth = 2f)

        // 11. Right Colleague (Woman in Tailored Grey Blazer)
        val womanCx = w * 0.82f
        val womanCy = h * 0.28f

        // Head & Natural Curly Hair
        val headRadius = w * 0.11f
        // Hair base
        drawCircle(color = womanHair, radius = headRadius * 1.18f, center = Offset(womanCx, womanCy))
        // Curly texture clusters around head
        for (angle in 0..16) {
            val rad = Math.toRadians(angle * 22.5).toFloat()
            val curlX = womanCx + (headRadius * 1.05f) * kotlin.math.cos(rad)
            val curlY = womanCy + (headRadius * 1.05f) * kotlin.math.sin(rad)
            drawCircle(color = womanHair, radius = 16f, center = Offset(curlX, curlY))
        }

        // Face & Cheeks
        val facePath = Path().apply {
            moveTo(womanCx - headRadius * 0.72f, womanCy - headRadius * 0.2f)
            quadraticTo(womanCx - headRadius * 0.85f, womanCy + headRadius * 0.45f, womanCx - headRadius * 0.35f, womanCy + headRadius * 0.85f)
            quadraticTo(womanCx, womanCy + headRadius * 1.05f, womanCx + headRadius * 0.45f, womanCy + headRadius * 0.75f)
            quadraticTo(womanCx + headRadius * 0.85f, womanCy + headRadius * 0.3f, womanCx + headRadius * 0.75f, womanCy - headRadius * 0.2f)
            close()
        }
        drawPath(path = facePath, color = womanSkin)
        drawPath(path = facePath, color = inkBlack, style = Stroke(width = 3.5f))

        // Ear & Earring
        drawCircle(color = womanSkin, radius = 14f, center = Offset(womanCx + headRadius * 0.82f, womanCy + headRadius * 0.3f))
        drawCircle(color = inkBlack, radius = 14f, center = Offset(womanCx + headRadius * 0.82f, womanCy + headRadius * 0.3f), style = Stroke(width = 3f))
        drawCircle(color = Color(0xFFD4A373), radius = 5f, center = Offset(womanCx + headRadius * 0.82f, womanCy + headRadius * 0.48f))

        // Facial Features (Expressive comic styling)
        // Eyebrows
        drawLine(
            color = inkBlack,
            start = Offset(womanCx - headRadius * 0.52f, womanCy - headRadius * 0.05f),
            end = Offset(womanCx - headRadius * 0.18f, womanCy - headRadius * 0.14f),
            strokeWidth = 4.5f,
            cap = StrokeCap.Round
        )
        drawLine(
            color = inkBlack,
            start = Offset(womanCx - headRadius * 0.02f, womanCy - headRadius * 0.14f),
            end = Offset(womanCx + headRadius * 0.38f, womanCy - headRadius * 0.02f),
            strokeWidth = 4.5f,
            cap = StrokeCap.Round
        )

        // Eyes (Warm smiling almond eyes)
        val eye1 = Path().apply {
            moveTo(womanCx - headRadius * 0.50f, womanCy + headRadius * 0.12f)
            quadraticTo(womanCx - headRadius * 0.32f, womanCy + headRadius * 0.04f, womanCx - headRadius * 0.18f, womanCy + headRadius * 0.14f)
        }
        drawPath(path = eye1, color = inkBlack, style = Stroke(width = 3.5f, cap = StrokeCap.Round))
        drawCircle(color = inkBlack, radius = 6f, center = Offset(womanCx - headRadius * 0.34f, womanCy + headRadius * 0.13f))

        val eye2 = Path().apply {
            moveTo(womanCx + headRadius * 0.04f, womanCy + headRadius * 0.14f)
            quadraticTo(womanCx + headRadius * 0.20f, womanCy + headRadius * 0.06f, womanCx + headRadius * 0.36f, womanCy + headRadius * 0.15f)
        }
        drawPath(path = eye2, color = inkBlack, style = Stroke(width = 3.5f, cap = StrokeCap.Round))
        drawCircle(color = inkBlack, radius = 6f, center = Offset(womanCx + headRadius * 0.20f, womanCy + headRadius * 0.15f))

        // Nose
        val nosePath = Path().apply {
            moveTo(womanCx - headRadius * 0.12f, womanCy + headRadius * 0.15f)
            lineTo(womanCx - headRadius * 0.16f, womanCy + headRadius * 0.42f)
            lineTo(womanCx - headRadius * 0.02f, womanCy + headRadius * 0.44f)
        }
        drawPath(path = nosePath, color = womanSkinShadow, style = Stroke(width = 3f, cap = StrokeCap.Round, join = StrokeJoin.Round))

        // Warm Gracious Smile & Lips
        val smilePath = Path().apply {
            moveTo(womanCx - headRadius * 0.35f, womanCy + headRadius * 0.60f)
            quadraticTo(womanCx - headRadius * 0.05f, womanCy + headRadius * 0.78f, womanCx + headRadius * 0.24f, womanCy + headRadius * 0.62f)
        }
        drawPath(path = smilePath, color = womanLip, style = Stroke(width = 4f, cap = StrokeCap.Round))

        // Neck
        val neckPath = Path().apply {
            moveTo(womanCx - headRadius * 0.28f, womanCy + headRadius * 0.85f)
            lineTo(womanCx - headRadius * 0.28f, womanCy + headRadius * 1.4f)
            lineTo(womanCx + headRadius * 0.32f, womanCy + headRadius * 1.4f)
            lineTo(womanCx + headRadius * 0.32f, womanCy + headRadius * 0.85f)
            close()
        }
        drawPath(path = neckPath, color = womanSkin)
        drawPath(path = neckPath, color = inkBlack, style = Stroke(width = 3f))

        // White inner shirt V-neck
        val innerShirt = Path().apply {
            moveTo(womanCx - headRadius * 0.35f, womanCy + headRadius * 1.35f)
            lineTo(womanCx, womanCy + headRadius * 1.85f)
            lineTo(womanCx + headRadius * 0.35f, womanCy + headRadius * 1.35f)
            close()
        }
        drawPath(path = innerShirt, color = womanShirt)
        drawPath(path = innerShirt, color = inkBlack, style = Stroke(width = 3f))

        // Tailored Grey Suit Blazer (Torso & Shoulders)
        val blazerTorso = Path().apply {
            moveTo(womanCx - w * 0.22f, womanCy + headRadius * 1.45f)
            lineTo(womanCx - headRadius * 0.35f, womanCy + headRadius * 1.35f)
            lineTo(womanCx - headRadius * 0.15f, womanCy + headRadius * 2.2f)
            lineTo(womanCx - w * 0.30f, h * 0.85f)
            lineTo(w + 40f, h * 0.85f)
            lineTo(w + 40f, womanCy + headRadius * 1.55f)
            close()
        }
        drawPath(path = blazerTorso, color = womanBlazer)
        drawPath(path = blazerTorso, color = inkBlack, style = Stroke(width = 4f, join = StrokeJoin.Round))

        // Lapels of Blazer
        val lapelLeft = Path().apply {
            moveTo(womanCx - headRadius * 0.35f, womanCy + headRadius * 1.35f)
            lineTo(womanCx - headRadius * 0.65f, womanCy + headRadius * 1.8f)
            lineTo(womanCx - headRadius * 0.15f, womanCy + headRadius * 2.2f)
            close()
        }
        drawPath(path = lapelLeft, color = womanBlazerLight)
        drawPath(path = lapelLeft, color = inkBlack, style = Stroke(width = 3.5f))

        // Right Arm in Blazer reaching across table to receive binder
        val rightArmPath = Path().apply {
            moveTo(womanCx - headRadius * 0.45f, womanCy + headRadius * 2.0f)
            lineTo(w * 0.62f, h * 0.65f)
            lineTo(w * 0.64f, h * 0.75f)
            lineTo(womanCx - headRadius * 0.15f, h * 0.80f)
            close()
        }
        drawPath(path = rightArmPath, color = womanBlazer)
        drawPath(path = rightArmPath, color = inkBlack, style = Stroke(width = 4f, join = StrokeJoin.Round))

        // Right Hand reaching out over the binder
        val receivingHandX = w * 0.58f
        val receivingHandY = h * 0.64f
        val receivingHand = Path().apply {
            moveTo(w * 0.63f, h * 0.66f)
            lineTo(receivingHandX, receivingHandY)
            lineTo(receivingHandX - 25f, receivingHandY - 4f)
            quadraticTo(receivingHandX - 35f, receivingHandY + 12f, receivingHandX - 10f, receivingHandY + 22f)
            lineTo(w * 0.63f, h * 0.74f)
            close()
        }
        drawPath(path = receivingHand, color = womanSkin)
        drawPath(path = receivingHand, color = inkBlack, style = Stroke(width = 3.5f, join = StrokeJoin.Round))
    }
}
