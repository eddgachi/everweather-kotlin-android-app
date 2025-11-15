package com.example.everweather.data.repository

import com.example.everweather.data.model.*
import com.example.everweather.data.service.LocationService
import com.example.everweather.data.source.LocalDataSource
import com.example.everweather.data.source.RemoteDataSource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val localDataSource: LocalDataSource,
    private val remoteDataSource: RemoteDataSource,
    private val locationService: LocationService
) : WeatherRepository {

    override fun getCurrentWeather(location: String): Flow<CurrentWeather?> {
        return localDataSource.getCurrentWeather(location)
    }

    override fun getForecast(location: String): Flow<List<ForecastItem>> {
        return localDataSource.getForecastItems(location)
    }

    override fun getForecastItemById(id: String): Flow<ForecastItem?> {
        return localDataSource.getForecastItemById(id)
    }

    override suspend fun refreshWeatherData(lat: Double, lon: Double, locationName: String): Result<Unit> {
        return try {
            // Fetch from remote API
            val apiResponse = remoteDataSource.getWeatherForecast(lat, lon)

            // Convert API response to domain models
            val currentWeather = convertToCurrentWeather(apiResponse, locationName, lat, lon)
            val forecastItems = convertToForecastItems(apiResponse, locationName)

            // Save to local database
            localDataSource.saveCurrentWeather(currentWeather)
            localDataSource.saveForecastItems(forecastItems)

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getCurrentLocation(): LocationResult {
        return locationService.getCurrentLocation()
    }

    private fun convertToCurrentWeather(
        apiResponse: WeatherApiResponse,
        locationName: String,
        lat: Double,
        lon: Double
    ): CurrentWeather {
        val firstItem = apiResponse.forecastItems.first()
        val weather = firstItem.weather.first()

        return CurrentWeather(
            location = locationName,
            temperature = firstItem.main.temperature,
            condition = weather.condition,
            conditionIcon = weather.icon,
            humidity = firstItem.main.humidity,
            windSpeed = firstItem.wind.speed,
            feelsLike = firstItem.main.feelsLike, // Now using actual feels_like from API
            timestamp = System.currentTimeMillis(),
            lat = lat,
            lon = lon
        )
    }

    private fun convertToForecastItems(
        apiResponse: WeatherApiResponse,
        locationName: String
    ): List<ForecastItem> {
        return apiResponse.forecastItems.mapIndexed { index, item ->
            val weather = item.weather.first()
            ForecastItem(
                id = "${locationName}_${item.dateTime}",
                location = locationName,
                dateTime = item.dateTime * 1000, // Convert to milliseconds
                temperature = item.main.temperature,
                tempMin = item.main.tempMin,
                tempMax = item.main.tempMax,
                condition = weather.condition,
                conditionIcon = weather.icon,
                humidity = item.main.humidity,
                windSpeed = item.wind.speed,
                precipitation = (item.precipitation * 100).toInt(), // Convert to percentage
                description = weather.description
            )
        }
    }
}