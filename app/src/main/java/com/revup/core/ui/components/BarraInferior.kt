package com.revup.core.ui.components

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.material3.Icon
import androidx.compose.ui.res.painterResource
import com.revup.R
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.revup.core.ui.theme.RepairLinkAndroidTheme
import androidx.compose.ui.res.stringResource

@Composable
fun BarraInferior(
    seleccionada: String,
    onTalleres: () -> Unit,
    onMisCoches: () -> Unit,
    onPerfil: () -> Unit,
    modifier: Modifier = Modifier
) {
    val inferior = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

    NavigationBar(modifier = modifier.height(64.dp + inferior)) {
            NavigationBarItem(
                selected = seleccionada == "Talleres",
                onClick = { onTalleres() },
                icon = {
                    Icon(
                        painter = painterResource(R.drawable.ic_pin),
                        contentDescription = null
                    )
                },
                label = { Text(stringResource(R.string.comun_talleres)) }
            )

            NavigationBarItem(
                selected = seleccionada == "Mis coches",
                onClick = { onMisCoches() },
                icon = {
                    Icon(
                        painter = painterResource(R.drawable.ic_car_tab),
                        contentDescription = null
                    )
                },
                label = { Text(stringResource(R.string.comun_mis_coches)) }
            )
            NavigationBarItem(
                selected = seleccionada == "Perfil",
                onClick = { onPerfil() },
                icon = {
                    Icon(
                        painter = painterResource(R.drawable.ic_user),
                        contentDescription = null
                    )
                },
                label = { Text(stringResource(R.string.comun_perfil)) }
            )
        }
    }
@Preview(showBackground = true, widthDp = 390)
@Composable
fun BarraInferiorPreview() {
    RepairLinkAndroidTheme {
        BarraInferior(
            seleccionada = "Mis coches",
            onTalleres = {},
            onMisCoches = {},
            onPerfil = {}
        )
    }
}
