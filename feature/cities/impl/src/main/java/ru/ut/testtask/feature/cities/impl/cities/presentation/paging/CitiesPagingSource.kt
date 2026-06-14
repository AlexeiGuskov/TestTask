package ru.ut.testtask.feature.cities.impl.cities.presentation.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import kotlin.coroutines.cancellation.CancellationException
import ru.ut.testtask.core.network.utils.NetworkException
import ru.ut.testtask.core.network.utils.NetworkMonitor
import ru.ut.testtask.core.network.utils.handleNetworkException
import ru.ut.testtask.feature.cities.impl.cities.domain.repository.CitiesRepository
import ru.ut.testtask.feature.cities.impl.cities.presentation.converter.CityUiConverter
import ru.ut.testtask.feature.cities.impl.cities.presentation.model.CityUiModel

internal class CitiesPagingSource(
    private val networkManager: NetworkMonitor,
    private val repository: CitiesRepository,
    private val cityUiConverter: CityUiConverter,
    private val query: String
) : PagingSource<Int, CityUiModel>() {

    override suspend fun load(
        params: LoadParams<Int>
    ): LoadResult<Int, CityUiModel> {
        return try {
            if (!networkManager.isInternetAvailable()) {
                return LoadResult.Error(NetworkException())
            }

            val page = params.key ?: 1

            val citiesResult = handleNetworkException {
                repository.getCities(
                    query = query,
                    page = page,
                    limit = params.loadSize,
                )
            }

            val loadedItems = params.loadSize * page
            val hasNextPage = loadedItems < citiesResult.total

            LoadResult.Page(
                data = citiesResult.items.map(cityUiConverter::convert),
                prevKey = if (page <= 1) null else page - 1,
                nextKey = if (hasNextPage) page + 1 else null
            )

        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(
        state: PagingState<Int, CityUiModel>
    ): Int? =
        state.anchorPosition?.let { position ->
            state.closestPageToPosition(position)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(position)?.nextKey?.minus(1)
        }
}
