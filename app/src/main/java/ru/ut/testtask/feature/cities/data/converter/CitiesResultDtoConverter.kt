package ru.ut.testtask.feature.cities.data.converter

import ru.ut.testtask.feature.cities.data.dto.CitiesResultDto
import ru.ut.testtask.feature.cities.domain.model.CitiesResult

internal class CitiesResultDtoConverter(
    private val cityConverter: CityDtoConverter
) {

    fun convert(dto: CitiesResultDto) =
        CitiesResult(
            limit = dto.limit,
            page = dto.page,
            total = dto.total,
            items = dto.items.map(cityConverter::convert),
        )
}