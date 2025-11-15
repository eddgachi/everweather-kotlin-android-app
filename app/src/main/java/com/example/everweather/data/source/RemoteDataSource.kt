package com.example.everweather.data.source

import com.example.everweather.data.model.WeatherApiResponse

interface RemoteDataSource {
    suspend fun getWeatherForecast(lat: Double, lon: Double): WeatherApiResponse
}