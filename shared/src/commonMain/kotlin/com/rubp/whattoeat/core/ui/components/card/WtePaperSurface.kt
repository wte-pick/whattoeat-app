package com.rubp.whattoeat.core.ui.components.card

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rubp.whattoeat.core.theme.WteTheme

@Composable
fun WtePaperSurface(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val shape = RoundedCornerShape(20.dp)
    val colors = WteTheme.extendedColors

    Box(
        modifier = modifier,
        propagateMinConstraints = true
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .absoluteOffset(x = 4.dp, y = 4.dp)
                .background(color = colors.offsetShadow, shape = shape)
        )

        Surface(
            color = colors.paper,
            contentColor = MaterialTheme.colorScheme.onSurface,
            shape = shape,
            border = BorderStroke(1.dp, colors.paperBorder),
            content = content
        )
    }
}
