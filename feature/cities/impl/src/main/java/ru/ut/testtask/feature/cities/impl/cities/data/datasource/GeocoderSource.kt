package ru.ut.testtask.feature.cities.impl.cities.data.datasource

interface GeocoderSource {

    suspend fun getCityNameFromCoordinates(lat: Double, lon: Double): String?
}