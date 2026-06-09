package ru.ut.testtask.feature.cities.data.datasource

interface GeocoderSource {

    suspend fun getCityNameFromCoordinates(lat: Double, lon: Double): String?
}