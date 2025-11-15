package com.example.everweather.data.repository

import com.example.everweather.data.model.CurrentWeather
import com.example.everweather.data.model.ForecastItem
import com.example.everweather.data.model.LocationResult
import kotlinx.coroutines.flow.Flow

interface WeatherRepository {
    fun getCurrentWeather(location: String): Flow<CurrentWeather?>
    fun getForecast(location: String): Flow<List<ForecastItem>>
    fun getForecastItemById(id: String): Flow<ForecastItem?>

    suspend fun refreshWeatherData(lat: Double, lon: Double, locationName: String): Result<Unit>
    suspend fun getCurrentLocation(): LocationResult
}
