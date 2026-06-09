package ru.ut.testtask.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable
import ru.ut.testtask.feature.cities.presentation.CitiesScreen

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
                }
            )
        }
    }
}

@Serializable
data object CitiesDestination