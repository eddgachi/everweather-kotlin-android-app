package com.example.everweather.data.model

import com.google.gson.annotations.SerializedName

data class WeatherApiResponse(
    @SerializedName("cod") val code: String,
    @SerializedName("message") val message: Int,
    @SerializedName("cnt") val count: Int,
    @SerializedName("list") val forecastItems: List<ApiForecastItem>,
    @SerializedName("city") val city: City
)

data class City(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("country") val country: String,
    @SerializedName("coord") val coord: Coordinates,
    @SerializedName("population") val population: Int,
    @SerializedName("timezone") val timezone: Int,
    @SerializedName("sunrise") val sunrise: Long,
    @SerializedName("sunset") val sunset: Long
)

data class Coordinates(
    @SerializedName("lat") val lat: Double,
    @SerializedName("lon") val lon: Double
)

data class ApiForecastItem(
    @SerializedName("dt") val dateTime: Long,
    @SerializedName("main") val main: MainData,
    @SerializedName("weather") val weather: List<Weather>,
    @SerializedName("wind") val wind: Wind,
    @SerializedName("pop") val precipitation: Double,
    @SerializedName("visibility") val visibility: Int?,
    @SerializedName("clouds") val clouds: Clouds?,
    @SerializedName("rain") val rain: Rain?,
    @SerializedName("sys") val sys: Sys
)

data class MainData(
    @SerializedName("temp") val temperature: Double,
    @SerializedName("feels_like") val feelsLike: Double,
    @SerializedName("temp_min") val tempMin: Double,
    @SerializedName("temp_max") val tempMax: Double,
    @SerializedName("pressure") val pressure: Int,
    @SerializedName("humidity") val humidity: Int
)

data class Weather(
    @SerializedName("id") val id: Int,
    @SerializedName("main") val condition: String,
    @SerializedName("description") val description: String,
    @SerializedName("icon") val icon: String
)

data class Wind(
    @SerializedName("speed") val speed: Double,
    @SerializedName("deg") val degree: Int,
    @SerializedName("gust") val gust: Double?
)

data class Clouds(
    @SerializedName("all") val all: Int
)

data class Rain(
    @SerializedName("3h") val threeHour: Double?
)

data class Sys(
    @SerializedName("pod") val pod: String
)