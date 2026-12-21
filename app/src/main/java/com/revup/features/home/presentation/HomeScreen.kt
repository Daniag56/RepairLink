
package com.revup.features.home.presentation

import com.revup.core.ui.components.BarraInferior
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.revup.core.ui.theme.RepairLinkAndroidTheme
import androidx.compose.ui.res.stringResource
import com.revup.R

@Composable
fun HomeScreen(
    onTalleres: () -> Unit,
    onMisCoches: () -> Unit,
    onPerfil: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Column {
            Text(stringResource(R.string.home_titulo))

            Button(onClick = { onMisCoches() }) {
                Text(stringResource(R.string.home_reparaciones))
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        BarraInferior(
            seleccionada = "",
            onTalleres = onTalleres,
            onMisCoches = onMisCoches,
            onPerfil = onPerfil
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun HomeScreenPreview() {
    RepairLinkAndroidTheme {
        HomeScreen(onTalleres = {}, onMisCoches = {}, onPerfil = {})
    }
}