package ru.ut.testtask.feature.cities.impl.cities.data.repository

import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import ru.ut.testtask.feature.cities.impl.cities.data.converter.CitiesResultDtoConverter
import ru.ut.testtask.feature.cities.impl.cities.data.converter.CityDtoConverter
import ru.ut.testtask.feature.cities.impl.cities.data.datasource.CitiesApi
import ru.ut.testtask.feature.cities.impl.cities.data.datasource.GeocoderSource
import ru.ut.testtask.feature.cities.impl.cities.data.dto.CitiesResultDto
import ru.ut.testtask.feature.cities.impl.cities.data.dto.CityDto
import ru.ut.testtask.feature.cities.impl.cities.domain.model.CitiesResult
import ru.ut.testtask.feature.cities.impl.cities.domain.model.City

class CitiesRepositoryImplTest {

    private val api: CitiesApi = mockk()
    private val geocoder: GeocoderSource = mockk()
    private val cityResultConverter: CitiesResultDtoConverter = mockk()
    private val cityConverter: CityDtoConverter = mockk()

    private lateinit var repository: CitiesRepositoryImpl

    @Before
    fun setup() {
        repository = CitiesRepositoryImpl(
            api = api,
            geocoder = geocoder,
            cityResultConverter = cityResultConverter,
            cityConverter = cityConverter
        )
    }

    @Test
    fun `getCities fetches from API and translates cities`() = runTest {
        val query = "Mos"
        val page = 1
        val limit = 20

        val cityDto = CityDto(
            id = 1L,
            name = "Moscow",
            country = "RU",
            lat = 55.7558,
            lon = 37.6173,
            pop = 12_500_000L
        )
        val citiesResultDto = CitiesResultDto(
            items = listOf(cityDto),
            limit = 20L,
            page = 1L,
            total = 100L
        )

        val translatedCity = City(
            id = 1L,
            name = "Москва",
            country = "Россия",
            population = 12_500_000L
        )
        val expectedResult = CitiesResult(
            items = listOf(translatedCity),
            limit = 20L,
            page = 1L,
            total = 100L
        )

        coEvery { api.getCities(query, page, limit) } returns citiesResultDto
        coEvery { geocoder.getCityNameFromCoordinates(55.7558, 37.6173) } returns "Москва"
        coEvery { cityConverter.convert(cityDto, "Москва", "Россия") } returns translatedCity
        coEvery { cityResultConverter.convert(citiesResultDto, listOf(translatedCity)) } returns expectedResult

        val result = repository.getCities(query, page, limit)

        assertEquals(expectedResult, result)
        coVerify { api.getCities(query, page, limit) }
        coVerify { geocoder.getCityNameFromCoordinates(55.7558, 37.6173) }
    }

    @Test
    fun `getCities falls back to original city name when geocoder returns null`() = runTest {
        val query = "Lon"
        val page = 1
        val limit = 20

        val cityDto = CityDto(
            id = 2L,
            name = "London",
            country = "GB",
            lat = 51.5074,
            lon = -0.1278,
            pop = 8_982_000L
        )
        val citiesResultDto = CitiesResultDto(
            items = listOf(cityDto),
            limit = 20L,
            page = 1L,
            total = 50L
        )

        val translatedCity = City(
            id = 2L,
            name = "London",
            country = "Великобритания",
            population = 8_982_000L
        )
        val expectedResult = CitiesResult(
            items = listOf(translatedCity),
            limit = 20L,
            page = 1L,
            total = 50L
        )

        coEvery { api.getCities(query, page, limit) } returns citiesResultDto
        coEvery { geocoder.getCityNameFromCoordinates(51.5074, -0.1278) } returns null
        coEvery { cityConverter.convert(cityDto, "London", "Великобритания") } returns translatedCity
        coEvery { cityResultConverter.convert(citiesResultDto, listOf(translatedCity)) } returns expectedResult

        val result = repository.getCities(query, page, limit)

        assertEquals(expectedResult, result)
        coVerify { cityConverter.convert(cityDto, "London", "Великобритания") }
    }

    @Test
    fun `getCities handles empty results`() = runTest {
        val query = "xyz"
        val page = 1
        val limit = 20

        val citiesResultDto = CitiesResultDto(
            items = emptyList(),
            limit = 20L,
            page = 1L,
            total = 0L
        )
        val expectedResult = CitiesResult(
            items = emptyList(),
            limit = 20L,
            page = 1L,
            total = 0L
        )

        coEvery { api.getCities(query, page, limit) } returns citiesResultDto
        coEvery { cityResultConverter.convert(citiesResultDto, emptyList()) } returns expectedResult

        val result = repository.getCities(query, page, limit)

        assertEquals(0, result.items.size)
        assertEquals(0L, result.total)
    }
}
