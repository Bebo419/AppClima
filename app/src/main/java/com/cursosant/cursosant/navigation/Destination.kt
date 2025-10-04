package com.cursosant.cursosant.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.ui.graphics.vector.ImageVector
import com.cursosant.cursosant.R
import com.cursosant.cursosant.common.utils.Constants


enum class Destination(
    val route: String,
    val labelRes: Int,
    val icon: ImageVector) {
    WEATHER(Constants.NAV_WEATHER, R.string.weather_title, Icons.Default.WbSunny),
    CITIES(Constants.NAV_CITIES, R.string.cities_title, Icons.Default.LocationCity)
}