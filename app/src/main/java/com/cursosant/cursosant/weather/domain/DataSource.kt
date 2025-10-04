package com.cursosant.cursosant.weather.domain

import com.cursosant.cursosant.common.entities.City
import com.cursosant.cursosant.common.entities.WeatherCity
import com.cursosant.cursosant.common.utils.FormatUtils
import com.cursosant.cursosant.common.utils.NetworkUtils
import com.cursosant.cursosant.weather.model.LocalDatabase
import com.cursosant.cursosant.weather.model.RemoteDatabase


class DataSource(
    private val rdb: RemoteDatabase,
    private val ldb: LocalDatabase,
    private val nUtils: NetworkUtils,
    private val fUtils: FormatUtils) {

    suspend fun getAllCities(onResult: (List<City>) -> Unit) = ldb.getAllCities { onResult(it) }

    suspend fun searchWeatherByName(name: String, onResult: (WeatherCity?) -> Unit) {
        try {
            rdb.searchWeatherByName(name) { result ->
                onResult(fUtils.responseToWeatherCity(result))
            }
        } catch (e: Exception) {
            onResult(null)
        }
    }

    suspend fun addWeatherAndCity(weatherCity: WeatherCity, onResult: (Boolean) -> Unit) =
        ldb.addWeatherAndCity(weatherCity) { onResult(it) }

    suspend fun getWeatherByCity(city: City, onResult: (WeatherCity?) -> Unit) {
        try {
            if (nUtils.isOnline()) {
                //rdb.searchWeatherByName(city.name) { onResult(it) }
                rdb.getWeatherByCoordinates("${city.lat}, ${city.lon}") { result ->
                    onResult(fUtils.responseToWeatherCity(result))
                }
            } else {
                ldb.getWeatherCityByCityId(city.id) { onResult(it) }
            }
        } catch (e: Exception) {
            onResult(null)
        }
    }
}