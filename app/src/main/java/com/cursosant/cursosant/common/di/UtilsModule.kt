package com.cursosant.cursosant.common.di

import com.cursosant.cursosant.common.utils.FormatUtils
import com.cursosant.cursosant.common.utils.IntentUtils
import com.cursosant.cursosant.common.utils.NetworkUtils
import org.koin.dsl.module


 
val utilsModule = module {
    single { FormatUtils() }
    single { NetworkUtils(get()) }
    single { IntentUtils(get()) }
}