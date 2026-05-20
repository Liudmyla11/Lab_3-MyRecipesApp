package com.example.recipesapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.BorderStroke
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.recipesapp.data.RecipeDifficulty
import com.example.recipesapp.data.toDisplayName
import com.example.recipesapp.ui.viewmodel.RecipeDetailsUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeDetailsScreen(
    uiState: RecipeDetailsUiState,
    onBackClick: () -> Unit,
    onEditClick: (Int) -> Unit,
    onDeleteClick: (Int) -> Unit
) {
    val brandColor = Color(0xFFE64A19)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Деталі рецепту", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Назад", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = brandColor)
            )
        }
    ) { paddingValues ->
        val recipe = uiState.recipe

        if (recipe == null) {
            Box(modifier = Modifier.fillMaxSize().padding(paddingValues), contentAlignment = Alignment.Center) {
                Text("Рецепт не знайдено")
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(Color(0xFFF5F5F5))
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = recipe.icon, fontSize = 50.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(recipe.title, fontWeight = FontWeight.Bold, fontSize = 22.sp)
                        Text(recipe.description, color = Color.Gray, fontSize = 14.sp)
                    }
                }

                DetailsSectionCard(title = "Інгредієнти", value = recipe.ingredients, indicatorColor = brandColor)
                DetailsSectionCard(title = "Інструкції з приготування", value = recipe.instructions, indicatorColor = brandColor)
                DetailsSectionCard(title = "Час приготування", value = "${recipe.cookingTime} хвилин", indicatorColor = brandColor)

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(modifier = Modifier.width(4.dp).height(40.dp).background(brandColor))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("Складність", color = Color.Gray, fontSize = 12.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            val badgeColor = when(recipe.difficulty) {
                                RecipeDifficulty.Easy -> Color(0xFFC8E6C9)
                                RecipeDifficulty.Medium -> Color(0xFFFFE082)
                                RecipeDifficulty.Hard -> Color(0xFFFFCDD2)
                            }
                            val textColor = when(recipe.difficulty) {
                                RecipeDifficulty.Easy -> Color(0xFF2E7D32)
                                RecipeDifficulty.Medium -> Color(0xFFF57F17)
                                RecipeDifficulty.Hard -> Color(0xFFC62828)
                            }
                            Surface(color = badgeColor, shape = RoundedCornerShape(4.dp)) {
                                Text(
                                    text = recipe.difficulty.toDisplayName().uppercase(),
                                    color = textColor,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = { onEditClick(recipe.id) },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = brandColor, contentColor = Color.White)
                ) {
                    Text("Редагувати", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }

                OutlinedButton(
                    onClick = { onDeleteClick(recipe.id) },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Black),
                    border = BorderStroke(1.dp, Color.Gray)
                ) {
                    Text("Видалити", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            }
        }
    }
}

@Composable
private fun DetailsSectionCard(title: String, value: String, indicatorColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(modifier = Modifier.width(4.dp).height(44.dp).background(indicatorColor))
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(text = title, color = Color.Gray, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = value, fontWeight = FontWeight.Bold, color = Color.Black, fontSize = 15.sp)
            }
        }
    }
}