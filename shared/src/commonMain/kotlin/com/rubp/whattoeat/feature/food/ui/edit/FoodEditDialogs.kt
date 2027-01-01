package com.rubp.whattoeat.feature.food.ui.edit

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.composables.icons.materialicons.MaterialIcons
import com.composables.icons.materialicons.outlined.Help
import com.rubp.whattoeat.core.theme.WteTheme
import com.rubp.whattoeat.feature.food.data.entity.Food
import com.rubp.whattoeat.feature.food.data.entity.FoodTable
import com.rubp.whattoeat.core.ui.components.dialog.WteConfirmDialog
import com.rubp.whattoeat.core.ui.components.EditDialog

@Composable
fun FoodEditDialogHandler(
    dialogState: EditDialogState,
    tableName: String,
    currentTable: FoodTable?,
    onCreateTable: (String) -> Unit,
    onRenameTable: (String) -> Unit,
    onDeleteTable: () -> Unit,
    onDeleteFood: (Food) -> Unit,
    onDismiss: () -> Unit
) {
    val foodEditStrings = WteTheme.strings.food.edit

    when(dialogState){
        // 无对话框
        is EditDialogState.None -> return

        // 弹出创建新表格对话框
        is EditDialogState.CreateTable -> {
            EditDialog(
                title = foodEditStrings.createTable,
                labelText = foodEditStrings.createTableLabel,
                onConfirm = { name ->
                    onCreateTable(name)
                    onDismiss()
                },
                onDismiss = onDismiss
            )
        }

        // 弹出修改表格对话框
        is EditDialogState.RenameTable -> {
            EditDialog(
                title = foodEditStrings.renameTable,
                initialText = tableName,
                labelText = foodEditStrings.renameTableLabel,
                onConfirm = { newName ->
                    currentTable?.let { onRenameTable(newName) }
                    onDismiss()
                },
                onDismiss = onDismiss
            )
        }

        // 弹出删除表格对话框
        is EditDialogState.DeleteTable -> {
            WteConfirmDialog(
                title = foodEditStrings.deleteTable,
                message = foodEditStrings.deleteTableMessage,
                isDestructive = true,
                onConfirm = {
                    onDeleteTable()
                    onDismiss()
                },
                onDismiss = onDismiss
            )
        }

        is EditDialogState.DeleteFood -> {
            WteConfirmDialog(
                title = foodEditStrings.deleteFood,
                message = foodEditStrings.deleteFoodMessage,
                isDestructive = true,
                onConfirm = {
                    onDeleteFood(dialogState.food)
                    onDismiss()
                },
                onDismiss = onDismiss
            )
        }

        is EditDialogState.Help -> {
            Dialog(
                onDismissRequest = onDismiss
            ){
                Surface (
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    tonalElevation = 6.dp,
                    shadowElevation = 6.dp,
                    modifier = Modifier
                ){
                    Column(
                        modifier = Modifier
                            .padding(16.dp)
                            .verticalScroll(rememberScrollState()), // 如果内容多了，可以滚动
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ){
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 5.dp),
                            horizontalArrangement = Arrangement.spacedBy(3.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ){
                            Icon(
                                imageVector = MaterialIcons.Outlined.Help,
                                contentDescription = null
                            )
                            Text(foodEditStrings.help)
                        }
                        HorizontalDivider()
                        Text(
                            text = foodEditStrings.helpSelectionMessage,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = foodEditStrings.helpDeleteFoodMessage,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = foodEditStrings.helpImportAndExportTableMessage,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ){
                            TextButton(onClick = onDismiss){
                                Text(foodEditStrings.helpConfirm)
                            }
                        }
                    }

                }
            }

        }
    }
}