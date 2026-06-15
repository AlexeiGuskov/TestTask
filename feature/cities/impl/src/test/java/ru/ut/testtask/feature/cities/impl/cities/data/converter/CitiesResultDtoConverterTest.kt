package ru.ut.testtask.feature.cities.impl.cities.data.converter

import org.junit.Assert.assertEquals
import org.junit.Test
import ru.ut.testtask.feature.cities.impl.cities.data.dto.CitiesResultDto
import ru.ut.testtask.feature.cities.impl.cities.domain.model.City

class CitiesResultDtoConverterTest {

    private val converter = CitiesResultDtoConverter()

    @Test
    fun `convert maps dto fields and translated cities to domain model`() {
        val dto = CitiesResultDto(
            items = emptyList(),
            limit = 20L,
            page = 1L,
            total = 100L
        )
        val translatedCities = listOf(
            City(id = 1L, name = "Москва", country = "Россия", population = 12_500_000L),
            City(id = 2L, name = "Санкт-Петербург", country = "Россия", population = 5_300_000L)
        )

        val result = converter.convert(dto, translatedCities)

        assertEquals(20L, result.limit)
        assertEquals(1L, result.page)
        assertEquals(100L, result.total)
        assertEquals(2, result.items.size)
        assertEquals("Москва", result.items[0].name)
        assertEquals("Санкт-Петербург", result.items[1].name)
    }

    @Test
    fun `convert handles empty translated cities list`() {
        val dto = CitiesResultDto(
            items = emptyList(),
            limit = 20L,
            page = 1L,
            total = 0L
        )

        val result = converter.convert(dto, emptyList())

        assertEquals(0, result.items.size)
        assertEquals(0L, result.total)
    }
}
