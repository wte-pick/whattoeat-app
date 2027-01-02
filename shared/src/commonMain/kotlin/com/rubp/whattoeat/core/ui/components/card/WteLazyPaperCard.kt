package com.rubp.whattoeat.core.ui.components.card

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composables.icons.materialicons.MaterialIcons
import com.composables.icons.materialicons.filled.Home
import com.rubp.whattoeat.core.theme.WhatToEatPreviewTheme
import com.rubp.whattoeat.core.ui.icons.WteNavigationArrow

/**
 * 可滚动的纸感卡片容器：`LazyColumn` 与 `16.dp` 内边距
 */
@Composable
fun WteLazyPaperCard(
    modifier: Modifier = Modifier,
    verticalArrangement: Arrangement.Vertical = Arrangement.spacedBy(8.dp),
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    content: LazyListScope.() -> Unit
) {
    WtePaperSurface(
        modifier = modifier
    ) {
        LazyColumn(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = verticalArrangement,
            horizontalAlignment = horizontalAlignment,
            content = content
        )
    }
}

@Preview
@Composable
private fun WteLazyPaperCardPreview(){
    WhatToEatPreviewTheme{
        Surface {
            WteLazyPaperCard(
                modifier = Modifier.padding(48.dp)
            ) {
                items(3) { index ->
                    WtePaperItem(
                        title = "主标题 ${index + 1}",
                        subtitle = "这是一个副标题",
                        modifier = Modifier.fillMaxWidth(),
                        leadingContent = {
                            Icon(
                                imageVector = MaterialIcons.Filled.Home,
                                contentDescription = null
                            )
                        },
                        trailingContent = { WteNavigationArrow() }
                    )
                }
            }
        }
    }
}
