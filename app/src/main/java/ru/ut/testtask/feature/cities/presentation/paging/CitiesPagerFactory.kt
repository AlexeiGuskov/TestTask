package ru.ut.testtask.feature.cities.presentation.paging

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow
import ru.ut.testtask.feature.cities.domain.repository.CitiesRepository
import ru.ut.testtask.feature.cities.presentation.converter.CityUiConverter
import ru.ut.testtask.feature.cities.presentation.model.CityUiModel

internal class CitiesPagerFactory(
    private val repository: CitiesRepository,
    private val cityUiConverter: CityUiConverter,
) {

    fun create(
        query: String
    ): Flow<PagingData<CityUiModel>> =
        Pager(
            config = PagingConfig(
                pageSize = 20,
                initialLoadSize = 20,
                prefetchDistance = 5,
            ),
            pagingSourceFactory = {
                CitiesPagingSource(
                    repository = repository,
                    cityUiConverter = cityUiConverter,
                    query = query,
                )
            }
        ).flow
}