
package com.example.registroincidencias

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class IncidenciaViewModel : ViewModel() {

    var titulo by mutableStateOf("")
        private set

    var prioridad by mutableStateOf("Media")
        private set

    fun actualizarTitulo(valor: String) {
        titulo = valor
    }

    fun actualizarPrioridad(valor: String) {
        prioridad = valor
    }

    fun limpiarFormulario() {
        titulo = ""
        prioridad = "Media"
    }
}
