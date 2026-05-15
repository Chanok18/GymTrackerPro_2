package com.example.gymtrackerpro.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gymtrackerpro.data.model.Rutina
import com.example.gymtrackerpro.data.repository.RutinaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class RutinaViewModel(private val repository: RutinaRepository) : ViewModel() {

    // Estados para el formulario de agregar/editar rutina
    var nombre by mutableStateOf("")
    var grupoMuscular by mutableStateOf("")
    var series by mutableStateOf("")
    var repeticiones by mutableStateOf("")
    var peso by mutableStateOf("")
    var fecha by mutableStateOf("")
    var descripcion by mutableStateOf("")

    // Función para obtener las rutinas de un usuario específico
    fun getRutinas(usuarioId: Int): Flow<List<Rutina>> {
        return repository.obtenerRutinas(usuarioId)
    }

    // Cargar datos para editar
    fun cargarRutina(rutinaId: Int) {
        viewModelScope.launch {
            val rutina = repository.obtenerRutinaPorId(rutinaId)
            if (rutina != null) {
                nombre = rutina.nombre
                grupoMuscular = rutina.grupoMuscular
                series = rutina.series
                repeticiones = rutina.repeticiones
                peso = rutina.peso
                fecha = rutina.fecha
                descripcion = rutina.descripcion
            }
        }
    }

    fun guardarRutina(usuarioId: Int, onComplete: () -> Unit) {
        if (nombre.isBlank()) return
        
        viewModelScope.launch {
            val nuevaRutina = Rutina(
                usuarioId = usuarioId,
                nombre = nombre,
                grupoMuscular = grupoMuscular,
                series = series,
                repeticiones = repeticiones,
                peso = peso,
                fecha = fecha,
                descripcion = descripcion
            )
            repository.insertarRutina(nuevaRutina)
            limpiarCampos()
            onComplete()
        }
    }

    fun actualizarRutina(rutinaId: Int, usuarioId: Int, onComplete: () -> Unit) {
        viewModelScope.launch {
            val rutinaActualizada = Rutina(
                id = rutinaId,
                usuarioId = usuarioId,
                nombre = nombre,
                grupoMuscular = grupoMuscular,
                series = series,
                repeticiones = repeticiones,
                peso = peso,
                fecha = fecha,
                descripcion = descripcion
            )
            repository.actualizarRutina(rutinaActualizada)
            limpiarCampos()
            onComplete()
        }
    }

    fun eliminarRutina(rutina: Rutina) {
        viewModelScope.launch {
            repository.eliminarRutina(rutina)
        }
    }

    fun limpiarCampos() {
        nombre = ""
        grupoMuscular = ""
        series = ""
        repeticiones = ""
        peso = ""
        fecha = ""
        descripcion = ""
    }
}
