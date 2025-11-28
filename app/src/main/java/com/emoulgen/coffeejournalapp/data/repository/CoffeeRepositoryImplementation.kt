package com.emoulgen.coffeejournalapp.data.repository

import android.content.Context
import com.emoulgen.coffeejournalapp.data.local.CoffeeDatabase
import com.emoulgen.coffeejournalapp.domain.model.Coffee
import com.emoulgen.coffeejournalapp.domain.repository.CoffeeRepository

class CoffeeRepositoryImplementation(context: Context): CoffeeRepository {
    val dao = CoffeeDatabase.getInstance(context).dao
    override suspend fun addCoffee(coffee: Coffee) = dao.addCoffee(coffee)

    override suspend fun removeCoffee(coffee: Coffee) = dao.removeCoffee(coffee)

    override suspend fun updateCoffee(coffee: Coffee) = dao.updateCoffee(coffee)

    override fun getAllCoffees() = dao.getAllCoffees()
}