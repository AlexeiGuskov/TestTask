package ru.ut.testtask.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import org.koin.compose.koinInject
import ru.ut.testtask.feature.cities.api.CitiesFeatureApi

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
    citiesFeatureApi: CitiesFeatureApi = koinInject(),
) {

    NavHost(
        navController = navController,
        startDestination = citiesFeatureApi.startDestination,
    ) {

        citiesFeatureApi.registerGraph(
            builder = this,
            navController = navController,
        )
    }
}