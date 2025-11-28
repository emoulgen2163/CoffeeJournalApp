package com.emoulgen.coffeejournalapp.ui.viewModel

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.emoulgen.coffeejournalapp.data.repository.CoffeeRepositoryImplementation
import com.emoulgen.coffeejournalapp.domain.model.Coffee
import kotlinx.coroutines.launch

class CoffeeViewModel(context: Context): ViewModel() {

    val repository = CoffeeRepositoryImplementation(context)
    val coffees = repository.getAllCoffees()

    var coffee by mutableStateOf<Coffee?>(null)
        private set

    fun addCoffee(coffee: Coffee){
        viewModelScope.launch {
            repository.addCoffee(coffee)
        }
    }

    fun removeCoffee(coffee: Coffee){
        viewModelScope.launch {
            repository.removeCoffee(coffee)
        }
    }

    fun updateCoffee(coffee: Coffee){
        viewModelScope.launch {
            repository.updateCoffee(coffee)
        }
    }

    fun setCoffeeValues(coffeeItem: Coffee){
        coffee = coffeeItem
    }

    fun clearCoffee() {
        coffee = null
    }
}