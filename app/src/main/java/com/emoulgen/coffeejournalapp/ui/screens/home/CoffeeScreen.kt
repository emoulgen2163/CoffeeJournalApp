package com.emoulgen.coffeejournalapp.ui.screens.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.navigation.NavController
import com.emoulgen.coffeejournalapp.domain.model.Coffee
import com.emoulgen.coffeejournalapp.ui.viewModel.CoffeeViewModel

@Composable
fun CoffeeScreen(navController: NavController, viewModel: CoffeeViewModel) {

    val coffees = viewModel.coffees.observeAsState(emptyList()).value

    CoffeeList(
        coffeeList = coffees,
        onAddClick = { navController.navigate("Entry") }
    ){
        viewModel.setCoffeeValues(it)
        navController.navigate("Entry")
    }

}