package com.example.starswars.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.starswars.data.model.People
import com.example.starswars.data.dao.PeopleDAO
import com.example.starswars.data.local.ListConverter
import com.example.starswars.data.local.DateConverter
import kotlinx.coroutines.runBlocking
import java.time.LocalDateTime
import java.util.concurrent.Executors

@Database(
    version = 9,
    entities = [People::class],
    exportSchema = false
)
@TypeConverters(value = [DateConverter::class])
abstract class StarsWarsDatabase: RoomDatabase() {
    abstract fun getPeopleDAO(): PeopleDAO


    companion object {
        /**
         * La variable se guarda en memoria. Cualquier cambio realizado en la variable por un hilo
         * se refleja de inmediado y es visible al resto de hilos. No hay copias antiguas o nulas.
         */
        @Volatile
        private var INSTANCE: StarsWarsDatabase? = null

        fun getDatabase(context: Context): StarsWarsDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    StarsWarsDatabase::class.java,
                    "starswars_database.db"
                )
                    // 2. CAMBIO IMPORTANTE: Permitir migración destructiva
                    // Si la versión del dispositivo es menor que la versión del código (2),
                    // y no hay una migración manual definida, Room borrará la base de datos
                    // y la creará de nuevo.
                    .fallbackToDestructiveMigration()
                    // Callback para pre-poblar la base de datos
                    .addCallback(object : Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            // Se utiliza un executor para realizar la inserción en un hilo de fondo
                            //Las tareas se ejecutan de forma secuencial en un hilo/s
                            Executors.newSingleThreadExecutor().execute {
                                INSTANCE?.let { database ->
                                    prepopulateDatabase(database)
                                }
                            }
                        }
                    })
                    .build()
                INSTANCE = instance
                instance
            }
        }
        fun prepopulateDatabase(database: StarsWarsDatabase) {
            val peopleDao = database.getPeopleDAO()

            runBlocking{
                peopleDao.insert(People(name = "Luke Skywalker", gender = "Masculino", birth_date = LocalDateTime.now(), eye_color = "Azul", hair_color = "Rubio", skin_color = "Claro", height = 172, mass = 77, is_inmortal = false, homeworld = 1))
                peopleDao.insert(People(name = "Leia Organa", gender = "Femenino", birth_date = LocalDateTime.now(), eye_color = "Marrón", hair_color = "Castaño", skin_color = "Claro", height = 150, mass = 49, is_inmortal = false, homeworld = 2))
                peopleDao.insert(People(name = "Chewbacca", gender = "Masculino", birth_date = LocalDateTime.now(), eye_color = "Azul", hair_color = "Marrón", skin_color = "Cubierto de pelo", height = 228, mass = 112, is_inmortal = false, homeworld = 2))
                peopleDao.insert(People(name = "Yoda", gender = "Masculino", birth_date = LocalDateTime.now(), eye_color = "Verde", hair_color = "Blanco", skin_color = "Verde", height = 66, mass = 17, is_inmortal = true, homeworld = 28))
                peopleDao.insert(People(name = "Darth Vader", gender = "Masculino", birth_date = LocalDateTime.now(), eye_color = "Amarillo", hair_color = "Ninguno", skin_color = "Pálido", height = 202, mass = 136, is_inmortal = false, homeworld = 1))
                peopleDao.insert(People(name = "Obi-Wan Kenobi", gender = "Masculino", birth_date = LocalDateTime.now(), eye_color = "Azul-Gris", hair_color = "Rubio", skin_color = "Claro", height = 182, mass = 77, is_inmortal = false, homeworld = 20))
                peopleDao.insert(People(name = "Han Solo", gender = "Masculino", birth_date = LocalDateTime.now(), eye_color = "Marrón", hair_color = "Castaño", skin_color = "Claro", height = 180, mass = 80, is_inmortal = false, homeworld = 22))
                peopleDao.insert(People(name = "Padmé Amidala", gender = "Femenino", birth_date = LocalDateTime.now(), eye_color = "Marrón", hair_color = "Castaño", skin_color = "Claro", height = 165, mass = 45, is_inmortal = false, homeworld = 8))
                peopleDao.insert(People(name = "R2-D2", gender = "n/a", birth_date = LocalDateTime.now(), eye_color = "Rojo", hair_color = "n/a", skin_color = "Blanco, Azul", height = 96, mass = 32, is_inmortal = false, homeworld = 8))
            }
        }
    }
}