package com.example.everweather.data.source.local

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.everweather.data.model.CurrentWeather
import com.example.everweather.data.model.ForecastItem

@Database(
    entities = [CurrentWeather::class, ForecastItem::class],
    version = 1,
    exportSchema = false
)
abstract class WeatherDatabase : RoomDatabase() {
    abstract fun weatherDao(): WeatherDao

    companion object {
        const val DATABASE_NAME = "weather_db"
    }
}