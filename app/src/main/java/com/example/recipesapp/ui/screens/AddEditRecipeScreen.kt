package com.example.recipesapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.recipesapp.data.RecipeDifficulty
import com.example.recipesapp.ui.viewmodel.AddEditRecipeUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditRecipeScreen(
    uiState: AddEditRecipeUiState,
    onTitleChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onIngredientsChange: (String) -> Unit,
    onInstructionsChange: (String) -> Unit,
    onCookingTimeChange: (String) -> Unit,
    onIncrementTime: () -> Unit,
    onDecrementTime: () -> Unit,
    onDifficultyChange: (RecipeDifficulty) -> Unit,
    onIconChange: (String) -> Unit,
    onSaveClick: () -> Unit,
    onCancelClick: () -> Unit
) {
    val brandColor = Color(0xFFE64A19)
    val iconsList = listOf("🍟", "🍣", "🥙", "🌭", "🍔", "🍳", "🥟", "🍮", "🍩", "🍪", "🥐", "🍕", "🍰", "🥩", "🥗", "🍝")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text(
                            text = if (uiState.isEditMode) "Редагувати рецепт" else "Новий рецепт",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = brandColor)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color(0xFFF5F5F5))
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = uiState.title,
                onValueChange = onTitleChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Назва рецепту *") },
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = brandColor)
            )

            OutlinedTextField(
                value = uiState.description,
                onValueChange = onDescriptionChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Короткий опис (категорія)") },
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = brandColor)
            )

            OutlinedTextField(
                value = uiState.ingredients,
                onValueChange = onIngredientsChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Інгредієнти *") },
                minLines = 3,
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = brandColor)
            )

            OutlinedTextField(
                value = uiState.instructions,
                onValueChange = onInstructionsChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Інструкції *") },
                minLines = 4,
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = brandColor)
            )

            OutlinedTextField(
                value = uiState.cookingTime,
                onValueChange = onCookingTimeChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Час приготування (хв) *") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = brandColor),
                trailingIcon = {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.KeyboardArrowUp,
                            contentDescription = "Збільшити",
                            modifier = Modifier
                                .size(24.dp)
                                .clickable { onIncrementTime() },
                            tint = Color.Gray
                        )
                        Icon(
                            imageVector = Icons.Default.KeyboardArrowDown,
                            contentDescription = "Зменшити",
                            modifier = Modifier
                                .size(24.dp)
                                .clickable { onDecrementTime() },
                            tint = Color.Gray
                        )
                    }
                }
            )

            Text("Складність приготування:", fontWeight = FontWeight.Bold)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                RecipeDifficulty.values().forEach { level ->
                    FilterChip(
                        selected = uiState.difficulty == level,
                        onClick = { onDifficultyChange(level) },
                        label = { Text(level.name) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Text("Оберіть іконку *:", fontWeight = FontWeight.Bold)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(iconsList) { icon ->
                    FilterChip(
                        selected = uiState.icon == icon,
                        onClick = { onIconChange(icon) },
                        label = { Text(icon, fontSize = 24.sp) }
                    )
                }
            }

            Text("* - обов'язкові поля", color = Color.Gray, fontSize = 12.sp)

            Spacer(modifier = Modifier.height(8.dp))

            val isTimeValid = (uiState.cookingTime.toIntOrNull() ?: 0) > 0
            val isIconSelected = uiState.icon.isNotBlank()

            val isFormValid = uiState.title.isNotBlank() &&
                    uiState.ingredients.isNotBlank() &&
                    uiState.instructions.isNotBlank() &&
                    isTimeValid &&
                    isIconSelected

            Button(
                onClick = onSaveClick,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = brandColor,
                    contentColor = Color.White,
                    disabledContainerColor = Color(0xFFEEEEEE),
                    disabledContentColor = Color.LightGray
                ),
                enabled = isFormValid
            ) {
                Text("Зберегти", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }

            OutlinedButton(
                onClick = onCancelClick,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Black)
            ) {
                Text("Скасувати", fontSize = 16.sp)
            }
        }
    }
}