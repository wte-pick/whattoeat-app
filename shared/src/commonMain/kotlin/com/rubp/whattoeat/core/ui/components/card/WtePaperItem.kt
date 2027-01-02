package com.rubp.whattoeat.core.ui.components.card

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
import com.composables.icons.materialicons.filled.Home
import com.composables.icons.materialicons.filled.More
import com.rubp.whattoeat.core.theme.WhatToEatPreviewTheme

@Composable
fun WtePaperItem(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    leadingContent: (@Composable () -> Unit)? = null,
    trailingContent: (@Composable () -> Unit)? = null,
    onClick: (() -> Unit)? = null
) {
    val content: @Composable () -> Unit = {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.weight(1f, fill = false),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                leadingContent?.let { it() }

                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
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

            trailingContent?.let {
                Spacer(modifier = Modifier.width(12.dp))
                it()
            }
        }
    }

    if (onClick == null) {
        Surface(
            modifier = modifier.defaultMinSize(minHeight = 48.dp),
            shape = RoundedCornerShape(12.dp),
            color = Color.Transparent,
            content = content
        )
    } else {
        Surface(
            modifier = modifier.defaultMinSize(minHeight = 48.dp),
            shape = RoundedCornerShape(12.dp),
            color = Color.Transparent,
            onClick = onClick,
            content = content
        )
    }
}

@Preview
@Composable
private fun WtePaperItemPreview() {
    WhatToEatPreviewTheme{
        Surface {
            WtePaperCard(
                modifier = Modifier.padding(48.dp)
            ) {
                WtePaperItem(
                    title = "主标题",
                    subtitle = "这是一个副标题",
                    modifier = Modifier.fillMaxWidth(),
                    leadingContent = {
                        Icon(
                            imageVector = MaterialIcons.Filled.Home,
                            contentDescription = null
                        )
                    },
                    trailingContent = {
                        Icon(
                            imageVector = MaterialIcons.Filled.More,
                            contentDescription = null
                        )
                    }
                )
            }
        }
    }
}

@Preview
@Composable
private fun WtePaperItemClickedPreview() {
    WhatToEatPreviewTheme{
        Surface {
            WtePaperCard(
                modifier = Modifier.padding(48.dp)
            ) {
                WtePaperItem(
                    title = "主标题",
                    subtitle = "这是一个副标题",
                    modifier = Modifier.fillMaxWidth(),
                    leadingContent = {
                        Icon(
                            imageVector = MaterialIcons.Filled.Home,
                            contentDescription = null
                        )
                    },
                    trailingContent = {
                        Icon(
                            imageVector = MaterialIcons.Filled.More,
                            contentDescription = null
                        )
                    }
                ) {
                }
            }
        }
    }
}