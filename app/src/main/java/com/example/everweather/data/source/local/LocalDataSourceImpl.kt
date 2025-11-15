package com.example.everweather.data.source.local

import com.example.everweather.data.model.CurrentWeather
import com.example.everweather.data.model.ForecastItem
import com.example.everweather.data.source.LocalDataSource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LocalDataSourceImpl @Inject constructor(
    private val weatherDao: WeatherDao
) : LocalDataSource {

    override fun getCurrentWeather(location: String): Flow<CurrentWeather?> {
        return weatherDao.getCurrentWeather(location)
    }

    override suspend fun saveCurrentWeather(weather: CurrentWeather) {
        weatherDao.insertCurrentWeather(weather)
    }

    override fun getForecastItems(location: String): Flow<List<ForecastItem>> {
        return weatherDao.getForecastItems(location)
    }

    override suspend fun saveForecastItems(forecastItems: List<ForecastItem>) {
        weatherDao.insertForecastItems(forecastItems)
    }

    override fun getForecastItemById(id: String): Flow<ForecastItem?> {
        return weatherDao.getForecastItemById(id)
    }

    override suspend fun clearData(location: String) {
        weatherDao.deleteCurrentWeather(location)
        weatherDao.deleteForecastItems(location)
    }
}