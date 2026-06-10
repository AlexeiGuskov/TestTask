package ru.ut.testtask.feature.cities.impl.cities.presentation.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import ru.ut.testtask.feature.cities.impl.R
import ru.ut.testtask.core.ui.component.shimmerEffect
import ru.ut.testtask.core.ui.theme.AppTheme

@Composable
internal fun CityItemSkeleton(
    isLongSkeleton: Boolean,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_basic_outlined_pin),
            contentDescription = null,
            tint = AppTheme.colors.pinIcon,
            modifier = Modifier.size(24.dp),
        )

        Spacer(Modifier.size(12.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth(if (isLongSkeleton) 0.55f else 0.44f)
                .height(22.dp)
                .clip(RoundedCornerShape(12.dp))
                .shimmerEffect()
        )
    }
}