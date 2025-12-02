package santillan.diego.pruebas.ui.viewmodels

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import santillan.diego.pruebas.data.Ejercicio
import santillan.diego.pruebas.data.Rutina
import santillan.diego.pruebas.data.database.AppDatabase
import santillan.diego.pruebas.data.database.AppDatabaseRutinas

class SelectorEViewModel(
    private val db: AppDatabaseRutinas,
    private val fecha: String
) : ViewModel() {

    val listaRutina = mutableStateListOf<Rutina>()

    fun guardarEjercicios(ejercicios: List<String>) {
        viewModelScope.launch {
            ejercicios.forEach { ejercicio ->
                db.rutinaDao().insertRutina(
                    Rutina(fecha = fecha, ejercicio = ejercicio)
                )
            }
            cargarRutina()
        }
    }

    fun cargarRutina() {
        viewModelScope.launch {
            val rutina = db.rutinaDao().getRutinasByFecha(fecha)
            listaRutina.clear()
            listaRutina.addAll(rutina)
        }
    }
}