package com.cursosant.cursosant.cities.model

import com.cursosant.cursosant.common.entities.City
import com.cursosant.cursosant.common.model.CityDao
import com.cursosant.cursosant.common.model.WeatherCityDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext



class LocalDatabase(
    private val cityDao: CityDao,
    private val weatherCityDao: WeatherCityDao) {

    fun getAllCitiesRealtime(): Flow<List<City>> = cityDao.getAllCitiesRealtime()

    suspend fun deleteCityAndWeather(city: City, onResult: (Boolean) -> Unit) =
        withContext(Dispatchers.IO){
        onResult(weatherCityDao.deleteCityAndWeather(city) > 0)
    }
}