package com.rubp.whattoeat.core.ui.components.button

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composables.icons.materialicons.MaterialIcons
import com.composables.icons.materialicons.filled.Arrow_forward
import com.composables.icons.materialicons.filled.Clear
import com.composables.icons.materialicons.filled.Description
import com.rubp.whattoeat.core.theme.WhatToEatPreviewTheme

@Composable
fun WteCardButton(
    text: String,
    modifier: Modifier = Modifier,
    icon: (@Composable () -> Unit)? = null,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = modifier.defaultMinSize(minWidth = 48.dp, minHeight = 48.dp),
        shape = RoundedCornerShape(12.dp),
        color = Color.Transparent
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            icon?.invoke()
            Text(
                text = text,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Composable
fun WteCardButton(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    icon: (@Composable () -> Unit)? = null,
    isNavigable: Boolean = true,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = modifier.defaultMinSize(minWidth = 48.dp, minHeight = 48.dp),
        shape = RoundedCornerShape(12.dp),
        color = Color.Transparent
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.weight(1f, fill = false),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                icon?.invoke()

                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium
                    )
                    subtitle?.let {
                        Text(
                            text = it,
                            style = MaterialTheme.typography.titleSmall
                        )
                    }
                }
            }

            if (isNavigable) {
                Icon(
                    imageVector = MaterialIcons.Filled.Arrow_forward,
                    contentDescription = null,
                    modifier = Modifier
                        .padding(start = 12.dp)
                        .size(24.dp)
                )
            }
        }
    }
}

@Preview(name = "Card button - Light")
@Composable
private fun WteCardButtonLightPreview() {
    WteCardButtonPreview(darkTheme = false)
}

@Preview(name = "Card button - Dark")
@Composable
private fun WteCardButtonDarkPreview() {
    WteCardButtonPreview(darkTheme = true)
}

@Composable
private fun WteCardButtonPreview(darkTheme: Boolean) {
    WhatToEatPreviewTheme(darkTheme = darkTheme) {
        Surface(color = MaterialTheme.colorScheme.surface) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                WteCardButton(
                    text = "清除",
                    icon = {
                        Icon(
                            imageVector = MaterialIcons.Filled.Clear,
                            contentDescription = null
                        )
                    },
                    onClick = {}
                )
                WteCardButton(
                    title = "查看日志",
                    subtitle = "查看本机保存的错误日志",
                    modifier = Modifier.fillMaxWidth(),
                    icon = {
                        Icon(
                            imageVector = MaterialIcons.Filled.Description,
                            contentDescription = null,
                            modifier = Modifier.size(36.dp)
                        )
                    },
                    onClick = {}
                )
            }
        }
    }
}
