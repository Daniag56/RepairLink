package com.revup.features.seguimiento.presentation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.revup.R
import com.revup.core.ui.theme.RepairLinkAndroidTheme
import com.revup.core.ui.theme.RepairLinkColors

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun SeguimientoScreenPreview() {
    RepairLinkAndroidTheme {
        SeguimientoContent(
            coche = "Renault Clio 3",
            detalle = "4821 KLM · Talleres Hermanos Ruiz",
            estado = "En reparación",
            onVolver = {}
        )
    }
}

@Composable
fun SeguimientoScreen(
    onVolver: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SeguimientoViewModel = hiltViewModel()
) {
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
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(RepairLinkColors.Bg)
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {

        // CABECERA: VOLVER, COCHE Y ESTADO
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onVolver,
                modifier = Modifier
                    .size(42.dp)
                    .background(
                        color = RepairLinkColors.White,
                        shape = CircleShape
                    )
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_left),
                    contentDescription = "Volver",
                    tint = RepairLinkColors.PetrolBlue,
                    modifier = Modifier.size(19.dp)
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = coche,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = RepairLinkColors.PetrolBlue
                )

                Text(
                    text = detalle,
                    fontSize = 11.sp,
                    color = RepairLinkColors.Muted
                )
            }

            Text(
                text = estado,
                modifier = Modifier
                    .background(
                        color = RepairLinkColors.AccentSoft,
                        shape = RoundedCornerShape(6.dp)
                    )
                    .padding(horizontal = 9.dp, vertical = 6.dp),
                fontSize = 10.sp,
                fontWeight = FontWeight.SemiBold,
                color = RepairLinkColors.AccentDark
            )
        }

        // PESTAÑAS ESTADO Y CHAT
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 18.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = RepairLinkColors.TealSoft
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 0.dp
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .background(
                            color = RepairLinkColors.White,
                            shape = RoundedCornerShape(9.dp)
                        )
                        .padding(vertical = 11.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.comun_estado),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = RepairLinkColors.PetrolBlue
                    )
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(vertical = 11.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.comun_chat),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = RepairLinkColors.Muted
                    )
                }
            }
        }

        // LÍNEA DE SEGUIMIENTO
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {

            // PASO 1: COCHE RECIBIDO
            PasoSeguimiento(
                icono = R.drawable.ic_check,
                titulo = stringResource(R.string.seg_recibido),
                detalle = stringResource(R.string.seg_recibido_detalle),
                colorIcono = RepairLinkColors.White,
                fondoIcono = RepairLinkColors.Success,
                colorLinea = RepairLinkColors.Success,
                mostrarLinea = true
            )

            // PASO 2: REVISIÓN COMPLETADA
            PasoSeguimiento(
                icono = R.drawable.ic_check,
                titulo = stringResource(R.string.seg_revision),
                detalle = stringResource(R.string.seg_revision_detalle),
                colorIcono = RepairLinkColors.White,
                fondoIcono = RepairLinkColors.Success,
                colorLinea = RepairLinkColors.Success,
                mostrarLinea = true
            )

            // PASO 3: PRESUPUESTO ACEPTADO
            PasoSeguimiento(
                icono = R.drawable.ic_check,
                titulo = stringResource(R.string.seg_presupuesto),
                detalle = stringResource(R.string.seg_presupuesto_detalle),
                colorIcono = RepairLinkColors.White,
                fondoIcono = RepairLinkColors.Success,
                colorLinea = RepairLinkColors.Success,
                mostrarLinea = true
            )

            // PASO 4: PIEZAS PEDIDAS
            PasoSeguimiento(
                icono = R.drawable.ic_check,
                titulo = stringResource(R.string.seg_piezas),
                detalle = stringResource(R.string.seg_piezas_detalle),
                colorIcono = RepairLinkColors.White,
                fondoIcono = RepairLinkColors.Success,
                colorLinea = RepairLinkColors.Line,
                mostrarLinea = true
            )

            // PASO ACTUAL: EN REPARACIÓN
            PasoSeguimiento(
                icono = R.drawable.ic_wrench,
                titulo = stringResource(R.string.comun_en_reparacion),
                detalle = stringResource(R.string.seg_en_reparacion_detalle),
                colorIcono = RepairLinkColors.White,
                fondoIcono = RepairLinkColors.OrangePrimary,
                colorLinea = RepairLinkColors.Line,
                mostrarLinea = true,
                destacado = true
            )

            // PASO PENDIENTE: LISTO PARA RECOGER
            PasoSeguimiento(
                icono = R.drawable.ic_flag,
                titulo = stringResource(R.string.seg_listo),
                detalle = stringResource(R.string.seg_listo_detalle),
                colorIcono = RepairLinkColors.Muted,
                fondoIcono = RepairLinkColors.White,
                colorLinea = RepairLinkColors.Line,
                mostrarLinea = false,
                pendiente = true
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        // BOTÓN INFERIOR
        OutlinedButton(
            onClick = {},
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(10.dp),
            border = BorderStroke(
                width = 1.dp,
                color = RepairLinkColors.Ink
            ),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = RepairLinkColors.PetrolBlue
            )
        ) {
            Text(
                text = stringResource(R.string.seg_escribir),
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun PasoSeguimiento(
    icono: Int,
    titulo: String,
    detalle: String,
    colorIcono: Color,
    fondoIcono: Color,
    colorLinea: Color,
    mostrarLinea: Boolean,
    destacado: Boolean = false,
    pendiente: Boolean = false
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(11.dp),
        verticalAlignment = Alignment.Top
    ) {

        // ICONO Y LÍNEA VERTICAL
        Column(
            modifier = Modifier.width(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(width = 28.dp, height = 32.dp)
                    .background(
                        color = fondoIcono,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .then(
                        if (pendiente) {
                            Modifier.border(
                                width = 1.dp,
                                color = RepairLinkColors.Line,
                                shape = RoundedCornerShape(8.dp)
                            )
                        } else {
                            Modifier
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(icono),
                    contentDescription = null,
                    tint = colorIcono,
                    modifier = Modifier.size(16.dp)
                )
            }

            if (mostrarLinea) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(34.dp)
                        .background(colorLinea)
                )
            }
        }

        // TEXTO DEL PASO
        if (destacado) {
            Card(
                modifier = Modifier
                    .weight(1f)
                    .padding(bottom = 8.dp),
                shape = RoundedCornerShape(9.dp),
                border = BorderStroke(
                    width = 1.dp,
                    color = RepairLinkColors.AccentDark
                ),
                colors = CardDefaults.cardColors(
                    containerColor = RepairLinkColors.White
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 0.dp
                )
            ) {
                Column(
                    modifier = Modifier.padding(
                        horizontal = 10.dp,
                        vertical = 9.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Text(
                        text = titulo,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = RepairLinkColors.AccentDark
                    )

                    Text(
                        text = detalle,
                        fontSize = 11.sp,
                        color = RepairLinkColors.Muted,
                        lineHeight = 14.sp
                    )
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(
                        top = 2.dp,
                        bottom = 17.dp
                    ),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = titulo,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (pendiente) {
                        RepairLinkColors.Muted
                    } else {
                        RepairLinkColors.Ink
                    }
                )

                Text(
                    text = detalle,
                    fontSize = 10.sp,
                    color = RepairLinkColors.Muted,
                    lineHeight = 13.sp
                )
            }
        }
    }
}
