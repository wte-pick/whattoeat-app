package com.rubp.whattoeat.core.ui.components.button

import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.rubp.whattoeat.core.theme.WhatToEatPreviewTheme

@Composable
fun WteMenuButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    DropdownMenuItem(
        modifier = modifier,
        text = {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge
            )
        },
        onClick = onClick
    )
}

@Preview(name = "Menu button - Light")
@Composable
private fun WteMenuButtonLightPreview() {
    WhatToEatPreviewTheme {
        Surface {
            WteMenuButton(text = "新建表格", onClick = {})
        }
    }
}

@Preview(name = "Menu button - Dark")
@Composable
private fun WteMenuButtonDarkPreview() {
    WhatToEatPreviewTheme(darkTheme = true) {
        Surface {
            WteMenuButton(text = "新建表格", onClick = {})
        }
    }
}
