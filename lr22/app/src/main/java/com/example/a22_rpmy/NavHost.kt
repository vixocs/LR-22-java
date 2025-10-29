package com.example.a22_rpmy

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
){
    NavHost(
        navController = navController,
        startDestination = SealedScreens.Main.route,
        modifier = modifier
    ) {
        composable(route = SealedScreens.Main.route){
            // Передаем navController в MainScreen
            MainScreen(navController = navController)
        }

        composable(route = SealedScreens.Second.route){
            SecondScreen(navController = navController)
        }
    }
}