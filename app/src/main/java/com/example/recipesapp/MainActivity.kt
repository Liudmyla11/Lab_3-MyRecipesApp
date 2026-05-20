package com.example.recipesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recipesapp.navigation.AppNavigation
import com.example.recipesapp.ui.theme.RecipesAppTheme
import com.example.recipesapp.ui.viewmodel.RecipesViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            RecipesAppTheme {
                val recipesViewModel: RecipesViewModel = viewModel()

                AppNavigation(viewModel = recipesViewModel)
            }
        }
    }
}