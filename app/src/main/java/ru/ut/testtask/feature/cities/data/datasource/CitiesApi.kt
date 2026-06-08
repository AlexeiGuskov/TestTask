package ru.ut.testtask.feature.cities.data.datasource

import ru.ut.testtask.feature.cities.data.dto.CityDto

internal interface CitiesApi {

    suspend fun getCities(
        query: String,
        page: Int,
        limit: Int
    ): List<CityDto>
}