package com.example.recipesapp.data

enum class RecipeDifficulty {
    Easy,
    Medium,
    Hard
}

fun RecipeDifficulty.toDisplayName(): String {
    return when (this) {
        RecipeDifficulty.Easy -> "Легко"
        RecipeDifficulty.Medium -> "Середньо"
        RecipeDifficulty.Hard -> "Складно"
    }
}

data class Recipe(
    val id: Int,
    val title: String,
    val description: String,
    val ingredients: String,
    val instructions: String,
    val cookingTime: Int,
    val difficulty: RecipeDifficulty = RecipeDifficulty.Easy,
    val icon: String
)