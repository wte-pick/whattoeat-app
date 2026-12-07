package com.rubp.whattoeat.feature.food.ui.edit

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.rubp.whattoeat.app.logging.DeduplicatingExceptionLogRecorder
import com.rubp.whattoeat.core.theme.WhatToEatPreviewTheme
import com.rubp.whattoeat.core.ui.async.UiTaskRunner
import com.rubp.whattoeat.core.ui.clipboard.getPlainText
import com.rubp.whattoeat.core.ui.clipboard.setPlainText
import com.rubp.whattoeat.core.ui.components.WteTopBar
import com.rubp.whattoeat.core.ui.components.button.MenuButton
import com.rubp.whattoeat.core.ui.components.button.WtePrimaryButton
import com.rubp.whattoeat.core.ui.components.button.WteSecondaryButton
import com.rubp.whattoeat.core.ui.components.state.WteErrorPanel
import com.rubp.whattoeat.core.ui.feedback.LocalUiFeedback
import com.rubp.whattoeat.feature.food.data.entity.Food
import com.rubp.whattoeat.feature.food.data.entity.FoodTable
import com.rubp.whattoeat.feature.food.domain.exception.NoClipboardTableDataException
import com.rubp.whattoeat.feature.food.model.FoodDataState
import com.rubp.whattoeat.feature.food.model.FoodSelectionState
import com.rubp.whattoeat.feature.food.viewmodel.FoodViewModel
import org.jetbrains.compose.resources.stringResource
import whattoeat.shared.generated.resources.Res
import whattoeat.shared.generated.resources.common_save
import whattoeat.shared.generated.resources.common_error
import whattoeat.shared.generated.resources.food_edit_add_dish
import whattoeat.shared.generated.resources.food_edit_delete_table
import whattoeat.shared.generated.resources.food_edit_export_table
import whattoeat.shared.generated.resources.food_edit_help
import whattoeat.shared.generated.resources.food_edit_import_table
import whattoeat.shared.generated.resources.food_edit_new_table
import whattoeat.shared.generated.resources.food_edit_rename_table
import whattoeat.shared.generated.resources.food_edit_title
import whattoeat.shared.generated.resources.food_edit_msg_imported
import whattoeat.shared.generated.resources.food_edit_msg_exported
import whattoeat.shared.generated.resources.food_edit_msg_table_deleted
import whattoeat.shared.generated.resources.common_delete
import whattoeat.shared.generated.resources.food_error_clipboard_empty
@Composable
fun FoodEditScreen(
    foodViewModel: FoodViewModel,
    recorder: DeduplicatingExceptionLogRecorder,
    modifier: Modifier = Modifier,
    onReturnToFoodChoose: () -> Unit
) {
    val importedMessage = stringResource(
        Res.string.food_edit_msg_imported
    )
    val exportedMessage = stringResource(
        Res.string.food_edit_msg_exported
    )
    val tableDeletedMessage = stringResource(
        Res.string.food_edit_msg_table_deleted
    )
    val foodDeletedMessage = stringResource(
        Res.string.common_delete
    )
    val state by foodViewModel.foodDataStateFlow.collectAsState()
    val feedback = LocalUiFeedback.current
    val scope = rememberCoroutineScope()
    val runner = remember(scope, feedback, recorder) {
        UiTaskRunner(
            scope = scope,
            tag = "FoodEditScreen",
            recorder = recorder,
            onMessage = feedback::showMessage,
            onError = feedback::showError
        )
    }
    val clipboard = LocalClipboard.current
    val clipboardEmptyMessage = stringResource(
        Res.string.food_error_clipboard_empty
    )
    FoodEditContent(
        modifier = modifier,
        state = state,
        retry = foodViewModel::retry,
        onReturnToFoodChoose = onReturnToFoodChoose,
        onTableSelected = foodViewModel::switchTable,
        onRenameTable = { newName -> foodViewModel.renameTable(newName) },
        onDeleteTable = {
            foodViewModel.deleteTable(tableDeletedMessage)
        },
        onCreateTable = foodViewModel::createTable,
        onImportTable = {
            runner.launch(
                errorLogMessage = "Failed to read food table data from clipboard"
            ) {
                val input = clipboard.getPlainText()
                    ?: throw NoClipboardTableDataException(
                        clipboardEmptyMessage
                    )
                foodViewModel.importTable(
                    json = input,
                    successMessage = importedMessage
                )

            }
        },
        onExportTable = {
            foodViewModel.exportTable(
                successMessage = exportedMessage,
                onExport = { json ->
                    clipboard.setPlainText(json)
                }
            )
        },
        onAddFood = {
            foodViewModel.insertFood(Food(name = "", weight = 1, marked = true))
        },
        onDeleteFood = {
            foodViewModel.deleteFoodById(
                id = it.id,
                successMessage = foodDeletedMessage
            )
        },
        onClickStar = { food -> foodViewModel.updateMarked(food.id, !food.marked) },
        onInputName = { food, name -> foodViewModel.updateName(food.id, name) },
        onInputWeight = { food, weight -> foodViewModel.updateWeight(food.id, weight) }
    )
}

@Composable
private fun FoodEditContent(
    modifier: Modifier = Modifier,
    state: FoodDataState,
    retry: () -> Unit,
    onReturnToFoodChoose: () -> Unit,
    onTableSelected: (Long) -> Unit,
    onRenameTable: (String) -> Unit,
    onDeleteTable: () -> Unit,
    onCreateTable: (String) -> Unit,
    onImportTable: () -> Unit,
    onExportTable: () -> Unit,
    onAddFood: () -> Unit,
    onDeleteFood: (Food) -> Unit,
    onClickStar: (Food) -> Unit,
    onInputName: (Food, String) -> Unit,
    onInputWeight: (Food, Int) -> Unit
) {
    val tables = when (state) {
        is FoodDataState.Selected -> state.tables
        is FoodDataState.NoTableSelected -> state.tables
        is FoodDataState.Loading -> emptyList()
        is FoodDataState.Error -> emptyList()
    }
    val selected = state as? FoodDataState.Selected
    val currentTable = selected?.currentTable
    val foods = selected?.foods ?: emptyList()
    val isError = state is FoodDataState.Error
    var editDialogState: EditDialogState by remember(isError) { mutableStateOf(EditDialogState.None) }
    val tableName = currentTable?.name ?: ""

    Scaffold(
        modifier = modifier,
        topBar = {
            WteTopBar(onReturnToFoodChoose, stringResource(Res. string.food_edit_title)){ closeMenu ->
                if (!isError) {
                    MenuButton(stringResource(Res.string.food_edit_new_table)){ closeMenu(); editDialogState = EditDialogState.CreateTable }
                    HorizontalDivider(thickness = Dp.Hairline)
                    MenuButton(stringResource(Res.string.food_edit_rename_table)){ closeMenu(); editDialogState = EditDialogState.RenameTable }
                    HorizontalDivider(thickness = Dp.Hairline)
                    MenuButton(stringResource(Res.string.food_edit_delete_table)){ closeMenu(); editDialogState = EditDialogState.DeleteTable }
                    HorizontalDivider(thickness = Dp.Hairline)
                    MenuButton(stringResource(Res.string.food_edit_import_table)){ closeMenu(); onImportTable() }
                    HorizontalDivider(thickness = Dp.Hairline)
                    MenuButton(stringResource(Res.string.food_edit_export_table)){ closeMenu(); onExportTable() }
                    HorizontalDivider(thickness = Dp.Hairline)
                }
                MenuButton(stringResource(Res.string.food_edit_help)){ closeMenu(); editDialogState = EditDialogState.Help }
            }
        },
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (isError) {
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
                    .padding(horizontal = 32.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {

                // 表格标题
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(72.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Text(
                        text = tableName,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                // 滚动标题栏（切换表格）
                ScrollableTableTitleRow(
                    modifier = Modifier.fillMaxWidth(),
                    selectedTableId = currentTable?.id,
                    tables = tables,
                    onTableSelected = onTableSelected,
                    onAddTable = { editDialogState = EditDialogState.CreateTable } // 拉出创建对话框
                )

                // 编辑表
                FoodEditTable(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    foods = foods,
                    onClickStar = onClickStar,
                    onInputName = onInputName,
                    onInputWeight = onInputWeight,
                    onClickDelFood = { editDialogState = EditDialogState.DeleteFood(it) },
                )

                // 底部按钮
                Row(
                    modifier = Modifier.padding(top = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(20.dp),
                ){
                    WtePrimaryButton(
                        text = stringResource(Res.string.food_edit_add_dish),
                        modifier = Modifier
                            .weight(2f)
                            .height(48.dp)
                    ) { onAddFood() }
                    WteSecondaryButton(
                        text = stringResource(Res.string.common_save),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                    ) {}
                }
            }
        }
    }

    FoodEditDialogHandler(
        dialogState = editDialogState,
        tableName = tableName,
        currentTable = currentTable,
        onCreateTable = onCreateTable,
        onRenameTable = onRenameTable,
        onDeleteTable = onDeleteTable,
        onDeleteFood = onDeleteFood,
        onDismiss = { editDialogState = EditDialogState.None }
    )
}

@Preview
@Composable
private fun FoodEditContentPreview() {
    WhatToEatPreviewTheme {
        FoodEditContent(
            state = FoodDataState.Selected(
                tables = listOf(
                    FoodTable(1L, "早餐", 0L),
                    FoodTable(2L, "午餐", 1L)
                ),
                currentTable = FoodTable(1L, "早餐", 0L),
                foods = listOf(
                    Food(id = 1L, name = "小笼包", weight = 1, marked = true),
                    Food(id = 2L, name = "豆浆", weight = 1, marked = true),
                    Food(id = 3L, name = "炒饭", weight = 1, marked = false)
                ),
                selectionState = FoodSelectionState.Idle
            ),
            retry = {},
            onReturnToFoodChoose = {},
            onTableSelected = {},
            onRenameTable = { _ -> },
            onDeleteTable = {},
            onCreateTable = {},
            onImportTable = {},
            onExportTable = {},
            onAddFood = {},
            onDeleteFood = {},
            onClickStar = {},
            onInputName = { _, _ -> },
            onInputWeight = { _, _ -> }
        )
    }
}

@Preview
@Composable
private fun FoodEditContentErrorPreview() {
    WhatToEatPreviewTheme {
        FoodEditContent(
            state = FoodDataState.Error(Exception()),
            retry = {},
            onReturnToFoodChoose = {},
            onTableSelected = {},
            onRenameTable = { _ -> },
            onDeleteTable = {},
            onCreateTable = {},
            onImportTable = {},
            onExportTable = {},
            onAddFood = {},
            onDeleteFood = {},
            onClickStar = {},
            onInputName = { _, _ -> },
            onInputWeight = { _, _ -> }
        )
    }
}
