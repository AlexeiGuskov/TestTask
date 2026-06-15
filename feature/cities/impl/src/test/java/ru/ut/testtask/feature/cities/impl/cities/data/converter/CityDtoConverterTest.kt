package ru.ut.testtask.feature.cities.impl.cities.data.converter

import org.junit.Assert.assertEquals
import org.junit.Test
import ru.ut.testtask.feature.cities.impl.cities.data.dto.CityDto

class CityDtoConverterTest {

    private val converter = CityDtoConverter()

    @Test
    fun `convert maps dto fields to domain model correctly`() {
        val dto = CityDto(
            id = 1L,
            name = "Moscow",
            country = "RU",
            lat = 55.7558,
            lon = 37.6173,
            pop = 12_500_000L
        )

        val result = converter.convert(
            dto = dto,
            cityName = "Москва",
            countryName = "Россия"
        )

        assertEquals(1L, result.id)
        assertEquals("Москва", result.name)
        assertEquals("Россия", result.country)
        assertEquals(12_500_000L, result.population)
    }

    @Test
    fun `convert uses provided city and country names`() {
        val dto = CityDto(
            id = 2L,
            name = "London",
            country = "GB",
            lat = 51.5074,
            lon = -0.1278,
            pop = 8_982_000L
        )

        val result = converter.convert(
            dto = dto,
            cityName = "Лондон",
            countryName = "Великобритания"
        )

        assertEquals("Лондон", result.name)
        assertEquals("Великобритания", result.country)
    }

    @Test
    fun `convert handles zero population`() {
        val dto = CityDto(
            id = 3L,
            name = "Small Town",
            country = "US",
            lat = 0.0,
            lon = 0.0,
            pop = 0L
        )

        val result = converter.convert(
            dto = dto,
            cityName = "Small Town",
            countryName = "United States"
        )

        assertEquals(0L, result.population)
    }
}
