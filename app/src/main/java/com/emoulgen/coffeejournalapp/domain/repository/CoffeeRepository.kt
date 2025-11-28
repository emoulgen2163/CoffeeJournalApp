package com.emoulgen.coffeejournalapp.domain.repository

import androidx.lifecycle.LiveData
import com.emoulgen.coffeejournalapp.domain.model.Coffee

interface CoffeeRepository {

    suspend fun addCoffee(coffee: Coffee)

    suspend fun removeCoffee(coffee: Coffee)

    suspend fun updateCoffee(coffee: Coffee)

    fun getAllCoffees(): LiveData<List<Coffee>>
}