package com.cursosant.cursosant.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.cursosant.cursosant.cities.view.CitiesView
import com.cursosant.cursosant.weather.view.WeatherView


@Composable
fun AppNavHost(
    navController: NavHostController,
    startDestination: Destination,
    modifier: Modifier = Modifier) {
    NavHost(navController = navController,
        startDestination = startDestination.route) {
        Destination.entries.forEach { destination ->
            composable(destination.route) {
                when(destination) {
                    Destination.WEATHER -> WeatherView(modifier)
                    Destination.CITIES -> CitiesView(modifier)
                }
            }
        }
    }
}