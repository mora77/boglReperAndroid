package com.bogl.reperandroid.feature.repertoire.presentation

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
import com.bogl.reperandroid.feature.repertoire.R

@Composable
fun RepertoireRoute(
    onBackClick: () -> Unit
) {
    RepertoireScreen(
        onBackClick = onBackClick
    )
}

@Composable
private fun RepertoireScreen(
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.repertoire_title),
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = stringResource(R.string.repertoire_subtitle),
            modifier = Modifier.padding(top = 8.dp),
            style = MaterialTheme.typography.bodyMedium
        )

        BoglPrimaryButton(
            text = stringResource(R.string.repertoire_back_button),
            onClick = onBackClick,
            modifier = Modifier.padding(top = 32.dp)
        )
    }
}