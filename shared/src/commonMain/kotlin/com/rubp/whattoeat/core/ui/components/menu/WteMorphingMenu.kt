package com.rubp.whattoeat.core.ui.components.menu

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.offset
import androidx.compose.ui.util.lerp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import com.composables.icons.materialicons.MaterialIcons
import com.composables.icons.materialicons.filled.Unfold_more
import com.rubp.whattoeat.core.theme.WhatToEatPreviewTheme
import com.rubp.whattoeat.core.theme.WteTheme
import com.rubp.whattoeat.core.ui.components.card.WtePaperCard
import com.rubp.whattoeat.core.ui.components.card.WtePaperItem
import com.rubp.whattoeat.core.ui.components.card.WtePaperSurface

private const val ANIMATION_DURATION_MILLIS = 400f
private const val WIDTH_START = 100f / ANIMATION_DURATION_MILLIS
private const val WIDTH_END = 200f / ANIMATION_DURATION_MILLIS
private const val HEIGHT_START = WIDTH_END
private const val HEIGHT_END = 375f / ANIMATION_DURATION_MILLIS
private const val SURFACE_ALPHA_START = 0f
private const val SURFACE_ALPHA_END = 200f / ANIMATION_DURATION_MILLIS
private const val MENU_ALPHA_START = 300f / ANIMATION_DURATION_MILLIS
private const val MENU_ALPHA_END = 1f

/**
 * 从锚点右上角形变展开的纸张风格 [WtePaperSurface] 弹出菜单，调用方控制展开与关闭状态。
 *
 * @param expanded 菜单是否展开。
 * @param onExpandedChange 展开状态变更回调，点击菜单外部或按返回键时会触发关闭请求。
 * @param modifier 锚点容器的布局与尺寸修饰。
 * @param verticalArrangement [menu] 菜单的垂直排列
 * @param horizontalAlignment [menu] 菜单的水平对齐
 * @param anchor 菜单锚点内容，默认显示上下双箭头。但并不具备可点击功能，交互需要由调用方自行控制。
 * @param menu 纵向布局菜单列表内容
 */
@Composable
fun WteMorphingMenu(
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    verticalArrangement: Arrangement.Vertical = Arrangement.spacedBy(4.dp), // 或 Arrangement.Top
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    anchor: @Composable () -> Unit = {
        Icon(
            imageVector = MaterialIcons.Filled.Unfold_more,
            contentDescription = WteTheme.strings.core.menu
        )
    },
    menu: @Composable ColumnScope.() -> Unit
) {
    var anchorSize by remember { mutableStateOf(IntSize.Zero) }

    var isPopupVisible by remember { mutableStateOf(false) }
    val progress = remember { Animatable(0f) }

    LaunchedEffect(expanded) {
        if (expanded) {
            isPopupVisible = true
        }

        val target = if (expanded) 1f else 0f
        progress.animateTo(
            targetValue = target,
            animationSpec = tween(durationMillis = ANIMATION_DURATION_MILLIS.toInt(), easing = LinearEasing)
        )

        if (!expanded) {
            isPopupVisible = false
        }
    }

    Box(
        modifier = modifier.onSizeChanged { anchorSize = it },
        propagateMinConstraints = true
    ) {
        anchor()

        if (isPopupVisible) {
            val opticalCompensation = 2.dp
            val padding = opticalCompensation + WtePaperSurface.shadowOffset
            val paddingPx = with(LocalDensity.current) {
                padding.roundToPx()
            }
            val surfaceShadowOffsetPx = with(LocalDensity.current) {
                WtePaperSurface.shadowOffset.roundToPx()
            }
            Popup(
                alignment = Alignment.TopEnd,
                offset = IntOffset(paddingPx, -paddingPx),
                onDismissRequest = { onExpandedChange(false) },
                properties = PopupProperties(focusable = true) // 返回键关闭 menu
            ) {
                Layout(
                    content = {
                        WtePaperSurface {
                        }
                        Column(
                            modifier = Modifier
                                .padding(8.dp)
                                .width(IntrinsicSize.Max)
                                .verticalScroll(rememberScrollState()),
                            content = menu
                        )
                    }
                ) { measurables, constraints ->
                    val (surfaceMeasurable, menuMeasurable) = measurables
                    val menuPlaceable = menuMeasurable.measure(
                        constraints.offset( // 需要为 surface 的阴影预留
                            horizontal = -2 * surfaceShadowOffsetPx,
                            vertical = -2 * surfaceShadowOffsetPx
                        )
                    )
                    val menuWidth = menuPlaceable.width
                    val menuHeight = menuPlaceable.height
                    val surfaceWidth = menuWidth + 2 * surfaceShadowOffsetPx
                    val surfaceHeight = menuHeight + 2 * surfaceShadowOffsetPx

                    val p = progress.value
                    val widthProgress = FastOutSlowInEasing.transform(segmentProgress(WIDTH_START, WIDTH_END, p))
                    val heightProgress = FastOutSlowInEasing.transform(segmentProgress(HEIGHT_START, HEIGHT_END, p))
                    val surfaceAlphaProgress = FastOutSlowInEasing.transform(segmentProgress(SURFACE_ALPHA_START, SURFACE_ALPHA_END, p))
                    val menuAlphaProgress = FastOutSlowInEasing.transform(segmentProgress(MENU_ALPHA_START, MENU_ALPHA_END, p))

                    val nowSurfaceWidth = lerp(anchorSize.width + 2 * paddingPx, surfaceWidth, widthProgress)
                    val nowSurfaceHeight = lerp(anchorSize.height + 2 * paddingPx, surfaceHeight, heightProgress)
                    val surfacePlaceable = surfaceMeasurable.measure(Constraints.fixed(nowSurfaceWidth, nowSurfaceHeight))

                    layout(surfaceWidth, surfaceHeight) {
                        surfacePlaceable.placeRelativeWithLayer(surfaceWidth - nowSurfaceWidth, 0) { // surfaceWidth 就是 popup 的 width
                            alpha = surfaceAlphaProgress
                        }
                        if (menuAlphaProgress > 0f) {
                            menuPlaceable.placeRelativeWithLayer(surfaceWidth - nowSurfaceWidth + surfaceShadowOffsetPx, surfaceShadowOffsetPx) {
                                alpha = menuAlphaProgress
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun segmentProgress(start: Float, end: Float, now: Float): Float =
    ((now - start) / (end - start)).coerceIn(0f, 1f)

@Preview
@Composable
private fun WteMorphingMenuPreview() {
    WhatToEatPreviewTheme {
        Surface {
            WtePaperCard(
                modifier = Modifier.padding(48.dp)
            ) {
                var expanded by remember { mutableStateOf(false) }
                WtePaperItem(
                    title = "一个菜单",
                    trailingContent = {
                        WteMorphingMenu(
                            expanded = expanded,
                            onExpandedChange = { expanded = it }
                        ) {
                            WtePaperItem(title = "简体中文")
                            WtePaperItem(title = "英文")
                        }
                    }
                ) {
                    expanded = true
                }
            }
        }
    }
}
