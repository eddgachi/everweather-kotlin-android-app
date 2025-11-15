package com.example.everweather.data.source.remote

import com.example.everweather.data.model.WeatherApiResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {

    @GET("data/2.5/forecast")
    suspend fun getWeatherForecast(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
        @Query("appid") apiKey: String, // Remove default value, will be provided by repository
        @Query("units") units: String = "metric",
        @Query("lang") lang: String = "en"
    ): WeatherApiResponse
}