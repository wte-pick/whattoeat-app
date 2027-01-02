package com.rubp.whattoeat.core.ui.components.card

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composables.icons.materialicons.MaterialIcons
import com.composables.icons.materialicons.filled.Home
import com.composables.icons.materialicons.filled.More
import com.rubp.whattoeat.core.theme.WhatToEatPreviewTheme

/**
 * 纸感卡片容器：`Column` 纵向布局与 `16.dp` 内边距
 */
@Composable
fun WtePaperCard(
    modifier: Modifier = Modifier,
    verticalArrangement: Arrangement.Vertical = Arrangement.spacedBy(8.dp),
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    content: @Composable ColumnScope.() -> Unit
) {
    WtePaperSurface(modifier = modifier) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = verticalArrangement,
            horizontalAlignment = horizontalAlignment,
            content = content
        )
    }
}

@Preview
@Composable
private fun WtePaperCardPreview(){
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
