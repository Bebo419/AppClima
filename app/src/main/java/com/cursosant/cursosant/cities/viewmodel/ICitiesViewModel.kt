package com.cursosant.cursosant.cities.viewmodel

import com.cursosant.cursosant.common.entities.City
import kotlinx.coroutines.flow.StateFlow



interface ICitiesViewModel {
    fun getUiState(): StateFlow<CityUiState>
    fun showMap(city: City)
    fun clearMsg()
    fun deleteCity(city: City)
}