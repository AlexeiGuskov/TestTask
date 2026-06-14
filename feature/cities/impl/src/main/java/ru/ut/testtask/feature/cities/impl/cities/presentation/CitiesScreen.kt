package ru.ut.testtask.feature.cities.impl.cities.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.isImeVisible
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import org.koin.androidx.compose.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import ru.ut.testtask.core.network.utils.isNetworkException
import ru.ut.testtask.core.ui.component.AppButton
import ru.ut.testtask.core.ui.component.AppSearchField
import ru.ut.testtask.core.ui.theme.AppTheme
import ru.ut.testtask.feature.cities.impl.R
import ru.ut.testtask.feature.cities.impl.cities.presentation.component.CityItem
import ru.ut.testtask.feature.cities.impl.cities.presentation.component.CityItemSkeleton
import ru.ut.testtask.feature.cities.impl.cities.presentation.model.CitiesUiState
import ru.ut.testtask.feature.cities.impl.cities.presentation.model.CityUiModel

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

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun CitiesScreenContent(
    state: CitiesUiState,
    cities: LazyPagingItems<CityUiModel>,
    onQueryChanged: (String) -> Unit,
    onCityClick: (CityUiModel) -> Unit
) {
    val focusManager = LocalFocusManager.current
    val isKeyboardVisible = WindowInsets.isImeVisible

    LaunchedEffect(isKeyboardVisible) {
        if (!isKeyboardVisible) {
            focusManager.clearFocus()
        }
    }

    Scaffold(
        topBar = {
            Text(
                text = stringResource(R.string.cities_list_title),
                textAlign = TextAlign.Center,
                style = AppTheme.typography.screenTitle,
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
                .consumeWindowInsets(padding)
                .fillMaxSize(),
        ) {

            if (cities.loadState.refresh !is LoadState.Error) {
                AppSearchField(
                    value = state.query,
                    onValueChange = onQueryChanged,
                    hint = stringResource(R.string.input_city_name),
                    trailingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.ic_basic_outlined_search),
                            contentDescription = null,
                            modifier = Modifier.size(24.dp),
                        )
                    },
                    modifier = Modifier
                        .padding(
                            horizontal = 16.dp,
                        )
                        .fillMaxWidth(),
                )
            }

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

        is LoadState.Loading    -> {

            FullScreenLoader()
        }

        is LoadState.Error      -> {

            ErrorScreen(
                onRetry = cities::retry,
                isNetworkError = refresh.error.isNetworkException(),
            )
        }

        is LoadState.NotLoading -> {

            if (cities.itemCount == 0) {
                EmptyScreen()
            } else {
                CitiesList(
                    cities = cities,
                    onCityClick = onCityClick
                )
            }
        }
    }
}

@Composable
private fun ErrorScreen(
    isNetworkError: Boolean,
    onRetry: () -> Unit,
) {
    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.ic_processing_loader),
                contentDescription = null,
                modifier = Modifier,
            )

            Spacer(Modifier.size(24.dp))

            Text(
                text = if (isNetworkError) {
                    stringResource(R.string.no_internet_connection_title)
                } else {
                    stringResource(R.string.something_wrong_title)
                },
                textAlign = TextAlign.Center,
                style = AppTheme.typography.largeTitle,
            )

            if (isNetworkError) {

                Spacer(Modifier.size(16.dp))

                Text(
                    text = stringResource(R.string.no_internet_connection_description),
                    textAlign = TextAlign.Center,
                    style = AppTheme.typography.bodySecondary,
                )
            }
        }

        AppButton(
            text = stringResource(R.string.retry_title),
            onClick = onRetry,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
        )
    }
}

@Composable
private fun FullScreenLoader() {
    Column(
        modifier = Modifier.fillMaxSize(),
    ) {
        repeat(4) { index ->
            CityItemSkeleton(
                isLongSkeleton = index % 2 != 0,
                modifier = Modifier
                    .padding(
                        all = 16.dp,
                    )
            )
        }

        Spacer(Modifier.size(12.dp))
    }
}

@Composable
private fun CitiesList(
    cities: LazyPagingItems<CityUiModel>,
    onCityClick: (CityUiModel) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize(),
        contentPadding = PaddingValues(
            horizontal = 16.dp,
            vertical = 8.dp,
        )
    ) {

        items(
            count = cities.itemCount,
            key = cities.itemKey { item -> "${item.id}_${item.hashCode()}" }
        ) { index ->

            val city = cities[index]

            city?.let {

                CityItem(
                    city = city,
                    onClick = onCityClick,
                )

            }
        }

        item(
            key = "PAGING_SERVICE_BLOCK_KEY"
        ) {
            when (val loadState = cities.loadState.append) {
                is LoadState.Error      -> PageError(
                    onRetry = cities::retry,
                    isNetworkError = loadState.error.isNetworkException(),
                )

                is LoadState.Loading    -> PageLoader()

                is LoadState.NotLoading -> Unit
            }
        }
    }
}

@Composable
fun PageError(
    isNetworkError: Boolean,
    onRetry: () -> Unit,
) {
    Column(
        modifier = Modifier
            .padding(
                horizontal = 16.dp,
                vertical = 24.dp,
            )
            .fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = if (isNetworkError) {
                stringResource(R.string.no_internet_connection_title)
            } else {
                stringResource(R.string.something_wrong_title)
            },
            textAlign = TextAlign.Center,
            style = AppTheme.typography.largeTitle,
        )

        Spacer(Modifier.size(24.dp))

        AppButton(
            text = stringResource(R.string.retry_title),
            onClick = onRetry,
            modifier = Modifier
                .height(36.dp),
        )
    }
}

@Composable
fun PageLoader() {
    Column(
        modifier = Modifier.fillMaxSize(),
    ) {
        repeat(2) {
            CityItemSkeleton(
                isLongSkeleton = it % 2 != 0,
                modifier = Modifier
                    .padding(
                        vertical = 16.dp,
                    )
            )
        }

        Spacer(Modifier.size(12.dp))
    }
}

@Composable
private fun EmptyScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.cities_empty_title),
            textAlign = TextAlign.Center,
            style = AppTheme.typography.largeTitle,
        )

        Spacer(Modifier.size(8.dp))

        Text(
            text = stringResource(R.string.cities_empty_description),
            textAlign = TextAlign.Center,
            style = AppTheme.typography.bodySecondary,
        )
    }
}
