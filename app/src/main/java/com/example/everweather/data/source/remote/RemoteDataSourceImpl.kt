package com.example.everweather.data.source.remote

import com.example.everweather.BuildConfig
import com.example.everweather.data.model.WeatherApiResponse
import com.example.everweather.data.source.RemoteDataSource
import javax.inject.Inject

class RemoteDataSourceImpl @Inject constructor(
    private val weatherApi: WeatherApi
) : RemoteDataSource {

    override suspend fun getWeatherForecast(lat: Double, lon: Double): WeatherApiResponse {
        return weatherApi.getWeatherForecast(
            lat = lat,
            lon = lon,
            apiKey = BuildConfig.OPENWEATHER_API_KEY
        )
    }
}