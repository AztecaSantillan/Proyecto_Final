package santillan.diego.pruebas.data

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import santillan.diego.pruebas.data.database.AppDatabase

class RutinaViewModel(private val db: AppDatabase): ViewModel() {

    var listaEjercicios = mutableStateListOf<Ejercicio>()
        private set

    fun cargarEjercicios() {
        viewModelScope.launch {
            listaEjercicios.clear()
            listaEjercicios.addAll(db.ejercicioDao().obtenerTodos())
        }
    }
}
