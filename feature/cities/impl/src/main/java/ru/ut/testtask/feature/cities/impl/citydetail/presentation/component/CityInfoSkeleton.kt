package ru.ut.testtask.feature.cities.impl.citydetail.presentation.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import ru.ut.testtask.core.ui.component.shimmerEffect

@Composable
internal fun CityInfoSkeleton(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth(),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.27f)
                .height(20.dp)
                .clip(RoundedCornerShape(12.dp))
                .shimmerEffect()
        )

        Spacer(Modifier.size(6.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth(0.44f)
                .height(20.dp)
                .clip(RoundedCornerShape(12.dp))
                .shimmerEffect()
        )
    }
}
