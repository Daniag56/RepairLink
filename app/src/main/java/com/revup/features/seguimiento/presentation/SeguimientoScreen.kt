package com.revup.features.seguimiento.presentation

import androidx.compose.material3.Icon
import androidx.compose.ui.res.painterResource
import com.revup.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.revup.core.ui.theme.RepairLinkAndroidTheme
import androidx.compose.ui.res.stringResource

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun SeguimientoScreenPreview(){
    RepairLinkAndroidTheme() {
        SeguimientoContent(
            coche = "Renault Clio 3",
            detalle = "4821KM - TALLER Hermano Ruiz",
            estado = "En reparacion",
            onVolver = {}
        )
    }
}

@Composable
fun SeguimientoScreen(
    onVolver: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SeguimientoViewModel = hiltViewModel()
){
    SeguimientoContent(
        coche = viewModel.coche,
        detalle = viewModel.detalle,
        estado = viewModel.estado,
        onVolver = onVolver,
        modifier = modifier
    )
}

@Composable
fun SeguimientoContent(
    coche: String,
    detalle: String,
    estado: String,
    onVolver: () -> Unit,
    modifier: Modifier = Modifier
){
    Scaffold(
        modifier = modifier.fillMaxSize()
    ) {innerPadding -> Column(
        modifier = Modifier.consumeWindowInsets(innerPadding)
            .padding(innerPadding)
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.SpaceBetween
    )  {
        Column(modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ){
                Button(onClick = { onVolver() }) { Icon(painter = painterResource(R.drawable.ic_left), contentDescription = null)}
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)){
                    Text(text = coche, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text(text = detalle, fontSize = 12.sp)
                }
                Card {
                    Text(text = estado, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp))
                }
            }
            Card(modifier = Modifier.fillMaxWidth()){
                Row(
                    modifier = Modifier.fillMaxWidth().padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ){
                    Button(onClick = {}, modifier = Modifier.weight(1f)) {
                        Text(stringResource(R.string.comun_estado), fontWeight = FontWeight.Bold)
                    }
                    Button(onClick = { },modifier = Modifier.weight(1f)) {
                        Text(stringResource(R.string.comun_chat), fontWeight = FontWeight.Bold)
                    }
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                PasoSeguimiento("✓", stringResource(R.string.seg_recibido), stringResource(R.string.seg_recibido_detalle))
                PasoSeguimiento("✓", stringResource(R.string.seg_revision), stringResource(R.string.seg_revision_detalle))
                PasoSeguimiento("✓", stringResource(R.string.seg_presupuesto), stringResource(R.string.seg_presupuesto_detalle))
                PasoSeguimiento("✓", stringResource(R.string.seg_piezas), stringResource(R.string.seg_piezas_detalle))

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically){
                    IconoPaso("🔧")
                    Card(modifier = Modifier.weight(1f)) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(stringResource(R.string.comun_en_reparacion), fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            Text(stringResource(R.string.seg_en_reparacion_detalle), fontSize = 14.sp)
                        }
                    }
                }
                PasoSeguimiento("⚑", stringResource(R.string.seg_listo), stringResource(R.string.seg_listo_detalle))
            }
        }
        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.seg_escribir), fontSize = 16.sp)}
    }}
}

@Composable
fun IconoPaso(
    icono: String
){
    Card {
        Text(
            text = icono,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 8.dp,vertical = 4.dp)
        )
    }
}
@Composable
fun PasoSeguimiento(
    icono: String,
    titulo: String,
    detalle: String
){
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconoPaso(icono)
        Column{
            Text(text = titulo, fontSize = 16.sp, fontWeight =  FontWeight.Bold)
            Text(text = detalle, fontSize = 14.sp)
        }
    }
}