package ru.ut.testtask.feature.cities.impl.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable
import ru.ut.testtask.feature.cities.api.CitiesFeatureApi
import ru.ut.testtask.feature.cities.impl.citydetail.presentation.CityDetailsScreen
import ru.ut.testtask.feature.cities.impl.cities.presentation.CitiesScreen

class CitiesFeatureApiImpl : CitiesFeatureApi {

    override val startDestination: Any =
        CitiesDestination

    override fun registerGraph(
        builder: NavGraphBuilder,
        navController: NavHostController,
    ) {

        with(builder) {

            composable<CitiesDestination> {

                CitiesScreen(
                    onCityClick = { city ->
                        navController.navigate(
                            CityDetailsDestination(
                                id = city.id,
                                name = city.name,
                                country = city.country,
                                population = city.population,
                            )
                        )
                    }
                )
            }

            composable<CityDetailsDestination> {

                CityDetailsScreen(
                    onBackClick = {
                        navController.navigateUp()
                    }
                )
            }
        }
    }
}

@Serializable
internal data object CitiesDestination

@Serializable
internal data class CityDetailsDestination(
    val id: Long,
    val name: String,
    val country: String,
    val population: Long,
)