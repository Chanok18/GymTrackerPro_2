package com.example.gymtrackerpro.data.model
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "rutinas",
    foreignKeys = [
        ForeignKey(
            entity = Usuario::class,
            parentColumns = ["id"],
            childColumns = ["usuarioId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Rutina(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val usuarioId: Int,
    val nombre: String,
    val grupoMuscular: String = "",
    val series: String = "",
    val repeticiones: String = "",
    val peso: String = "",
    val fecha: String = "",
    val descripcion: String = "" // Mantengo esto por compatibilidad o notas extras
)
