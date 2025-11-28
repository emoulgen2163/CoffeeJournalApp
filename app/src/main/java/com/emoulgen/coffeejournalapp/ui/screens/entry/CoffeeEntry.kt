package com.emoulgen.coffeejournalapp.ui.screens.entry

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.emoulgen.coffeejournalapp.R
import com.emoulgen.coffeejournalapp.domain.model.Coffee
import com.emoulgen.coffeejournalapp.ui.viewModel.CoffeeViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CoffeeEntry(navController: NavController, viewModel: CoffeeViewModel, coffeeModel: Coffee? = null) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val coffee = viewModel.coffee
    var coffeeModel = coffeeModel

    DisposableEffect(Unit) {
        onDispose {
            viewModel.clearCoffee()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add or Edit Entry") },
                navigationIcon = {
                    IconButton(
                        {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.baseline_arrow_back_24),
                            contentDescription = null
                        )
                    }
                },
                actions = {
                    if (coffee != null) {
                        IconButton(
                            onClick = {
                                viewModel.removeCoffee(coffee)
                                navController.popBackStack()
                            }
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.baseline_delete_24),
                                contentDescription = null
                            )
                        }
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp)
        ) {

            var name by rememberSaveable { mutableStateOf("") }
            var origin by rememberSaveable { mutableStateOf("") }
            var note by rememberSaveable { mutableStateOf("") }
            var rating by rememberSaveable { mutableFloatStateOf(0f) }

            LaunchedEffect(coffee) {
                coffee?.let {
                    coffeeModel = it
                    name = it.name
                    origin = it.origin
                    note = it.description
                    rating = it.rating.toFloat()
                }
            }


            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = name,
                onValueChange = { name = it },
                label = { Text("Coffee Name: ") }
            )

            Spacer(Modifier.height(8.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = origin,
                onValueChange = { origin = it },
                label = { Text("Origin: ") }
            )

            Spacer(Modifier.height(8.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = note,
                onValueChange = { note = it },
                label = { Text("Note: ") }
            )

            Spacer(Modifier.height(32.dp))

            Column {
                Text(
                    text = "Rating: ${rating.toInt()}",
                    fontSize = 16.sp
                )

                Spacer(Modifier.height(8.dp))
                Slider(
                    value = rating,
                    onValueChange = { rating = it },
                    valueRange = 1f..5f
                )

            }

            Spacer(Modifier.weight(1f))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    saveCoffee(name, origin, note, rating, viewModel, coffeeModel)

                    scope.launch {
                        snackbarHostState.showSnackbar("Saved successfully!")
                    }
                }
            ) {
                Text("Save")
            }
        }
    }
}

private fun saveCoffee(name: String, origin: String, note: String, rating: Float, viewModel: CoffeeViewModel, coffeeModel: Coffee? = null) {
    if (name.isNotEmpty() && origin.isNotEmpty() && note.isNotEmpty() && rating != 0f) {
        val coffee = if (coffeeModel == null) {
            Coffee(
                name = name,
                origin = origin,
                description = note,
                rating = rating.toInt()
            )
        } else {
            Coffee(
                id = coffeeModel!!.id,
                name = name,
                origin = origin,
                description = note,
                rating = rating.toInt()
            )
        }
        if (coffeeModel == null) {
            viewModel.addCoffee(coffee)
        } else{
            viewModel.updateCoffee(coffee)
        }
    }
}