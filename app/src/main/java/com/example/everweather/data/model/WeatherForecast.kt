package com.example.everweather.data.model

data class WeatherForecast(
    val location: String,
    val forecastItems: List<ForecastItem>
)