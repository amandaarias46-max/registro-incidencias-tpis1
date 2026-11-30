

package com.example.registroincidencias

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class IncidenciaViewModel(
    private val dao: IncidenciaDao
) : ViewModel() {

    var titulo by mutableStateOf("")
        private set

    var descripcion by mutableStateOf("")
        private set

    var prioridad by mutableStateOf("Media")
        private set

    val incidencias = dao.listar().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun actualizarTitulo(valor: String) {
        titulo = valor
    }

    fun actualizarDescripcion(valor: String) {
        descripcion = valor
    }

    fun actualizarPrioridad(valor: String) {
        prioridad = valor
    }

    fun guardarIncidencia() {
        if (titulo.isBlank() || descripcion.isBlank()) return

        viewModelScope.launch {
            dao.insertar(
                Incidencia(
                    titulo = titulo,
                    descripcion = descripcion,
                    prioridad = prioridad
                )
            )

            limpiarFormulario()
        }
    }

    fun limpiarFormulario() {
        titulo = ""
        descripcion = ""
        prioridad = "Media"
    }
}
