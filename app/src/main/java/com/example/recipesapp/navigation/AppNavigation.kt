package com.example.recipesapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.recipesapp.ui.screens.AddEditRecipeScreen
import com.example.recipesapp.ui.screens.RecipeDetailsScreen
import com.example.recipesapp.ui.screens.RecipesListScreen
import com.example.recipesapp.ui.viewmodel.RecipesViewModel

object AppRoutes {
    const val RECIPES_LIST = "recipes_list"
    const val ADD_RECIPE = "add_recipe"
    const val EDIT_RECIPE = "edit_recipe/{recipeId}"
    const val RECIPE_DETAILS = "details/{recipeId}"

    fun recipeDetails(id: Int) = "details/$id"
    fun editRecipe(id: Int) = "edit_recipe/$id"
}

@Composable
fun AppNavigation(
    viewModel: RecipesViewModel,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = AppRoutes.RECIPES_LIST
    ) {
        composable(route = AppRoutes.RECIPES_LIST) {
            val uiState by viewModel.listUiState.collectAsState()

            RecipesListScreen(
                uiState = uiState,
                onAddClick = {
                    viewModel.prepareNewRecipe()
                    navController.navigate(AppRoutes.ADD_RECIPE)
                },
                onRecipeClick = { recipeId ->
                    navController.navigate(AppRoutes.recipeDetails(recipeId))
                }
            )
        }

        composable(route = AppRoutes.ADD_RECIPE) {
            val uiState by viewModel.addEditUiState.collectAsState()

            AddEditRecipeScreen(
                uiState = uiState,
                onTitleChange = viewModel::updateTitle,
                onDescriptionChange = viewModel::updateDescription,
                onIngredientsChange = viewModel::updateIngredients,
                onInstructionsChange = viewModel::updateInstructions,
                onCookingTimeChange = viewModel::updateCookingTime,
                onIncrementTime = viewModel::incrementTime,
                onDecrementTime = viewModel::decrementTime,
                onDifficultyChange = viewModel::updateDifficulty,
                onIconChange = viewModel::updateIcon,
                onSaveClick = {
                    viewModel.saveRecipe()
                    navController.popBackStack()
                },
                onCancelClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = AppRoutes.EDIT_RECIPE,
            arguments = listOf(navArgument("recipeId") { type = NavType.IntType })
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getInt("recipeId")

            LaunchedEffect(recipeId) {
                if (recipeId != null) {
                    viewModel.prepareEditRecipe(recipeId)
                }
            }

            val uiState by viewModel.addEditUiState.collectAsState()

            AddEditRecipeScreen(
                uiState = uiState,
                onTitleChange = viewModel::updateTitle,
                onDescriptionChange = viewModel::updateDescription,
                onIngredientsChange = viewModel::updateIngredients,
                onInstructionsChange = viewModel::updateInstructions,
                onCookingTimeChange = viewModel::updateCookingTime,
                onIncrementTime = viewModel::incrementTime,
                onDecrementTime = viewModel::decrementTime,
                onDifficultyChange = viewModel::updateDifficulty,
                onIconChange = viewModel::updateIcon,
                onSaveClick = {
                    viewModel.saveRecipe()
                    navController.popBackStack(AppRoutes.RECIPES_LIST, false)
                },
                onCancelClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = AppRoutes.RECIPE_DETAILS,
            arguments = listOf(navArgument("recipeId") { type = NavType.IntType })
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getInt("recipeId")

            LaunchedEffect(recipeId) {
                if (recipeId != null) {
                    viewModel.prepareDetails(recipeId)
                }
            }

            val uiState by viewModel.detailsUiState.collectAsState()

            RecipeDetailsScreen(
                uiState = uiState,
                onBackClick = {
                    navController.popBackStack()
                },
                onEditClick = { id ->
                    navController.navigate(AppRoutes.editRecipe(id))
                },
                onDeleteClick = { id ->
                    viewModel.deleteRecipe(id)
                    navController.popBackStack()
                }
            )
        }
    }
}