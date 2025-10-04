package com.cursosant.cursosant.weather.viewmodel

import com.cursosant.cursosant.R
import com.cursosant.cursosant.common.entities.City
import com.cursosant.cursosant.common.entities.WeatherCity


data class WeatherUiState(
    val data: WeatherCity = WeatherCity(),
    val items: List<City> = emptyList(),
    val inProgress: Boolean = false,
    val msgRes: Int = R.string.msg_empty)
