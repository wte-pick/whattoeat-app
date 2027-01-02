package com.rubp.whattoeat.feature.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rubp.whattoeat.app.ui.MainBottomBarSpacer
import com.rubp.whattoeat.core.ui.components.button.WtePrimaryButton
import com.rubp.whattoeat.core.ui.components.card.WtePaperCard
import com.rubp.whattoeat.core.ui.components.card.WtePaperItem
import com.rubp.whattoeat.core.ui.icons.WteNavigationArrow
import com.rubp.whattoeat.core.theme.WhatToEatPreviewTheme
import com.rubp.whattoeat.core.theme.WteTheme
import org.jetbrains.compose.resources.painterResource
import whattoeat.shared.generated.resources.Res
import whattoeat.shared.generated.resources.what_to_eat_wordmark


@Composable
fun HomeScreen(
    onNavigateToFoodChoose: () -> Unit,
    onNavigateToPracticalWebsite: () -> Unit,
    onNavigateToOther: () -> Unit
) {
    val uriHandler = LocalUriHandler.current

    Scaffold(
        bottomBar = { MainBottomBarSpacer() }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            HomeHeader()

            PrimaryActionCard(onClick = onNavigateToFoodChoose)

            SecondaryActionsCard(
                onNavigateToPracticalWebsite = onNavigateToPracticalWebsite,
                onOpenSpeedTest = { uriHandler.openUri("https://test.xidian.edu.cn") },
                onNavigateToOther = onNavigateToOther
            )
        }
    }
}

@Composable
private fun HomeHeader() {
    Image(
        modifier = Modifier
            .widthIn(max = 280.dp)
            .fillMaxWidth(),
        painter = painterResource(Res.drawable.what_to_eat_wordmark),
        contentDescription = "What To Eat",
        colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onBackground)
    )
}

/**
 * 首页主功能卡片。
 *
 * @param onClick 点击“开始抽取”时进入随机选餐页面。
 */
@Composable
private fun PrimaryActionCard(onClick: () -> Unit) {
    val homeStrings = WteTheme.strings.home

    WtePaperCard(
        modifier = Modifier
            .widthIn(max = 600.dp)
            .fillMaxWidth()
    ) {
        Text(
            text = homeStrings.foodChooseTitle,
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Text(
            text = homeStrings.foodChooseSubtitle,
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
        WtePrimaryButton(
            text = homeStrings.foodChooseButton,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            onClick = onClick
        )
    }
}

/**
 * 首页次级功能入口。
 *
 * @param onNavigateToPracticalWebsite 进入实用网站页面。
 * @param onOpenSpeedTest 打开校园网测速网站。
 * @param onNavigateToOther 进入其他功能页面。
 */
@Composable
private fun SecondaryActionsCard(
    onNavigateToPracticalWebsite: () -> Unit,
    onOpenSpeedTest: () -> Unit,
    onNavigateToOther: () -> Unit
) {
    val homeStrings = WteTheme.strings.home

    WtePaperCard(
        modifier = Modifier
            .widthIn(max = 600.dp)
            .fillMaxWidth()
    ) {
        WtePaperItem(
            title = homeStrings.practicalWebsitesTitle,
            subtitle = homeStrings.practicalWebsitesSubtitle,
            modifier = Modifier.fillMaxWidth(),
            trailingContent = { WteNavigationArrow() },
            onClick = onNavigateToPracticalWebsite
        )
        HorizontalDivider(color = WteTheme.extendedColors.paperInnerLine)
        WtePaperItem(
            title = homeStrings.speedTestTitle,
            subtitle = homeStrings.speedTestSubtitle,
            modifier = Modifier.fillMaxWidth(),
            trailingContent = { WteNavigationArrow() },
            onClick = onOpenSpeedTest
        )
        HorizontalDivider(color = WteTheme.extendedColors.paperInnerLine)
        WtePaperItem(
            title = homeStrings.otherTitle,
            subtitle = homeStrings.otherSubtitle,
            modifier = Modifier.fillMaxWidth(),
            trailingContent = { WteNavigationArrow() },
            onClick = onNavigateToOther
        )
    }
}

@Preview
@Composable
private fun HomeScreenPreview() {
    WhatToEatPreviewTheme {
        HomeScreen(
            onNavigateToFoodChoose = {},
            onNavigateToPracticalWebsite = {},
            onNavigateToOther = {}
        )
    }
}
