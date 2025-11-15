package com.example.everweather.data.source.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.everweather.data.model.CurrentWeather
import com.example.everweather.data.model.ForecastItem
import kotlinx.coroutines.flow.Flow

@Dao
interface WeatherDao {

    // Current Weather
    @Query("SELECT * FROM current_weather WHERE location = :location")
    fun getCurrentWeather(location: String): Flow<CurrentWeather?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCurrentWeather(weather: CurrentWeather)

    @Query("DELETE FROM current_weather WHERE location = :location")
    suspend fun deleteCurrentWeather(location: String)

    // Forecast Items
    @Query("SELECT * FROM forecast_items WHERE location = :location ORDER BY dateTime ASC")
    fun getForecastItems(location: String): Flow<List<ForecastItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertForecastItems(forecastItems: List<ForecastItem>)

    @Query("DELETE FROM forecast_items WHERE location = :location")
    suspend fun deleteForecastItems(location: String)

    // Single forecast item
    @Query("SELECT * FROM forecast_items WHERE id = :id")
    fun getForecastItemById(id: String): Flow<ForecastItem?>
}