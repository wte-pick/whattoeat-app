package com.rubp.whattoeat.feature.food.ui.choose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composables.icons.materialicons.MaterialIcons
import com.composables.icons.materialicons.filled.Block
import com.composables.icons.materialicons.filled.Clear
import com.composables.icons.materialicons.filled.Clear_all
import com.composables.icons.materialicons.filled.Edit
import com.rubp.whattoeat.core.ui.components.WteTopBar
import com.rubp.whattoeat.core.ui.components.button.CardButton
import com.rubp.whattoeat.core.ui.components.button.WteCircleIconButton
import com.rubp.whattoeat.core.ui.components.button.WtePrimaryButton
import com.rubp.whattoeat.core.ui.components.card.WtePaperCard
import com.rubp.whattoeat.core.theme.WhatToEatPreviewTheme
import com.rubp.whattoeat.core.ui.components.state.WteErrorPanel
import com.rubp.whattoeat.feature.food.data.entity.Food
import com.rubp.whattoeat.feature.food.data.entity.FoodTable
import com.rubp.whattoeat.feature.food.model.FoodDataState
import com.rubp.whattoeat.feature.food.model.FoodSelectionState
import com.rubp.whattoeat.feature.food.viewmodel.FoodViewModel
import org.jetbrains.compose.resources.stringResource
import whattoeat.shared.generated.resources.Res
import whattoeat.shared.generated.resources.common_error
import whattoeat.shared.generated.resources.eat_clear
import whattoeat.shared.generated.resources.eat_edit
import whattoeat.shared.generated.resources.eat_empty
import whattoeat.shared.generated.resources.eat_ignore
import whattoeat.shared.generated.resources.eat_placeholder
import whattoeat.shared.generated.resources.eat_query
import whattoeat.shared.generated.resources.eat_restore_all
import whattoeat.shared.generated.resources.eat_title
import whattoeat.shared.generated.resources.eat_loading
import whattoeat.shared.generated.resources.eat_load_error
import whattoeat.shared.generated.resources.eat_no_table
import whattoeat.shared.generated.resources.eat_msg_ignored
import whattoeat.shared.generated.resources.eat_msg_restored
import whattoeat.shared.generated.resources.eat_msg_cleared

@Composable
fun FoodChooseScreen(
    foodViewModel: FoodViewModel,
    onNavigateToFoodEdit: () -> Unit,
    onReturnToHome: () -> Unit
) {
    val clearedMessage = stringResource(
        Res.string.eat_msg_cleared
    )
    val ignoredMessage = stringResource(
        Res.string.eat_msg_ignored
    )
    val restoredMessage = stringResource(
        Res.string.eat_msg_restored
    )
    val state by foodViewModel.foodDataStateFlow.collectAsState()

    FoodChooseContent(
        state = state,
        retry = foodViewModel::retry,
        onNavigateToFoodEdit = onNavigateToFoodEdit,
        onReturnToHome = onReturnToHome,
        onTableSelected = { foodViewModel.switchTable(it) },
        onClickRandomFood = { foodViewModel.chosenRandomFood() },
        onClickClear = {
            foodViewModel.clearSelection(clearedMessage)
        },
        onClickIgnore = {
            foodViewModel.ignoreChosenFood(ignoredMessage)
        },
        onClickClearIgnore = {
            foodViewModel.recoverAll(restoredMessage)
        }
    )
}

@Composable
private fun FoodChooseContent(
    state: FoodDataState,
    retry: () -> Unit,
    onNavigateToFoodEdit: () -> Unit,
    onReturnToHome: () -> Unit,
    onTableSelected: (Long) -> Unit,
    onClickRandomFood: () -> Unit,
    onClickClear: () -> Unit,
    onClickIgnore: () -> Unit,
    onClickClearIgnore: () -> Unit
) {
    Scaffold(
        topBar = { WteTopBar(onReturnToHome, stringResource(Res.string.eat_title)) },
    ) { paddingValues ->

        val tables = when (state) {
            is FoodDataState.Selected -> state.tables
            is FoodDataState.NoTableSelected -> state.tables
            is FoodDataState.Loading -> emptyList()
            is FoodDataState.Error -> emptyList()
        }
        val currentTable = (state as? FoodDataState.Selected)?.currentTable
        val resultMessage: String = when (state) {
            FoodDataState.Loading -> stringResource(Res.string.eat_loading)
            is FoodDataState.Error -> stringResource(Res.string.eat_load_error)
            is FoodDataState.NoTableSelected -> stringResource(Res.string.eat_no_table)
            is FoodDataState.Selected -> when (val selectionState = state.selectionState) {
                is FoodSelectionState.Chosen -> selectionState.food.name
                FoodSelectionState.NoAvailableFood -> stringResource(Res.string.eat_empty)
                FoodSelectionState.Idle -> stringResource(Res.string.eat_placeholder)
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (state is FoodDataState.Error) {
                WteErrorPanel(
                    message = stringResource(Res.string.common_error),
                    modifier = Modifier.align(Alignment.Center),
                    retry = retry
                )
                return@Box
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(state = rememberScrollState())
                    .padding(top = 70.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(50.dp)
            ) {
                WtePaperCard(
                    modifier = Modifier
                        .width(250.dp)
                        .heightIn(min = 70.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = resultMessage,
                        modifier = Modifier.fillMaxWidth(),
                        style = MaterialTheme.typography.titleLarge,
                        textAlign = TextAlign.Center
                    )
                }

                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    val width = 150.dp
                    val height = 55.dp
                    val modifier = Modifier
                        .width(width)
                        .height(height)

                    WtePrimaryButton(
                        text = stringResource(Res.string.eat_query),
                        modifier = modifier,
                        onClick = onClickRandomFood
                    )
                    CardButton(
                        text = stringResource(Res.string.eat_clear),
                        modifier = modifier,
                        icon = {
                            Icon(
                                imageVector = MaterialIcons.Filled.Clear,
                                contentDescription = stringResource(Res.string.eat_clear)
                            )
                        }
                    ) { onClickClear() }
                    CardButton(
                        text = stringResource(Res.string.eat_ignore),
                        modifier = modifier,
                        icon = {
                            Icon(
                                imageVector = MaterialIcons.Filled.Block,
                                contentDescription = stringResource(Res.string.eat_ignore)
                            )
                        }
                    ) { onClickIgnore() }
                    CardButton(
                        text = stringResource(Res.string.eat_restore_all),
                        modifier = modifier,
                        icon = {
                            Icon(
                                imageVector = MaterialIcons.Filled.Clear_all,
                                contentDescription = stringResource(Res.string.eat_restore_all)
                            )
                        }
                    ) { onClickClearIgnore() }
                }
            }

            // 书签侧栏（右侧）
            BookmarkSidebar(
                tables = tables,
                currentTable = currentTable,
                onTableSelected = onTableSelected,
                modifier = Modifier.align(Alignment.CenterEnd)
            )

            // 编辑按钮
            WteCircleIconButton(
                onClick = onNavigateToFoodEdit,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 16.dp, end = 16.dp)
            ) {
                Icon(
                    imageVector = MaterialIcons.Filled.Edit,
                    contentDescription = stringResource(Res.string.eat_edit)
                )
            }
        }
    }
}

@Preview
@Composable
private fun FoodChooseContentPreview() {
    WhatToEatPreviewTheme {
        FoodChooseContent(
            state = FoodDataState.Selected(
                tables = listOf(
                    FoodTable(1L, "默认", 0),
                    FoodTable(2L, "午餐", 1),
                    FoodTable(3L, "晚餐", 2)
                ),
                currentTable = FoodTable(1L, "默认", 0),
                foods = emptyList(),
                selectionState = FoodSelectionState.Chosen(
                    Food(name = "食物名称", weight = 1, marked = true)
                )
            ),
            retry = {},
            onNavigateToFoodEdit = {},
            onReturnToHome = {},
            onTableSelected = {},
            onClickRandomFood = {},
            onClickClear = {},
            onClickIgnore = {},
            onClickClearIgnore = {}
        )
    }
}

@Preview
@Composable
private fun FoodChooseContentErrorPreview() {
    WhatToEatPreviewTheme {
        FoodChooseContent(
            state = FoodDataState.Error(Exception()),
            retry = {},
            onNavigateToFoodEdit = {},
            onReturnToHome = {},
            onTableSelected = {},
            onClickRandomFood = {},
            onClickClear = {},
            onClickIgnore = {},
            onClickClearIgnore = {}
        )
    }
}