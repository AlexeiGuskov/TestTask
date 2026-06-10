package ru.ut.testtask.feature.cities.impl.cities.data.repository

import java.util.Locale
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext
import ru.ut.testtask.feature.cities.impl.cities.data.converter.CitiesResultDtoConverter
import ru.ut.testtask.feature.cities.impl.cities.data.converter.CityDtoConverter
import ru.ut.testtask.feature.cities.impl.cities.data.datasource.CitiesApi
import ru.ut.testtask.feature.cities.impl.cities.data.datasource.GeocoderSource
import ru.ut.testtask.feature.cities.impl.cities.domain.model.CitiesResult
import ru.ut.testtask.feature.cities.impl.cities.domain.repository.CitiesRepository

internal class CitiesRepositoryImpl(
    private val api: CitiesApi,
    private val geocoder: GeocoderSource,
    private val cityResultConverter: CitiesResultDtoConverter,
    private val cityConverter: CityDtoConverter
) : CitiesRepository {

    private companion object {
        val localeRu = Locale("ru")
    }

    override suspend fun getCities(
        query: String,
        page: Int,
        limit: Int
    ): CitiesResult = withContext(Dispatchers.IO) {
        val dto = api.getCities(query, page, limit)

        val translatedCities = coroutineScope {
            dto.items.map { cityDto ->
                async {
                    val russianCountry = try {
                        Locale("", cityDto.country).getDisplayCountry(localeRu)
                    } catch (e: Exception) {
                        cityDto.country
                    }

                    val russianCity = geocoder.getCityNameFromCoordinates(
                        lat = cityDto.lat,
                        lon = cityDto.lon
                    ) ?: cityDto.name

                    cityConverter.convert(
                        dto = cityDto,
                        cityName = russianCity,
                        countryName = russianCountry,
                    )
                }
            }.awaitAll()
        }

        cityResultConverter.convert(dto, translatedCities)
    }
}
