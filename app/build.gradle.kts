plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.ksp)
}

android {
    namespace = "com.cursosant.cursosant"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.cursosant.cursosant"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)

    //Icons
    implementation(libs.androidx.material.icons.extended)
    //Coil: https://coil-kt.github.io/coil/getting_started/
    implementation(libs.coil.compose)
    implementation(libs.coil.network.okhttp)
    //Room(https://developer.android.com/training/data-storage/room)
    implementation(libs.androidx.room.runtime)
    ksp(libs.androidx.room.compiler)//https://developer.android.com/build/migrate-to-ksp?hl=es-419#add-ksp
    implementation(libs.androidx.room.coroutines)
    //Navigation(https://developer.android.com/develop/ui/compose/navigation?hl=es-419)
    implementation(libs.androidx.navigation.compose)
    //Retrofit: https://square.github.io/retrofit/download/
    implementation(libs.retrofit)
    //Gson: https://square.github.io/retrofit/configuration/#built-in-converters
    implementation(libs.converter.gson)
    //ViewModel utilities for Compose
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    //Koin: https://insert-koin.io/docs/quickstart/android-compose
    implementation(libs.koin.androidx.compose)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}