package ru.ut.testtask.feature.cities.data.converter

import ru.ut.testtask.feature.cities.data.dto.CitiesResultDto
import ru.ut.testtask.feature.cities.domain.model.CitiesResult
import ru.ut.testtask.feature.cities.domain.model.City

internal class CitiesResultDtoConverter {

    fun convert(dto: CitiesResultDto, translatedCities: List<City>) =
        CitiesResult(
            limit = dto.limit,
            page = dto.page,
            total = dto.total,
            items = translatedCities,
        )
}