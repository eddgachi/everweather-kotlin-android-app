package com.example.everweather.data.model

data class LocationResult(
    val lat: Double? = null,
    val lon: Double? = null,
    val locationName: String? = null, // Add this line
    val error: String? = null
)