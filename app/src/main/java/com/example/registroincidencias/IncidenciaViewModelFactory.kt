
package com.example.registroincidencias

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class IncidenciaViewModelFactory(
    private val dao: IncidenciaDao
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        if (modelClass.isAssignableFrom(IncidenciaViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return IncidenciaViewModel(dao) as T
        }

        throw IllegalArgumentException("ViewModel desconocido")
    }
}
