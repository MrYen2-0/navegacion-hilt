package com.alilopez.kt_demohilt.features.feature01.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    goToJsonPlaceHolderScreen: () -> Unit,
    goToCounter: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        FilledTonalButton(
            onClick = goToJsonPlaceHolderScreen,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ver Posts")
        }
        Spacer(Modifier.height(12.dp))
        FilledTonalButton(
            onClick = goToCounter,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Contador")
        }
    }
}