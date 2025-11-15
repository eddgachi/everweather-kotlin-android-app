package com.example.everweather.data.source

import com.example.everweather.data.model.CurrentWeather
import com.example.everweather.data.model.ForecastItem
import kotlinx.coroutines.flow.Flow

interface LocalDataSource {
    fun getCurrentWeather(location: String): Flow<CurrentWeather?>
    suspend fun saveCurrentWeather(weather: CurrentWeather)

    fun getForecastItems(location: String): Flow<List<ForecastItem>>
    suspend fun saveForecastItems(forecastItems: List<ForecastItem>)

    fun getForecastItemById(id: String): Flow<ForecastItem?>
    suspend fun clearData(location: String)
}