package com.emoulgen.coffeejournalapp.ui.screens.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.emoulgen.coffeejournalapp.domain.model.Coffee

@Composable
fun CoffeeItem(coffee: Coffee, onCoffeeClick: (Coffee) -> Unit) {

    Card(
        modifier = Modifier.fillMaxWidth().padding(8.dp).clickable{ onCoffeeClick(coffee) },
        elevation = CardDefaults.cardElevation(8.dp)
    ) {

        Column(Modifier.padding(16.dp)) {
            Text("Name: ${coffee.name}")

            Spacer(Modifier.height(8.dp))

            Text("Origin: ${coffee.origin}")

            Spacer(Modifier.height(8.dp))

            Text("Rating: ${coffee.rating}")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CoffeeItemPreview() {

    val coffee = Coffee(
        name = "Espresso",
        description = "Mid cup espresso with milk",
        origin = "Italy",
        rating = 3
    )

    CoffeeItem(coffee){

    }

}