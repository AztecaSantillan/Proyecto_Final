package santillan.diego.pruebas.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.*

@Dao
interface RutinaDao {

    @Insert
    suspend fun insertRutina(rutina: Rutina)

    @Query("SELECT * FROM rutina_table WHERE fecha = :fecha")
    suspend fun getRutinasByFecha(fecha: String): List<Rutina>
}

@Dao
interface EjercicioDao {

    @Insert
    suspend fun insertar(ejercicio: Ejercicio)

    @Query("SELECT * FROM ejercicios")
    suspend fun obtenerTodos(): List<Ejercicio>
}

