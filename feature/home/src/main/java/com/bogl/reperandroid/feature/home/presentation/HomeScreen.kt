package com.bogl.reperandroid.feature.home.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.bogl.reperandroid.core.designsystem.components.BoglPrimaryButton
import com.bogl.reperandroid.feature.home.R

@Composable
fun HomeRoute(
    onRepertoireClick: () -> Unit,
    onStatisticsClick: () -> Unit,
    onPerformanceClick: () -> Unit
) {
    HomeScreen(
        onRepertoireClick = onRepertoireClick,
        onStatisticsClick = onStatisticsClick,
        onPerformanceClick = onPerformanceClick
    )
}

@Composable
private fun HomeScreen(
    onRepertoireClick: () -> Unit,
    onStatisticsClick: () -> Unit,
    onPerformanceClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.home_subtitle),
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = stringResource(R.string.home_subtitle),
            modifier = Modifier.padding(top = 8.dp),
            style = MaterialTheme.typography.bodyMedium
        )

        BoglPrimaryButton(
            text = stringResource(R.string.home_repertoire_button),
            onClick = onRepertoireClick,
            modifier = Modifier.padding(top = 32.dp)
        )

        BoglPrimaryButton(
            text = stringResource(R.string.home_statistics_button),
            onClick = onStatisticsClick,
            modifier = Modifier.padding(top = 12.dp)
        )

        BoglPrimaryButton(
            text = stringResource(R.string.home_performance_button),
            onClick = onPerformanceClick,
            modifier = Modifier.padding(top = 12.dp)
        )
    }
}