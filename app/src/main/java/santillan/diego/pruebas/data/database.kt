package santillan.diego.pruebas.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import santillan.diego.pruebas.data.Ejercicio
import santillan.diego.pruebas.data.EjercicioDao
import santillan.diego.pruebas.data.Rutina
import santillan.diego.pruebas.data.RutinaDao


@Database(entities = [Ejercicio::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun ejercicioDao(): EjercicioDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}


@Database(entities = [Rutina::class], version = 1, exportSchema = false)
abstract class AppDatabaseRutinas : RoomDatabase() {
    abstract fun rutinaDao(): RutinaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabaseRutinas? = null

        fun getDatabase(context: Context): AppDatabaseRutinas {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabaseRutinas::class.java,
                    "rutina_database"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
            }
        }
    }
}
