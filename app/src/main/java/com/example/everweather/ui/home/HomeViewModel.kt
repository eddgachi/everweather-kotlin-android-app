package com.example.everweather.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.everweather.data.model.*
import com.example.everweather.data.repository.WeatherRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val weatherData: WeatherData? = null,
    val isLoading: Boolean = true,
    val isRefreshing: Boolean = false,
    val error: String? = null,
    val locationError: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: WeatherRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private var currentLocation: String = "Kikuyu, Kenya"
    private var currentLat: Double = -1.2384
    private var currentLon: Double = 36.6653

    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)

            try {
                val locationResult = repository.getCurrentLocation()
                currentLocation = locationResult.locationName ?: "Kikuyu, Kenya"
                currentLat = locationResult.lat ?: -1.2384
                currentLon = locationResult.lon ?: 36.6653

                if (locationResult.error != null) {
                    _uiState.value = _uiState.value.copy(locationError = locationResult.error)
                }

                loadCachedData()
                refreshData(currentLat, currentLon)

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = "Failed to load location: ${e.message}",
                    isLoading = false
                )
            }
        }
    }

    fun refreshData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isRefreshing = true, error = null)
            refreshData(currentLat, currentLon)
        }
    }

    private fun refreshData(lat: Double, lon: Double) {
        viewModelScope.launch {
            try {
                val result = repository.refreshWeatherData(lat, lon, currentLocation)
                if (result.isFailure) {
                    _uiState.value = _uiState.value.copy(
                        error = "Failed to refresh data: ${result.exceptionOrNull()?.message}",
                        isRefreshing = false
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = "Refresh failed: ${e.message}",
                    isRefreshing = false
                )
            }
        }
    }

    private fun loadCachedData() {
        viewModelScope.launch {
            combine(
                repository.getCurrentWeather(currentLocation),
                repository.getForecast(currentLocation)
            ) { currentWeather, forecastItems ->
                if (currentWeather != null && forecastItems.isNotEmpty()) {
                    // Get the actual location name from the current weather or use the fallback
                    val actualLocationName = currentWeather.location.takeIf { it.isNotBlank() } ?: currentLocation

                    val cityInfo = CityInfo(
                        name = actualLocationName, // Use the actual location name
                        country = "KE", // You might want to store this in your database
                        coordinates = Coordinates(currentWeather.lat, currentWeather.lon),
                        sunrise = 0L, // You'll need to store these in your database
                        sunset = 0L,
                        timezone = 10800
                    )

                    val dailyForecast = groupForecastByDay(forecastItems)
                    val hourlyForecast = getTodayHourlyForecast(forecastItems)

                    val weatherData = WeatherData(
                        currentWeather = currentWeather,
                        hourlyForecast = hourlyForecast,
                        dailyForecast = dailyForecast,
                        cityInfo = cityInfo
                    )

                    HomeUiState(
                        weatherData = weatherData,
                        isLoading = false,
                        isRefreshing = false,
                        locationError = _uiState.value.locationError
                    )
                } else {
                    HomeUiState(
                        isLoading = false,
                        error = "No cached data available",
                        locationError = _uiState.value.locationError
                    )
                }
            }.collect { newState ->
                _uiState.value = newState
            }
        }
    }

    private fun groupForecastByDay(forecastItems: List<ForecastItem>): List<DailyForecast> {
        val dailyMap = mutableMapOf<String, MutableList<ForecastItem>>()

        forecastItems.forEach { item ->
            val date = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault())
                .format(java.util.Date(item.dateTime))

            dailyMap.getOrPut(date) { mutableListOf() }.add(item)
        }

        return dailyMap.map { (date, items) ->
            val firstItem = items.first()
            DailyForecast(
                id = firstItem.id, // Use the actual ForecastItem ID instead of creating a new one
                dateTime = firstItem.dateTime,
                tempMin = items.minOf { it.tempMin },
                tempMax = items.maxOf { it.tempMax },
                condition = firstItem.condition,
                conditionIcon = firstItem.conditionIcon,
                precipitation = items.maxOf { it.precipitation },
                humidity = items.map { it.humidity }.average().toInt(),
                windSpeed = items.map { it.windSpeed }.average()
            )
        }.sortedBy { it.dateTime }
    }

    private fun getTodayHourlyForecast(forecastItems: List<ForecastItem>): List<ForecastItem> {
        val today = java.util.Calendar.getInstance().apply {
            set(java.util.Calendar.HOUR_OF_DAY, 0)
            set(java.util.Calendar.MINUTE, 0)
            set(java.util.Calendar.SECOND, 0)
            set(java.util.Calendar.MILLISECOND, 0)
        }.timeInMillis

        val tomorrow = today + 24 * 60 * 60 * 1000

        return forecastItems.filter { it.dateTime in today until tomorrow }
            .sortedBy { it.dateTime }
    }
}