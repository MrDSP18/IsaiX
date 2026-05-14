package com.isaix.core.designsystem.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.isaix.core.designsystem.theme.NothingRed
import com.isaix.core.designsystem.theme.NothingWhite

@Composable
fun DotMatrixSeekbar(
    progress: Float, // 0.0 to 1.0
    modifier: Modifier = Modifier,
    dotColor: Color = NothingWhite,
    activeColor: Color = NothingRed,
    dotRadius: Float = 4f,
    spacing: Float = 16f
) {
    Canvas(modifier = modifier.fillMaxWidth().height(20.dp)) {
        val width = size.width
        val centerY = size.height / 2
        
        var currentX = 0f
        while (currentX < width) {
            val isPassed = (currentX / width) <= progress
            drawCircle(
                color = if (isPassed) activeColor else dotColor.copy(alpha = 0.3f),
                radius = dotRadius,
                center = Offset(currentX, centerY)
            )
            currentX += spacing
        }
    }
}
