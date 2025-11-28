package com.emoulgen.coffeejournalapp.ui.screens.home

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.emoulgen.coffeejournalapp.R
import com.emoulgen.coffeejournalapp.domain.model.Coffee

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CoffeeList(coffeeList: List<Coffee>, onAddClick: () -> Unit, onCoffeeClick: (Coffee) -> Unit) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Coffee Journal App") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                { onAddClick() }
            ) {
                Icon(
                    painter = painterResource(R.drawable.baseline_add_24),
                    contentDescription = null
                )
            }
        }
    ) {
        LazyColumn(Modifier.padding(it).padding(16.dp)) {
            items(coffeeList){ coffee ->
                CoffeeItem(coffee){
                    onCoffeeClick(coffee)
                }
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun CoffeeListPreview() {
    CoffeeList(emptyList(), {}){}
}