package ru.ut.testtask.feature.cities.impl.citydetail.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.toRoute
import java.util.Locale
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.viewmodel.container
import ru.ut.testtask.feature.cities.impl.citydetail.presentation.model.CityDetailsSideEffect
import ru.ut.testtask.feature.cities.impl.citydetail.presentation.model.CityDetailsState
import ru.ut.testtask.feature.cities.impl.navigation.CityDetailsDestination

class CityDetailsViewModel(
    savedStateHandle: SavedStateHandle
) : ViewModel(),
    ContainerHost<CityDetailsState, CityDetailsSideEffect> {

    private companion object {
        const val SEARCH_QUERY = "https://www.google.com/search?q="
    }

    private val destination = savedStateHandle.toRoute<CityDetailsDestination>()

    override val container =
        container<
                CityDetailsState,
                CityDetailsSideEffect
                >(
            CityDetailsState(
                id = destination.id,
                name = destination.name,
                country = destination.country,
                population = destination.population.toPopulationString(),
            )
        )

    fun onBackClicked() = intent {
        postSideEffect(
            CityDetailsSideEffect.Back
        )
    }

    fun onSearchInfoClicked() = intent {
        postSideEffect(
            CityDetailsSideEffect.OpenBrowser(
                SEARCH_QUERY + state.name,
            )
        )
    }

    private fun Long.toPopulationString(): String =
        String.format(Locale.getDefault(), "%,d", this)
            .replace(',', ' ')
}