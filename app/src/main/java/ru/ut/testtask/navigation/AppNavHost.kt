package ru.ut.testtask.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable
import ru.ut.testtask.feature.cities.presentation.CitiesScreen
import ru.ut.testtask.feature.citydetail.presentation.CityDetailsScreen

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
) {

    NavHost(
        navController = navController,
        startDestination = CitiesDestination,
    ) {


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

@Serializable
data object CitiesDestination

@Serializable
data class CityDetailsDestination(
    val id: Long,
    val name: String,
    val country: String,
    val population: Long,
)