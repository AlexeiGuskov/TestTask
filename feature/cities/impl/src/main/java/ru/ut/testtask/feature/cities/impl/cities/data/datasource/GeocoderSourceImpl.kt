package ru.ut.testtask.feature.cities.impl.cities.data.datasource

import android.content.Context
import android.location.Address
import android.location.Geocoder
import android.os.Build
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap
import kotlin.coroutines.resume
import kotlinx.coroutines.suspendCancellableCoroutine

internal class GeocoderSourceImpl(
    private val context: Context,
) : GeocoderSource {

    private companion object {
        val localeRu = Locale("ru")
    }

    private val cityCache = ConcurrentHashMap<String, String>()

    override suspend fun getCityNameFromCoordinates(lat: Double, lon: Double): String? {
        val cacheKey = "$lat,$lon"
        cityCache[cacheKey]?.let {
            return it
        }

        return suspendCancellableCoroutine { continuation ->
            val geocoder = Geocoder(context, localeRu)

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                geocoder.getFromLocation(
                    lat,
                    lon,
                    1,
                    object : Geocoder.GeocodeListener {
                        override fun onGeocode(addresses: MutableList<Address>) {
                            val cityName = addresses.firstOrNull()?.locality
                            if (cityName != null) {
                                cityCache[cacheKey] = cityName
                            }
                            if (continuation.isActive) continuation.resume(cityName)
                        }

                        override fun onError(errorMessage: String?) {
                            if (continuation.isActive) continuation.resume(null)
                        }
                    }
                )
            } else {
                try {
                    @Suppress("DEPRECATION")
                    val addresses = geocoder.getFromLocation(lat, lon, 1)
                    val cityName = addresses?.firstOrNull()?.locality
                    if (cityName != null) {
                        cityCache[cacheKey] = cityName
                    }
                    continuation.resume(cityName)
                } catch (e: Exception) {
                    continuation.resume(null)
                }
            }
        }
    }
}