package ru.ut.testtask.feature.cities.domain.usecase

import ru.ut.testtask.feature.cities.domain.repository.CitiesRepository

internal class GetCitiesUseCase(
    private val repository: CitiesRepository
) {

    suspend operator fun invoke(
        query: String,
        page: Int,
        limit: Int
    ) = repository.getCities(
        query = query,
        page = page,
        limit = limit,
    )
}