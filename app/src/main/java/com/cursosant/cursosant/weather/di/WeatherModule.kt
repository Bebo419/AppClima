package com.cursosant.cursosant.weather.di

import com.cursosant.cursosant.weather.domain.DataSource
import com.cursosant.cursosant.weather.model.LocalDatabase
import com.cursosant.cursosant.weather.model.RemoteDatabase
import com.cursosant.cursosant.weather.viewmodel.WeatherViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

 
val weatherModule = module {
    single { RemoteDatabase(get()) }
    single { LocalDatabase(get(), get(), get(), get()) }
    single { DataSource(get(), get(), get(), get()) }
    viewModel { WeatherViewModel(get()) }
}