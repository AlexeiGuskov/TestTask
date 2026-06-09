package ru.ut.testtask.feature.cities.data.repository

import ru.ut.testtask.feature.cities.data.converter.CitiesResultDtoConverter
import ru.ut.testtask.feature.cities.data.datasource.CitiesApi
import ru.ut.testtask.feature.cities.domain.model.CitiesResult
import ru.ut.testtask.feature.cities.domain.repository.CitiesRepository

internal class CitiesRepositoryImpl(
    private val api: CitiesApi,
    private val cityResultConverter: CitiesResultDtoConverter,
) : CitiesRepository {

    override suspend fun getCities(
        query: String,
        page: Int,
        limit: Int
    ): CitiesResult = api
        .getCities(
            query = query,
            page = page,
            limit = limit,
        )
        .let(cityResultConverter::convert)
}