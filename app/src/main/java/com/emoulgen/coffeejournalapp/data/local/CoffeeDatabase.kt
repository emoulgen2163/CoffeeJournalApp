package com.emoulgen.coffeejournalapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.emoulgen.coffeejournalapp.domain.model.Coffee

@Database(entities = [Coffee::class], version = 2)
abstract class CoffeeDatabase: RoomDatabase() {

    abstract val dao: CoffeeDao

    companion object{
        private var INSTANCE: CoffeeDatabase? = null

        fun getInstance(context: Context): CoffeeDatabase{
            synchronized (this) {
                val instance = INSTANCE ?: Room.databaseBuilder(context.applicationContext, CoffeeDatabase::class.java, "coffee_db").build()

                INSTANCE = instance

                return instance
            }
        }
    }
}