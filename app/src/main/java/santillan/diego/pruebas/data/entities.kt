package santillan.diego.pruebas.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ejercicios")
data class Ejercicio(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String
)

@Entity(tableName = "rutina_table")
data class Rutina(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val fecha: String,
    val ejercicio: String
)