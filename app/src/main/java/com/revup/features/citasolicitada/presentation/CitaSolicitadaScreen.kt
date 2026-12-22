package com.revup.features.citasolicitada.presentation

import androidx.compose.material3.CardDefaults
import androidx.compose.foundation.shape.CircleShape
import com.revup.core.ui.theme.RepairLinkColors
import androidx.compose.foundation.layout.size
import androidx.compose.ui.res.painterResource
import androidx.compose.material3.Icon
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.revup.core.ui.theme.RepairLinkAndroidTheme
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.revup.R

@Composable
fun CitaSolicitadaScreen(
    onVerMisCitas: () -> Unit,
    onVolverInicio: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CitaSolicitadaViewModel = hiltViewModel()
) {
    val taller by viewModel.taller.collectAsStateWithLifecycle()
    val dia by viewModel.dia.collectAsStateWithLifecycle()
    val hora by viewModel.hora.collectAsStateWithLifecycle()
    val vehiculo by viewModel.vehiculo.collectAsStateWithLifecycle()
    val motivo by viewModel.motivo.collectAsStateWithLifecycle()

    CitaSolicitadaContent(
        taller = taller,
        dia = dia,
        hora = hora,
        vehiculo = vehiculo,
        motivo = motivo,
        onVerMisCitas = onVerMisCitas,
        onVolverInicio = onVolverInicio,
        modifier = modifier
    )
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun CitaSolicitadaScreenPreview() {
    RepairLinkAndroidTheme {
        CitaSolicitadaContent(
            taller = "Talleres Hermanos Ruiz",
            dia = "Jueves 8 de octubre",
            hora = "10:30",
            vehiculo = "Renault Clio 3",
            motivo = "Revisión",
            onVerMisCitas = {},
            onVolverInicio = {}
        )
    }
}

@Composable
fun CitaSolicitadaContent(
    taller: String,
    dia: String,
    hora: String,
    vehiculo: String,
    motivo: String,
    onVerMisCitas: () -> Unit,
    onVolverInicio: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        Card(
            shape = CircleShape,
            colors = CardDefaults.cardColors(
                containerColor = RepairLinkColors.SuccessSoft
            )
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_check),
                contentDescription = null,
                tint = RepairLinkColors.Success,
                modifier = Modifier.padding(24.dp).size(48.dp)
            )
        }

        Text(stringResource(R.string.cita_solicitada), fontSize = 26.sp, fontWeight = FontWeight.Bold)

        Text(
            stringResource(R.string.cita_confirmara, taller),
            fontSize = 14.sp,
            textAlign = TextAlign.Center
        )

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FilaDato(nombre = stringResource(R.string.cita_taller), valor = taller)
                FilaDato(nombre = stringResource(R.string.cita_dia), valor = dia)
                FilaDato(nombre = stringResource(R.string.cita_hora), valor = hora)
                FilaDato(nombre = stringResource(R.string.comun_vehiculo), valor = vehiculo)
                FilaDato(nombre = stringResource(R.string.cita_motivo), valor = motivo)
                Text(stringResource(R.string.cita_pendiente), fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { onVerMisCitas() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.cita_ver_mis_citas), fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        OutlinedButton(
            onClick = { onVolverInicio() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.cita_volver_inicio), fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun FilaDato(
    nombre: String,
    valor: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = nombre, fontSize = 14.sp)
        Text(text = valor, fontSize = 14.sp, fontWeight = FontWeight.Bold)
    }
}
