package com.example.everweather.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.everweather.data.model.ForecastItem
import com.example.everweather.data.repository.WeatherRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DetailUiState(
    val forecastItem: ForecastItem? = null,
    val hourlyForecast: List<ForecastItem> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: WeatherRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DetailUiState())
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    fun loadForecastItem(id: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            println("DEBUG: Loading forecast item with ID: $id")

            repository.getForecastItemById(id).collect { item ->
                if (item != null) {
                    println("DEBUG: Found forecast item: ${item.id}")
                    _uiState.value = _uiState.value.copy(
                        forecastItem = item,
                        isLoading = false
                    )
                } else {
                    println("DEBUG: Forecast item not found, trying fallback...")
                    // Fallback: get all forecast items and use the first one
                    repository.getForecast("Kikuyu, Kenya").collect { allItems ->
                        println("DEBUG: Found ${allItems.size} total forecast items")
                        if (allItems.isNotEmpty()) {
                            val firstItem = allItems.first()
                            println("DEBUG: Using first available item: ${firstItem.id}")
                            _uiState.value = _uiState.value.copy(
                                forecastItem = firstItem,
                                isLoading = false
                            )
                        } else {
                            _uiState.value = _uiState.value.copy(
                                error = "No forecast data available",
                                isLoading = false
                            )
                        }
                    }
                }
            }
        }
    }
}