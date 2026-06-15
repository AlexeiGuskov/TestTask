package ru.ut.testtask.feature.cities.impl.cities.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import kotlin.time.Duration.Companion.milliseconds
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import org.orbitmvi.orbit.Container
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.blockingIntent
import org.orbitmvi.orbit.viewmodel.container
import ru.ut.testtask.feature.cities.impl.cities.presentation.model.CitiesUiState
import ru.ut.testtask.feature.cities.impl.cities.presentation.paging.CitiesPagerFactory

@OptIn(kotlinx.coroutines.FlowPreview::class, kotlinx.coroutines.ExperimentalCoroutinesApi::class)
internal class CitiesViewModel(
    private val pagerFactory: CitiesPagerFactory,
) : ViewModel(),
    ContainerHost<CitiesUiState, Nothing> {

    override val container: Container<CitiesUiState, Nothing> = container(CitiesUiState())

    val pagingData = container
        .stateFlow
        .map { it.query }
        .debounce(300.milliseconds)
        .distinctUntilChanged()
        .flatMapLatest(pagerFactory::create)
        .cachedIn(viewModelScope)

    fun onQueryChanged(value: String) = blockingIntent {
        reduce {
            state.copy(
                query = value
            )
        }
    }
}
