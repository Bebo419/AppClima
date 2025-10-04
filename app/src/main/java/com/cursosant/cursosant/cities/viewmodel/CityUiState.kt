package com.cursosant.cursosant.cities.viewmodel

import com.cursosant.cursosant.R
import com.cursosant.cursosant.common.entities.City



data class CityUiState(
    val items: List<City> = emptyList(),
    val inProgress: Boolean = false,
    val msgRes: Int = R.string.msg_empty
)