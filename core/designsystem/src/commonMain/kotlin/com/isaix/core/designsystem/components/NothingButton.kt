package com.isaix.core.designsystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.isaix.core.designsystem.theme.IsaiXTypography
import com.isaix.core.designsystem.theme.NothingBlack
import com.isaix.core.designsystem.theme.NothingWhite

@Composable
fun NothingButton(
    text: String,
    onClick: () -> Unit,
    primary: Boolean = true
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (primary) NothingWhite else Color.Transparent,
            contentColor = if (primary) NothingBlack else NothingWhite
        ),
        shape = RoundedCornerShape(0.dp), // Brutalist sharp corners
        border = if (!primary) BorderStroke(1.dp, NothingWhite) else null,
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp)
    ) {
        Text(
            text = text.uppercase(),
            style = IsaiXTypography.labelLarge,
            fontFamily = IsaiXTypography.displayLarge.fontFamily // Use N-Dot font
        )
    }
}
