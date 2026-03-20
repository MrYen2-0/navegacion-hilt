package com.alilopez.kt_demohilt.core.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.alilopez.kt_demohilt.features.counter.presentation.CounterScreen
import com.alilopez.kt_demohilt.features.feature01.presentation.HomeScreen
import com.alilopez.kt_demohilt.features.jsonplaceholder.presentation.screens.PostsScreen

@Composable
fun NavigationApp() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Home,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }
    ) {
        composable<Home> {
            HomeScreen(goToJsonPlaceHolderScreen = { navController.navigate(JsonPlaceHolderScreen) }, goToCounter = { navController.navigate(Counter) })
        }
        composable<JsonPlaceHolderScreen> {
            PostsScreen({ navController.popBackStack() })
        }
        composable<Counter> {
            Scaffold(
                Modifier.fillMaxSize()
            ) { innerPadding ->
                CounterScreen(innerPadding, { navController.popBackStack() })
            }
        }
    }
}