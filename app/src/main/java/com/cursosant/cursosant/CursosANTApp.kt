package com.cursosant.cursosant

import android.app.Application
import com.cursosant.cursosant.cities.di.citiesModule
import com.cursosant.cursosant.common.di.componentsModule
import com.cursosant.cursosant.common.di.localDatasourceModule
import com.cursosant.cursosant.common.di.utilsModule
import com.cursosant.cursosant.weather.di.remoteDataSourceModule
import com.cursosant.cursosant.weather.di.weatherModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin



class CursosANTApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@CursosANTApp)
            modules(weatherModule, utilsModule, remoteDataSourceModule,
                localDatasourceModule, componentsModule, citiesModule
            )
        }
    }
}