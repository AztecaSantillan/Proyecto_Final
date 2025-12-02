package santillan.diego.pruebas.ui

import android.app.Application
import androidx.room.Room
import santillan.diego.pruebas.data.database.AppDatabaseRutinas

class MyApp : Application() {

    companion object {
        lateinit var db: AppDatabaseRutinas
    }

    override fun onCreate() {
        super.onCreate()
        db = Room.databaseBuilder(
            applicationContext,
            AppDatabaseRutinas::class.java,
            "mis_rutinas_db"
        )
            .fallbackToDestructiveMigration(dropAllTables = true)
            .build()
    }
}

