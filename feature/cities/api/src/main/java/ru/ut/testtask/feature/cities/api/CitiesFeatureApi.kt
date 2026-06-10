package ru.ut.testtask.feature.cities.api

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController

interface CitiesFeatureApi {

    fun registerGraph(
        builder: NavGraphBuilder,
        navController: NavHostController,
    )

    val startDestination: Any
}