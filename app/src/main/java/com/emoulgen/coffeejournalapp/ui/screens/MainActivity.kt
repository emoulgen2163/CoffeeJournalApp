package com.emoulgen.coffeejournalapp.ui.screens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.emoulgen.coffeejournalapp.domain.model.Coffee
import com.emoulgen.coffeejournalapp.ui.screens.entry.CoffeeEntry
import com.emoulgen.coffeejournalapp.ui.screens.home.CoffeeScreen
import com.emoulgen.coffeejournalapp.ui.theme.CoffeeJournalAppTheme
import com.emoulgen.coffeejournalapp.ui.viewModel.CoffeeViewModel
import com.emoulgen.coffeejournalapp.ui.viewModel.CoffeeViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val viewModelFactory = CoffeeViewModelFactory(this.applicationContext)
        val viewModel = ViewModelProvider(this, viewModelFactory)[CoffeeViewModel::class.java]
        setContent {
            CoffeeJournalAppTheme {
                val navController = rememberNavController()
                AppNavigation(viewModel, navController)
            }
        }
    }

    @Composable
    fun AppNavigation(viewModel: CoffeeViewModel, navController: NavHostController) {
        NavHost(navController = navController, startDestination = "Home") {
            composable("Home") {
                CoffeeScreen(navController, viewModel)
            }

            composable("Entry") {
                CoffeeEntry(navController, viewModel)
            }
        }
    }
}
