package ru.ut.testtask.feature.cities.impl.cities.presentation.paging

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow
import ru.ut.testtask.core.network.utils.NetworkMonitor
import ru.ut.testtask.feature.cities.impl.cities.domain.repository.CitiesRepository
import ru.ut.testtask.feature.cities.impl.cities.presentation.converter.CityUiConverter
import ru.ut.testtask.feature.cities.impl.cities.presentation.model.CityUiModel

internal class CitiesPagerFactory(
    private val networkManager: NetworkMonitor,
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
                    networkManager = networkManager,
                    repository = repository,
                    cityUiConverter = cityUiConverter,
                    query = query,
                )
            }
        ).flow
}
