package com.example.recipesapp.ui.viewmodel

import com.example.recipesapp.data.Recipe
import com.example.recipesapp.data.RecipeDifficulty

data class RecipesListUiState(
    val recipes: List<Recipe> = emptyList()
)

data class AddEditRecipeUiState(
    val recipeId: Int? = null,
    val title: String = "",
    val description: String = "",
    val ingredients: String = "",
    val instructions: String = "",
    val cookingTime: String = "",
    val difficulty: RecipeDifficulty = RecipeDifficulty.Easy,
    val icon: String = "",
    val isEditMode: Boolean = false
)

data class RecipeDetailsUiState(
    val recipe: Recipe? = null
)