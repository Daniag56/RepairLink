package com.revup.features.miscitas.data.local

import androidx.room3.Embedded
import androidx.room3.Relation
import com.revup.features.miscitas.data.Cita
import com.revup.features.miscoches.data.local.CocheEntity

data class CitaConCoche(
    @Embedded
    val cita: CitaEntity,
    @Relation(parentColumns = ["cocheId"], entityColumns = ["id"])
    val coche: CocheEntity
)

fun CitaConCoche.toModel(): Cita {
    return Cita(
        id = cita.id,
        coche = "${coche.marca} ${coche.modelo}",
        taller = cita.taller,
        fecha = cita.fecha,
        hora = cita.hora,
        motivo = cita.motivo,
        estado = cita.estado
    )
}
