package ru.ut.testtask.feature.cities.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import org.koin.androidx.compose.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import ru.ut.testtask.R
import ru.ut.testtask.core.ui.component.AppSearchField
import ru.ut.testtask.feature.cities.presentation.component.CityItem
import ru.ut.testtask.feature.cities.presentation.model.CitiesUiState
import ru.ut.testtask.feature.cities.presentation.model.CityUiModel

@Composable
fun CitiesScreen(
    onCityClick: (CityUiModel) -> Unit,
) {
    val viewModel: CitiesViewModel = koinViewModel()

    val state by viewModel.collectAsState()
    val cities = viewModel.pagingData.collectAsLazyPagingItems()

    CitiesScreenContent(
        state = state,
        cities = cities,
        onQueryChanged = viewModel::onQueryChanged,
        onCityClick = onCityClick,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CitiesScreenContent(
    state: CitiesUiState,
    cities: LazyPagingItems<CityUiModel>,
    onQueryChanged: (String) -> Unit,
    onCityClick: (CityUiModel) -> Unit
) {
    Scaffold(
        topBar = {
            Text(
                text = "Список городов",
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(
                        top = 12.dp,
                        bottom = 16.dp,
                        start = 16.dp,
                        end = 16.dp,
                    )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(
                    horizontal = 16.dp,
                )
                .fillMaxSize(),
        ) {

            AppSearchField(
                value = state.query,
                onValueChange = onQueryChanged,
                trailingIcon = {
                    Icon(
                        painter = painterResource(R.drawable.ic_basic_outlined_search),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                    )
                },
                modifier = Modifier
                    .fillMaxWidth(),
            )

            CitiesContent(
                cities = cities,
                onCityClick = onCityClick,
            )
        }
    }
}

@Composable
private fun CitiesContent(
    cities: LazyPagingItems<CityUiModel>,
    onCityClick: (CityUiModel) -> Unit
) {

    when (val refresh = cities.loadState.refresh) {

        is LoadState.Loading -> {

            FullScreenLoader()
        }

        is LoadState.Error -> {

            ErrorScreen(
                onRetry = cities::retry
            )
        }

        is LoadState.NotLoading -> {

            CitiesList(
                cities = cities,
                onCityClick = onCityClick
            )
        }
    }
}

@Composable
private fun ErrorScreen(onRetry: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Error", fontSize = 18.sp)
    }
}

@Composable
private fun FullScreenLoader() {
    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator(
            modifier =
                Modifier
                    .size(48.dp),
        )
    }
}

@Composable
private fun CitiesList(cities: LazyPagingItems<CityUiModel>, onCityClick: (CityUiModel) -> Unit) {
    LazyColumn {

        items(
            count = cities.itemCount,
            key = cities.itemKey { item ->
                val absoluteIndex = cities.itemSnapshotList.indexOf(item)
                "${item.id}_$absoluteIndex"
            }
        ) { index ->

            val city = cities[index]

            city?.let {

                CityItem(
                    city = city,
                    onClick = onCityClick,
                )

            }
        }
    }
}