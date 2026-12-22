package com.revup.features.talleres.presentation

import android.Manifest
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState
import com.revup.R
import com.revup.core.ui.components.BarraInferior
import com.revup.core.ui.theme.RepairLinkAndroidTheme
import com.revup.core.ui.theme.RepairLinkColors

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun TalleresScreen(
    onVerTaller: (Int, String) -> Unit,
    onTalleres: () -> Unit,
    onMisCoches: () -> Unit,
    onPerfil: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: TalleresViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val permisosUbicacion = rememberMultiplePermissionsState(
        listOf(
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.ACCESS_FINE_LOCATION
        )
    )

    TalleresContent(
        uiState = uiState,
        ubicacionConcedida = permisosUbicacion.allPermissionsGranted,
        onPedirUbicacion = {
            if (!permisosUbicacion.allPermissionsGranted) {
                permisosUbicacion.launchMultiplePermissionRequest()
            }
        },
        onVerTaller = onVerTaller,
        onTalleres = onTalleres,
        onMisCoches = onMisCoches,
        onPerfil = onPerfil,
        onReintentar = { viewModel.cargarTalleres() },
        modifier = modifier
    )
}

@Composable
fun TalleresContent(
    uiState: TalleresUiState,
    ubicacionConcedida: Boolean,
    onPedirUbicacion: () -> Unit,
    onVerTaller: (Int, String) -> Unit,
    onTalleres: () -> Unit,
    onMisCoches: () -> Unit,
    onPerfil: () -> Unit,
    onReintentar: () -> Unit,
    modifier: Modifier = Modifier
) {
    var categoriaSeleccionada by remember {
        mutableStateOf("Todos")
    }

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = stringResource(R.string.talleres_titulo),
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = RepairLinkColors.Ink
            )

            Row(
                modifier = Modifier
                    .clickable(onClick = onPedirUbicacion),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_pin),
                    contentDescription = null,
                    tint = RepairLinkColors.Secondary,
                    modifier = Modifier.size(14.dp)
                )

                Text(
                    text = if (ubicacionConcedida) {
                        "Tu ubicación · Ubicación activada"
                    } else {
                        "Tu ubicación · Cerca de ti"
                    },
                    fontSize = 12.sp,
                    color = RepairLinkColors.Muted
                )
            }

            // Barra de búsqueda con filtros dentro
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = RepairLinkColors.White,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .border(
                        width = 1.dp,
                        color = RepairLinkColors.Line,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(5.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_search),
                    contentDescription = null,
                    tint = RepairLinkColors.Muted,
                    modifier = Modifier.padding(start = 10.dp).size(18.dp)
                )

                Text(
                    text = stringResource(R.string.talleres_buscar),
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 8.dp),
                    fontSize = 14.sp,
                    color = RepairLinkColors.Muted
                )

                IconButton(
                    onClick = {},
                    modifier = Modifier
                        .size(44.dp)
                        .background(
                            color = RepairLinkColors.PetrolBlue,
                            shape = RoundedCornerShape(9.dp)
                        )
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_filter),
                        contentDescription = null,
                        tint = RepairLinkColors.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            // Categorías ovaladas y desplazables
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(
                    "Todos",
                    "Mecánica",
                    "Neumáticos"
                ).forEach { categoria ->
                    val seleccionado = categoriaSeleccionada == categoria

                    FilterChip(
                        selected = seleccionado,
                        onClick = {
                            categoriaSeleccionada = categoria
                        },
                        label = {
                            Text(
                                text = categoria,
                                color = if (seleccionado) {
                                    RepairLinkColors.White
                                } else {
                                    RepairLinkColors.Black
                                },
                                fontSize = 13.sp
                            )
                        },
                        shape = RoundedCornerShape(50),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = RepairLinkColors.PetrolBlue,
                            containerColor = RepairLinkColors.White,
                            selectedLabelColor = RepairLinkColors.White,
                            labelColor = RepairLinkColors.Black
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = seleccionado,
                            borderColor = RepairLinkColors.Line,
                            selectedBorderColor = RepairLinkColors.PetrolBlue
                        )
                    )
                }
            }

            // Estados de la pantalla
            when (uiState) {
                is TalleresUiState.Initial -> {
                    CircularProgressIndicator()
                }

                is TalleresUiState.Loading -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                is TalleresUiState.Success -> {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        uiState.talleres.forEach { taller ->
                            TallerCard(
                                taller = taller,
                                onVerTaller = { onVerTaller(taller.id, taller.nombre)}
                            )
                        }
                    }
                }

                is TalleresUiState.Empty -> {
                    Text(
                        text = stringResource(R.string.talleres_vacio),
                        fontSize = 16.sp
                    )
                }

                is TalleresUiState.Error -> {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = uiState.message,
                            fontSize = 16.sp
                        )

                        Button(onClick = onReintentar) {
                            Text(stringResource(R.string.comun_reintentar))
                        }
                    }
                }
            }
        }

        BarraInferior(
            seleccionada = "Talleres",
            onTalleres = onTalleres,
            onMisCoches = onMisCoches,
            onPerfil = onPerfil
        )
    }
}

@Composable
fun TallerCard(
    taller: TallerUi,
    onVerTaller: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (taller.destacado) {

        // TARJETA DESTACADA
        Card(
            modifier = modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            border = androidx.compose.foundation.BorderStroke(
                width = 1.5.dp,
                color = RepairLinkColors.OrangePrimary
            ),
            colors = CardDefaults.cardColors(
                containerColor = RepairLinkColors.White
            )
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {

                // CABECERA AZUL PETRÓLEO
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp)
                        .background(RepairLinkColors.PetrolBlue)
                        .padding(14.dp)
                ) {
                    // Etiqueta naranja arriba a la izquierda
                    Row(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .background(
                                color = RepairLinkColors.OrangePrimary,
                                shape = RoundedCornerShape(50)
                            )
                            .padding(
                                horizontal = 11.dp,
                                vertical = 5.dp
                            ),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_star),
                            contentDescription = null,
                            tint = RepairLinkColors.PetrolBlue,
                            modifier = Modifier.size(12.dp)
                        )

                        Text(
                            text = stringResource(R.string.talleres_destacado),
                            color = RepairLinkColors.PetrolBlue,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Herramienta dentro del círculo a la derecha
                    Box(
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .size(52.dp)
                            .background(
                                color = RepairLinkColors.Secondary,
                                shape = RoundedCornerShape(50)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_wrench),
                            contentDescription = null,
                            tint = RepairLinkColors.White,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                // CUERPO BLANCO DE LA TARJETA
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = taller.nombre,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = RepairLinkColors.PetrolBlue
                    )

                    // Valoración, reseñas y distancia
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_star),
                            contentDescription = null,
                            tint = RepairLinkColors.OrangePrimary,
                            modifier = Modifier.size(14.dp)
                        )

                        Spacer(modifier = Modifier.width(4.dp))

                        Text(
                            text = taller.valoracion.toString().replace(".", ","),
                            color = RepairLinkColors.Black,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = " (${taller.numeroResenas}) · ${taller.distancia}" +
                                    if (taller.direccion.isNotBlank()) {
                                        " · ${taller.direccion}"
                                    } else {
                                        ""
                                    },
                            color = RepairLinkColors.Muted,
                            fontSize = 11.sp
                        )
                    }

                    // Servicios
                    if (taller.servicios.isNotEmpty()) {
                        Row(
                            modifier = Modifier.horizontalScroll(
                                rememberScrollState()
                            ),
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            taller.servicios.forEach { servicio ->
                                Text(
                                    text = servicio,
                                    modifier = Modifier
                                        .background(
                                            color = RepairLinkColors.TealSoft,
                                            shape = RoundedCornerShape(6.dp)
                                        )
                                        .padding(
                                            horizontal = 8.dp,
                                            vertical = 4.dp
                                        ),
                                    color = RepairLinkColors.Muted,
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }

                    // Disponibilidad y botón en la misma fila
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.weight(1f),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_clock),
                                contentDescription = null,
                                tint = RepairLinkColors.Success,
                                modifier = Modifier.size(14.dp)
                            )

                            Text(
                                text = taller.disponibilidad,
                                color = RepairLinkColors.Success,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }

                        Button(
                            onClick = onVerTaller,
                            modifier = Modifier.height(42.dp),
                            shape = RoundedCornerShape(10.dp),
                            contentPadding = PaddingValues(
                                horizontal = 14.dp,
                                vertical = 6.dp
                            ),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = RepairLinkColors.PetrolBlue
                            )
                        ) {
                            Text(
                                text = stringResource(
                                    R.string.talleres_ver_calendario
                                ),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
        }

    } else {

        // TARJETA NORMAL, MÁS COMPACTA
        Card(
            modifier = modifier
                .fillMaxWidth()
                .clickable(onClick = onVerTaller),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = RepairLinkColors.White
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Icono de herramienta
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .background(
                            color = RepairLinkColors.TealSoft,
                            shape = RoundedCornerShape(10.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_wrench),
                        contentDescription = null,
                        tint = RepairLinkColors.Secondary,
                        modifier = Modifier.size(25.dp)
                    )
                }

                // Información
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = taller.nombre,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = RepairLinkColors.PetrolBlue
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_star),
                            contentDescription = null,
                            tint = RepairLinkColors.OrangePrimary,
                            modifier = Modifier.size(13.dp)
                        )

                        Spacer(modifier = Modifier.width(3.dp))

                        Text(
                            text = taller.valoracion.toString().replace(".", ","),
                            color = RepairLinkColors.Black,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = " (${taller.numeroResenas}) · ${taller.distancia}",
                            color = RepairLinkColors.Muted,
                            fontSize = 11.sp
                        )
                    }

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_clock),
                            contentDescription = null,
                            tint = RepairLinkColors.Success,
                            modifier = Modifier.size(13.dp)
                        )

                        Text(
                            text = taller.disponibilidad,
                            color = RepairLinkColors.Success,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                // Flecha de la tarjeta
                Icon(
                    painter = painterResource(R.drawable.ic_right),
                    contentDescription = null,
                    tint = RepairLinkColors.Muted,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TalleresScreenPreview() {
    RepairLinkAndroidTheme {
        TalleresContent(
            uiState = TalleresUiState.Success(
                talleres = listOf(
                    TallerUi(
                        id = 1,
                        nombre = "Talleres Hermanos Ruiz",
                        destacado = true,
                        valoracion = 4.9,
                        numeroResenas = 312,
                        distancia = "0,8 km",
                        direccion = "C/ Ejemplo 12",
                        servicios = listOf(
                            "Mecánica",
                            "Frenos",
                            "ITV",
                            "Aceite"
                        ),
                        disponibilidad = "Hoy · 16:30"
                    ),
                    TallerUi(
                        id = 2,
                        nombre = "AutoService Costa",
                        destacado = false,
                        valoracion = 4.8,
                        numeroResenas = 204,
                        distancia = "1,2 km",
                        direccion = "",
                        servicios = emptyList(),
                        disponibilidad = "Mañana · 09:00"
                    ),
                    TallerUi(
                        id = 3,
                        nombre = "Neumáticos y Frenos Delta",
                        destacado = false,
                        valoracion = 4.7,
                        numeroResenas = 158,
                        distancia = "2,1 km",
                        direccion = "",
                        servicios = emptyList(),
                        disponibilidad = "Hoy · 18:00"
                    )
                )
            ),
            ubicacionConcedida = false,
            onPedirUbicacion = {},
            onVerTaller = { _, _ ->},
            onTalleres = {},
            onMisCoches = {},
            onPerfil = {},
            onReintentar = {}
        )
    }
}

@Preview(showBackground = true, name = "Talleres - Initial")
@Composable
fun TalleresInitialPreview() {
    RepairLinkAndroidTheme {
        TalleresContent(
            uiState = TalleresUiState.Initial,
            ubicacionConcedida = false,
            onPedirUbicacion = {},
            onVerTaller = { _, _ ->},
            onTalleres = {},
            onMisCoches = {},
            onPerfil = {},
            onReintentar = {}
        )
    }
}

@Preview(showBackground = true, name = "Talleres - Loading")
@Composable
fun TalleresLoadingPreview() {
    RepairLinkAndroidTheme {
        TalleresContent(
            uiState = TalleresUiState.Loading,
            ubicacionConcedida = false,
            onPedirUbicacion = {},
            onVerTaller = { _, _ ->},
            onTalleres = {},
            onMisCoches = {},
            onPerfil = {},
            onReintentar = {}
        )
    }
}

@Preview(showBackground = true, name = "Talleres - Empty")
@Composable
fun TalleresEmptyPreview() {
    RepairLinkAndroidTheme {
        TalleresContent(
            uiState = TalleresUiState.Empty,
            ubicacionConcedida = false,
            onPedirUbicacion = {},
            onVerTaller = { _, _ -> },
            onTalleres = {},
            onMisCoches = {},
            onPerfil = {},
            onReintentar = {}
        )
    }
}

@Preview(showBackground = true, name = "Talleres - Error")
@Composable
fun TalleresErrorPreview() {
    RepairLinkAndroidTheme {
        TalleresContent(
            uiState = TalleresUiState.Error(
                message = "No se pudieron cargar los talleres"
            ),
            ubicacionConcedida = false,
            onPedirUbicacion = {},
            onVerTaller = { _, _ -> },
            onTalleres = {},
            onMisCoches = {},
            onPerfil = {},
            onReintentar = {}
        )
    }
}
