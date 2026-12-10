
package com.revup.features.home.presentation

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

        NavigationBar {

            NavigationBarItem(
                selected = false,
                onClick = { onTalleres() },
                icon = { Text("🔧") },
                label = { Text(stringResource(R.string.comun_talleres)) }
            )

            NavigationBarItem(
                selected = false,
                onClick = { onMisCoches() },
                icon = { Text("🚗") },
                label = { Text(stringResource(R.string.comun_mis_coches)) }
            )

            NavigationBarItem(
                selected = false,
                onClick = { onPerfil() },
                icon = { Text("👤") },
                label = { Text(stringResource(R.string.comun_perfil)) }
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun HomeScreenPreview() {
    RepairLinkAndroidTheme {
        HomeScreen(onTalleres = {}, onMisCoches = {}, onPerfil = {})
    }
}