package com.emoulgen.coffeejournalapp.ui.viewModel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class CoffeeViewModelFactory(private val context: Context): ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CoffeeViewModel::class.java)){
            return CoffeeViewModel(context) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}