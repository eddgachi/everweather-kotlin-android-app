package com.example.everweather.data.model

data class WeatherData(
    val currentWeather: CurrentWeather,
    val hourlyForecast: List<ForecastItem>,
    val dailyForecast: List<DailyForecast>,
    val cityInfo: CityInfo
)

data class CityInfo(
    val name: String,
    val country: String,
    val coordinates: Coordinates,
    val sunrise: Long,
    val sunset: Long,
    val timezone: Int
)

data class DailyForecast(
    val id: String,
    val dateTime: Long,
    val tempMin: Double,
    val tempMax: Double,
    val condition: String,
    val conditionIcon: String,
    val precipitation: Int,
    val humidity: Int,
    val windSpeed: Double
)