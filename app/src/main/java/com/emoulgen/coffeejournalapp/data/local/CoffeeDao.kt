package com.emoulgen.coffeejournalapp.data.local

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.emoulgen.coffeejournalapp.domain.model.Coffee

@Dao
interface CoffeeDao {

    @Insert
    suspend fun addCoffee(coffee: Coffee)

    @Delete
    suspend fun removeCoffee(coffee: Coffee)

    @Update
    suspend fun updateCoffee(coffee: Coffee)

    @Query("SELECT * FROM Coffee")
    fun getAllCoffees(): LiveData<List<Coffee>>
}