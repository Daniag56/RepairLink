package com.revup.core.data.local

import com.revup.features.miscitas.data.local.CitaDao
import com.revup.features.miscitas.data.local.CitaEntity
import com.revup.features.miscoches.data.local.CocheDao
import com.revup.features.miscoches.data.local.CocheEntity
import javax.inject.Inject

class DatosDeEjemplo @Inject constructor(
    private val cocheDao: CocheDao,
    private val citaDao: CitaDao
) {
    private val coches = listOf(
        CocheEntity(
            id = 1,
            marca = "Renault",
            modelo = "Clio 3",
            matricula = "4821 KLM",
            numeroBastidor = "VF1BR0E0H38215476",
            taller = "Talleres Hermanos Ruiz",
            estado = "En reparación",
            paso = "Cambio de pastillas y discos",
            pasoActual = 5,
            pasosTotales = 6
        ),
        CocheEntity(
            id = 2,
            marca = "SEAT",
            modelo = "León",
            matricula = "7730 HPT",
            numeroBastidor = "VSSZZZ5FZJR104382",
            taller = "AutoService Costa",
            estado = "En revisión",
            paso = "Diagnóstico en curso",
            pasoActual = 2,
            pasosTotales = 6
        ),
        CocheEntity(
            id = 3,
            marca = "Peugeot",
            modelo = "208",
            matricula = "1596 MXC",
            numeroBastidor = "VF3UPHNS0KS193842",
            taller = "Neumáticos y Frenos Delta",
            estado = "Listo para recoger",
            paso = "Ya puedes pasar a recogerlo",
            pasoActual = 6,
            pasosTotales = 6
        )
    )

    private val citas = listOf(
        CitaEntity(
            id = 1,
            cocheId = 1,
            taller = "Talleres Hermanos Ruiz",
            fecha = "2026-10-08",
            hora = "10:30",
            motivo = "Revisión",
            estado = "Pendiente de confirmar"
        ),
        CitaEntity(
            id = 2,
            cocheId = 2,
            taller = "AutoService Costa",
            fecha = "2026-10-12",
            hora = "16:30",
            motivo = "Revisión",
            estado = "Confirmada"
        ),
        CitaEntity(
            id = 3,
            cocheId = 3,
            taller = "Neumáticos y Frenos Delta",
            fecha = "2026-10-02",
            hora = "09:00",
            motivo = "Neumáticos",
            estado = "Completada"
        )
    )

    suspend fun guardarSiFaltan() {
        if (cocheDao.count() == 0) {
            cocheDao.insert(coches)
            citaDao.insert(citas)
        }
    }
}
