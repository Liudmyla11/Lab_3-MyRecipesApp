package com.example.recipesapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import com.example.recipesapp.data.Recipe
import com.example.recipesapp.data.RecipeDifficulty

class RecipesViewModel : ViewModel() {

    private val _recipes = MutableStateFlow<List<Recipe>>(
        listOf(
            Recipe(
                id = 1,
                title = "Бургер з яловичиною",
                description = "Американська класика",
                ingredients = "Булка, котлета з яловичини, сир Чеддер, листя салату, помідор, маринований огірок, соус.",
                instructions = "Обсмажити котлету до готовності. Підсмажити булку. Викласти шарами соус, котлету, сир та овочі.",
                cookingTime = 20,
                difficulty = RecipeDifficulty.Medium,
                icon = "🍔"
            ),
            Recipe(
                id = 2,
                title = "Французький круасан",
                description = "Випічка до кави",
                ingredients = "Листкове тісто, вершкове масло, цукор, яєчний жовток для змащування.",
                instructions = "Розкачати тісто, нарізати трикутниками, згорнути у форму круасанів. Залишити піднятися, змастити жовтком і випікати при 180°C.",
                cookingTime = 45,
                difficulty = RecipeDifficulty.Hard,
                icon = "🥐"
            ),
            Recipe(
                id = 3,
                title = "Японські суші роли",
                description = "Азіатська кухня",
                ingredients = "Рис для суші, листи норі, слабосолоний лосось, крем-сир, свіжий огірок, соєвий соус.",
                instructions = "Відварити рис. Викласти рис на норі, додати начинку (лосось, сир, огірок). Загорнути за допомогою бамбукового килимка та нарізати на 8 частин.",
                cookingTime = 35,
                difficulty = RecipeDifficulty.Hard,
                icon = "🍣"
            )
        )
    )

    private val _listUiState = MutableStateFlow(RecipesListUiState())
    val listUiState: StateFlow<RecipesListUiState> = _listUiState.asStateFlow()

    private val _addEditUiState = MutableStateFlow(AddEditRecipeUiState())
    val addEditUiState: StateFlow<AddEditRecipeUiState> = _addEditUiState.asStateFlow()

    private val _detailsUiState = MutableStateFlow(RecipeDetailsUiState())
    val detailsUiState: StateFlow<RecipeDetailsUiState> = _detailsUiState.asStateFlow()

    init {
        refreshList()
    }

    private fun refreshList() {
        _listUiState.update { it.copy(recipes = _recipes.value) }
    }

    fun prepareNewRecipe() {
        _addEditUiState.value = AddEditRecipeUiState(
            recipeId = null,
            title = "",
            description = "",
            ingredients = "",
            instructions = "",
            cookingTime = "",
            difficulty = RecipeDifficulty.Easy,
            icon = "",
            isEditMode = false
        )
    }

    fun prepareEditRecipe(recipeId: Int) {
        val recipe = _recipes.value.find { it.id == recipeId }
        if (recipe != null) {
            _addEditUiState.value = AddEditRecipeUiState(
                recipeId = recipe.id,
                title = recipe.title,
                description = recipe.description,
                ingredients = recipe.ingredients,
                instructions = recipe.instructions,
                cookingTime = recipe.cookingTime.toString(),
                difficulty = recipe.difficulty,
                icon = recipe.icon,
                isEditMode = true
            )
        }
    }

    fun prepareDetails(recipeId: Int) {
        val recipe = _recipes.value.find { it.id == recipeId }
        _detailsUiState.value = RecipeDetailsUiState(recipe = recipe)
    }

    fun updateTitle(title: String) = _addEditUiState.update { it.copy(title = title) }
    fun updateDescription(description: String) = _addEditUiState.update { it.copy(description = description) }
    fun updateIngredients(ingredients: String) = _addEditUiState.update { it.copy(ingredients = ingredients) }
    fun updateInstructions(instructions: String) = _addEditUiState.update { it.copy(instructions = instructions) }
    fun updateDifficulty(difficulty: RecipeDifficulty) = _addEditUiState.update { it.copy(difficulty = difficulty) }
    fun updateIcon(icon: String) = _addEditUiState.update { it.copy(icon = icon) }

    fun updateCookingTime(time: String) {
        if (time.all { it.isDigit() }) {
            _addEditUiState.update { it.copy(cookingTime = time) }
        }
    }

    fun incrementTime() {
        val current = _addEditUiState.value.cookingTime.toIntOrNull() ?: 0
        _addEditUiState.update { it.copy(cookingTime = (current + 1).toString()) }
    }

    fun decrementTime() {
        val current = _addEditUiState.value.cookingTime.toIntOrNull() ?: 0
        if (current > 0) {
            _addEditUiState.update { it.copy(cookingTime = (current - 1).toString()) }
        }
    }

    fun saveRecipe() {
        val state = _addEditUiState.value
        val timeInt = state.cookingTime.toIntOrNull() ?: 0

        if (state.isEditMode) {
            val idToEdit = state.recipeId ?: return
            _recipes.update { current ->
                current.map { recipe ->
                    if (recipe.id == idToEdit) {
                        recipe.copy(
                            title = state.title,
                            description = state.description,
                            ingredients = state.ingredients,
                            instructions = state.instructions,
                            cookingTime = timeInt,
                            difficulty = state.difficulty,
                            icon = state.icon
                        )
                    } else recipe
                }
            }
        } else {
            val nextId = (_recipes.value.maxOfOrNull { it.id } ?: 0) + 1
            val newRecipe = Recipe(
                id = nextId,
                title = state.title,
                description = state.description,
                ingredients = state.ingredients,
                instructions = state.instructions,
                cookingTime = timeInt,
                difficulty = state.difficulty,
                icon = state.icon
            )
            _recipes.update { current -> current + newRecipe }
        }
        refreshList()
    }

    fun deleteRecipe(recipeId: Int) {
        _recipes.update { current -> current.filterNot { it.id == recipeId } }
        refreshList()
    }
}