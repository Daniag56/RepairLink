package com.revup.features.miscoches.presentation

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.revup.R
import com.revup.core.ui.components.BarraInferior
import com.revup.core.ui.theme.RepairLinkAndroidTheme
import com.revup.core.ui.theme.RepairLinkColors

@Composable
fun MisCochesScreen(
    onAnadirCoche: () -> Unit,
    onVerCoche: () -> Unit,
    onTalleres: () -> Unit,
    onPerfil: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: MisCochesViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MisCochesContent(
        uiState = uiState,
        onAnadirCoche = onAnadirCoche,
        onVerCoche = onVerCoche,
        onTalleres = onTalleres,
        onPerfil = onPerfil,
        onReintentar = { viewModel.cargarCoches() },
        modifier = modifier
    )
}

@Composable
fun MisCochesContent(
    uiState: MisCochesUiState,
    onAnadirCoche: () -> Unit,
    onVerCoche: () -> Unit,
    onTalleres: () -> Unit,
    onPerfil: () -> Unit,
    onReintentar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(RepairLinkColors.Bg)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            // TÍTULO Y BOTÓN AÑADIR
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = stringResource(R.string.comun_mis_coches),
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold,
                        color = RepairLinkColors.PetrolBlue
                    )

                    val coches = if (uiState is MisCochesUiState.Success) {
                        uiState.coches
                    } else {
                        emptyList()
                    }
                    val enTaller = coches.count {
                        it.estado !in listOf("", "COMPLETADO", "CANCELADO")
                    }

                    Text(
                        text = stringResource(R.string.coches_resumen, coches.size, enTaller),
                        fontSize = 12.sp,
                        color = RepairLinkColors.Muted
                    )
                }

                Button(
                    onClick = onAnadirCoche,
                    modifier = Modifier.height(38.dp),
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = RepairLinkColors.PetrolBlue
                    ),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(
                        horizontal = 13.dp,
                        vertical = 5.dp
                    )
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_plus),
                        contentDescription = null,
                        modifier = Modifier.size(15.dp)
                    )

                    Spacer(modifier = Modifier.width(4.dp))

                    Text(
                        text = stringResource(R.string.coches_anadir),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            // LISTA DE COCHES Y ESTADOS
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                when (uiState) {

                    MisCochesUiState.Initial,
                    MisCochesUiState.Loading -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                color = RepairLinkColors.PetrolBlue
                            )
                        }
                    }

                    is MisCochesUiState.Success -> {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(
                                uiState.coches,
                                key = { it.id }
                            ) { coche ->
                                TarjetaCoche(
                                    coche = coche,
                                    onVerEstado = onVerCoche
                                )
                            }
                        }
                    }

                    MisCochesUiState.Empty -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = stringResource(R.string.coches_vacio),
                                color = RepairLinkColors.Muted,
                                fontSize = 14.sp
                            )
                        }
                    }

                    is MisCochesUiState.Error -> {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = uiState.message,
                                color = RepairLinkColors.Ink
                            )

                            Button(
                                onClick = onReintentar,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = RepairLinkColors.PetrolBlue
                                )
                            ) {
                                Text(stringResource(R.string.comun_reintentar))
                            }
                        }
                    }
                }
            }
        }

        BarraInferior(
            seleccionada = "Mis coches",
            onTalleres = onTalleres,
            onMisCoches = {},
            onPerfil = onPerfil
        )
    }
}

@Composable
fun TarjetaCoche(
    coche: CocheUi,
    onVerEstado: () -> Unit,
    modifier: Modifier = Modifier
) {
    val textoEstado = stringResource(
        when (coche.estado) {
            "PENDIENTE" -> R.string.estado_pendiente
            "EN_REVISION" -> R.string.estado_en_revision
            "EN_REPARACION" -> R.string.estado_en_reparacion
            "ESPERANDO_REPUESTOS" -> R.string.estado_esperando_repuestos
            "COMPLETADO" -> R.string.estado_completado
            "CANCELADO" -> R.string.estado_cancelado
            else -> R.string.estado_sin_reparacion
        }
    )

    val colorEstado = when (coche.estado) {
        "EN_REPARACION", "ESPERANDO_REPUESTOS" -> RepairLinkColors.AccentDark
        "EN_REVISION" -> RepairLinkColors.PetrolBlue
        "COMPLETADO" -> RepairLinkColors.Success
        else -> RepairLinkColors.Muted
    }

    val fondoEstado = when (coche.estado) {
        "EN_REPARACION", "ESPERANDO_REPUESTOS" -> RepairLinkColors.AccentSoft
        "EN_REVISION" -> RepairLinkColors.TealSoft
        "COMPLETADO" -> RepairLinkColors.SuccessSoft
        else -> RepairLinkColors.Bg
    }

    val colorProgreso = when (coche.estado) {
        "EN_REPARACION", "ESPERANDO_REPUESTOS" -> RepairLinkColors.OrangePrimary
        "EN_REVISION" -> RepairLinkColors.Secondary
        "COMPLETADO" -> RepairLinkColors.Success
        else -> RepairLinkColors.PetrolBlue
    }

    val progreso = if (coche.pasosTotales > 0) {
        (coche.pasoActual.toFloat() / coche.pasosTotales.toFloat())
            .coerceIn(0f, 1f)
    } else {
        0f
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = RepairLinkColors.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(11.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // ICONO DEL COCHE
            Box(
                modifier = Modifier
                    .size(43.dp)
                    .background(
                        color = RepairLinkColors.TealSoft,
                        shape = RoundedCornerShape(9.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_car),
                    contentDescription = null,
                    tint = RepairLinkColors.Secondary,
                    modifier = Modifier.size(21.dp)
                )
            }

            // INFORMACIÓN DEL COCHE
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {

                // NOMBRE Y ESTADO
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = coche.nombre,
                        modifier = Modifier.weight(1f),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = RepairLinkColors.PetrolBlue
                    )

                    Text(
                        text = textoEstado,
                        modifier = Modifier
                            .background(
                                color = fondoEstado,
                                shape = RoundedCornerShape(50)
                            )
                            .padding(
                                horizontal = 8.dp,
                                vertical = 4.dp
                            ),
                        color = colorEstado,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                // MATRÍCULA
                Text(
                    text = coche.matricula,
                    modifier = Modifier
                        .background(
                            color = RepairLinkColors.Bg,
                            shape = RoundedCornerShape(5.dp)
                        )
                        .padding(
                            horizontal = 7.dp,
                            vertical = 3.dp
                        ),
                    fontSize = 10.sp,
                    color = RepairLinkColors.Ink
                )

                if (coche.estado.isNotEmpty()) {
                    // TALLER
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_wrench),
                            contentDescription = null,
                            tint = RepairLinkColors.Muted,
                            modifier = Modifier.size(12.dp)
                        )

                        Text(
                            text = coche.taller,
                            fontSize = 10.sp,
                            color = RepairLinkColors.Muted
                        )
                    }

                    // DESCRIPCIÓN DEL TRABAJO Y PROGRESO NUMÉRICO
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = coche.paso,
                            modifier = Modifier.weight(1f),
                            fontSize = 11.sp,
                            color = RepairLinkColors.Ink
                        )

                        Spacer(modifier = Modifier.width(5.dp))

                        Text(
                            text = "${coche.pasoActual}/${coche.pasosTotales}",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium,
                            color = RepairLinkColors.Ink
                        )
                    }

                    // BARRA DE PROGRESO
                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                    ) {
                        drawRoundRect(
                            color = RepairLinkColors.Line,
                            cornerRadius = CornerRadius(size.height / 2)
                        )

                        drawRoundRect(
                            color = colorProgreso,
                            size = size.copy(
                                width = size.width * progreso
                            ),
                            cornerRadius = CornerRadius(size.height / 2)
                        )
                    }
                }
            }
        }
    }
}

// PREVIEW PRINCIPAL CON LOS TRES COCHES DEL DISEÑO

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun MisCochesScreenPreview() {
    RepairLinkAndroidTheme {
        MisCochesContent(
            uiState = MisCochesUiState.Success(
                coches = listOf(
                    CocheUi(
                        id = 1,
                        nombre = "Renault Clio 3",
                        matricula = "4821 KLM",
                        taller = "Talleres Hermanos Ruiz",
                        estado = "EN_REPARACION",
                        paso = "Cambio de pastillas y discos",
                        pasoActual = 3,
                        pasosTotales = 4
                    ),
                    CocheUi(
                        id = 2,
                        nombre = "SEAT León",
                        matricula = "7730 HPT",
                        taller = "AutoService Costa",
                        estado = "EN_REVISION",
                        paso = "Diagnóstico en curso",
                        pasoActual = 2,
                        pasosTotales = 4
                    ),
                    CocheUi(
                        id = 3,
                        nombre = "Peugeot 208",
                        matricula = "1596 MXC",
                        taller = "Neumáticos y Frenos Delta",
                        estado = "COMPLETADO",
                        paso = "Ya puedes pasar a recogerlo",
                        pasoActual = 4,
                        pasosTotales = 4
                    )
                )
            ),
            onAnadirCoche = {},
            onVerCoche = {},
            onTalleres = {},
            onPerfil = {},
            onReintentar = {}
        )
    }
}

// PREVIEW INITIAL

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun MisCochesInitialPreview() {
    RepairLinkAndroidTheme {
        MisCochesContent(
            uiState = MisCochesUiState.Initial,
            onAnadirCoche = {},
            onVerCoche = {},
            onTalleres = {},
            onPerfil = {},
            onReintentar = {}
        )
    }
}

// PREVIEW LOADING

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun MisCochesLoadingPreview() {
    RepairLinkAndroidTheme {
        MisCochesContent(
            uiState = MisCochesUiState.Loading,
            onAnadirCoche = {},
            onVerCoche = {},
            onTalleres = {},
            onPerfil = {},
            onReintentar = {}
        )
    }
}

// PREVIEW EMPTY

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun MisCochesEmptyPreview() {
    RepairLinkAndroidTheme {
        MisCochesContent(
            uiState = MisCochesUiState.Empty,
            onAnadirCoche = {},
            onVerCoche = {},
            onTalleres = {},
            onPerfil = {},
            onReintentar = {}
        )
    }
}

// PREVIEW ERROR

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun MisCochesErrorPreview() {
    RepairLinkAndroidTheme {
        MisCochesContent(
            uiState = MisCochesUiState.Error(
                message = "Ha ocurrido un error al cargar los coches"
            ),
            onAnadirCoche = {},
            onVerCoche = {},
            onTalleres = {},
            onPerfil = {},
            onReintentar = {}
        )
    }
}
