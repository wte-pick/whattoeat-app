package com.rubp.whattoeat.core.ui.icons

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.composables.icons.materialicons.MaterialIcons
import com.composables.icons.materialicons.filled.Arrow_forward

/** 跳转图标 */
@Composable
internal fun WteNavigationArrow(modifier: Modifier = Modifier) {
    Icon(
        imageVector = MaterialIcons.Filled.Arrow_forward,
        contentDescription = null,
        modifier = modifier.size(24.dp)
    )
}
