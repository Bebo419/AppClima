package com.cursosant.cursosant.weather.model

import com.cursosant.cursosant.common.entities.WeatherResponse
import com.cursosant.cursosant.common.utils.Constants
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext



class RemoteDatabase(private val service: WeatherService) {

    suspend fun searchWeatherByName(name: String, onResult: (WeatherResponse) -> Unit) =
        withContext(Dispatchers.IO){
            val result = service.searchWeatherByName(
                key = Constants.API_KEY,
                name = name,
                lang = Constants.LANG_ES)
            onResult(result)
    }

    suspend fun getWeatherByCoordinates(coordinates: String, onResult: (WeatherResponse) -> Unit) =
        withContext(Dispatchers.IO){
            val result = service.getWeatherByCoordinates(
                key = Constants.API_KEY,
                coordinates = coordinates,
                lang = Constants.LANG_ES)
            onResult(result)
    }
}