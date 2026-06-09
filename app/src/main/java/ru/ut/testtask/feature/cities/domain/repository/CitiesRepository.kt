package ru.ut.testtask.feature.cities.domain.repository

import ru.ut.testtask.feature.cities.domain.model.CitiesResult

internal interface CitiesRepository {

    suspend fun getCities(
        query: String,
        page: Int,
        limit: Int
    ): CitiesResult
}