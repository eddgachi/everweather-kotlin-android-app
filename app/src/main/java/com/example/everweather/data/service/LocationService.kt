package com.example.everweather.data.service

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Geocoder
import android.location.LocationManager
import androidx.core.content.ContextCompat
import com.example.everweather.data.model.LocationResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Locale
import javax.inject.Inject

interface LocationService {
    suspend fun getCurrentLocation(): LocationResult
}

class LocationServiceImpl @Inject constructor(
    private val context: Context
) : LocationService {

    override suspend fun getCurrentLocation(): LocationResult = withContext(Dispatchers.IO) {
        return@withContext try {
            // Check location permissions
            val hasFineLocationPermission = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED

            val hasCoarseLocationPermission = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED

            if (!hasFineLocationPermission && !hasCoarseLocationPermission) {
                return@withContext getDefaultLocation("Location permission denied")
            }

            // Check if location services are enabled
            val locationManager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
            val isGpsEnabled = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)
            val isNetworkEnabled = locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)

            if (!isGpsEnabled && !isNetworkEnabled) {
                return@withContext getDefaultLocation("Location services disabled")
            }

            // Get last known location from available providers
            var location: android.location.Location? = null

            if (hasFineLocationPermission || hasCoarseLocationPermission) {
                // Try GPS first
                if (isGpsEnabled) {
                    location = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER)
                }
                // Then try network
                if (location == null && isNetworkEnabled) {
                    location = locationManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER)
                }
            }

            if (location != null) {
                // Use reverse geocoding to get actual location name
                val geocoder = Geocoder(context, Locale.getDefault())
                try {
                    val addresses = geocoder.getFromLocation(location.latitude, location.longitude, 1)
                    val locationName = if (!addresses.isNullOrEmpty()) {
                        val address = addresses[0]
                        // Try to get locality, then admin area, then country name
                        address.locality ?: address.adminArea ?: address.countryName ?: "Current Location"
                    } else {
                        "Current Location"
                    }

                    LocationResult(
                        lat = location.latitude,
                        lon = location.longitude,
                        locationName = locationName
                    )
                } catch (e: Exception) {
                    // If geocoding fails, fall back to default
                    LocationResult(
                        lat = location.latitude,
                        lon = location.longitude,
                        locationName = "Current Location"
                    )
                }
            } else {
                getDefaultLocation("No location available")
            }
        } catch (e: Exception) {
            getDefaultLocation("Error getting location: ${e.message}")
        }
    }

    private fun getDefaultLocation(error: String): LocationResult {
        // Use Kikuyu, Kenya as default location
        return LocationResult(
            lat = -1.2384,
            lon = 36.6653,
            locationName = "Kikuyu, Kenya", // Make sure this matches what you expect
            error = "$error. Using default location (Kikuyu, Kenya)"
        )
    }
}