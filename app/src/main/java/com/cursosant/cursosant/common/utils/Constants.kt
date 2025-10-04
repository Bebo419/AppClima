package com.cursosant.cursosant.common.utils

//https://api.weatherapi.com/v1/current.json?key=4fadc0766cf14695bf0155335250208&q=London&aqi=no
object Constants {
    //Navigation
    const val NAV_WEATHER = "nav_weather"
    const val NAV_CITIES = "nav_cities"

    //Retrofit
    const val BASE_URL = "https://api.weatherapi.com"
    const val PATH_V1 = "/v1/current.json"

    const val PARAM_KEY = "key"
    const val PARAM_QUERY = "q"
    const val PARAM_LANGUAGE = "lang"

    const val API_KEY = "4fadc0766cf14695bf0155335250208"
    const val LANG_ES = "es"

    //Ant Components
    const val DURATION_SHORT = 3_000L
    const val DURATION_LONG = 8_000L

    //Room
    const val DB_NAME = "db_cursos_ant"
    const val DB_INIT_VERSION = 1
    //E = Entitiy
    const val E_CITY = "city_entity"
    const val E_WEATHER = "weather_entity"
    //P = Property
    const val P_NAME = "name"
    const val P_COUNTRY = "country"
    const val P_CITY_ID = "cityId"
}
/*
{
    "location": {
        "name": "London",
        "region": "City of London, Greater London",
        "country": "United Kingdom",
        "lat": 51.5171,
        "lon": -0.1062,
        "tz_id": "Europe/London",
        "localtime_epoch": 1754165500,
        "localtime": "2025-08-02 21:11"
    },
    "current": {
        "last_updated_epoch": 1754164800,
        "last_updated": "2025-08-02 21:00",
        "temp_c": 20.1,
        "temp_f": 68.2,
        "is_day": 0,
        "condition": {
            "text": "Clear",
            "icon": "//cdn.weatherapi.com/weather/64x64/night/113.png",
            "code": 1000
        },
        "wind_mph": 5.8,
        "wind_kph": 9.4,
        "wind_degree": 207,
        "wind_dir": "SSW",
        "pressure_mb": 1018.0,
        "pressure_in": 30.06,
        "precip_mm": 0.0,
        "precip_in": 0.0,
        "humidity": 43,
        "cloud": 0,
        "feelslike_c": 20.1,
        "feelslike_f": 68.2,
        "windchill_c": 17.9,
        "windchill_f": 64.3,
        "heatindex_c": 17.9,
        "heatindex_f": 64.3,
        "dewpoint_c": 8.4,
        "dewpoint_f": 47.2,
        "vis_km": 10.0,
        "vis_miles": 6.0,
        "uv": 0.0,
        "gust_mph": 10.0,
        "gust_kph": 16.0,
        "short_rad": 0,
        "diff_rad": 0,
        "dni": 0,
        "gti": 0
    }
}
* */