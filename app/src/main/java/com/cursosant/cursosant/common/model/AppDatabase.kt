package com.cursosant.cursosant.common.model

import androidx.room.Database
import androidx.room.RoomDatabase
import com.cursosant.cursosant.common.entities.City
import com.cursosant.cursosant.common.entities.Weather
import com.cursosant.cursosant.common.utils.Constants

@Database(entities = [City::class, Weather::class], version = Constants.DB_INIT_VERSION)
abstract class AppDatabase : RoomDatabase() {
    abstract fun cityDao(): CityDao
    abstract fun weatherDao(): WeatherDao
    abstract fun weatherCityDao(): WeatherCityDao
}