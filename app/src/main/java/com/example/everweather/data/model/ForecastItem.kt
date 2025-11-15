package com.example.everweather.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "forecast_items")
data class ForecastItem(
    @PrimaryKey val id: String,
    val location: String,
    val dateTime: Long,
    val temperature: Double,
    val tempMin: Double,
    val tempMax: Double,
    val condition: String,
    val conditionIcon: String,
    val humidity: Int,
    val windSpeed: Double,
    val precipitation: Int,
    val description: String
)