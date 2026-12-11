package com.example.weatherapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.weatherapp.models.toCurrentWeather
import com.example.weatherapp.ui.screens.CurrentScreen
import com.example.weatherapp.ui.screens.DailyScreen
import com.example.weatherapp.ui.theme.RainyGradient
import com.example.weatherapp.ui.theme.TextWhite

// Go to a bottom bar screen without piling up copies on the back stack
private fun NavController.switchTo(route: String) {
    navigate(route) {
        popUpTo("now")
        launchSingleTop = true
    }
}

@Composable
fun WeatherApp() {
    val navController = rememberNavController()

    // Initialize view model in one place, and pass into the different screens (shared view model)
    val viewModel: MainViewModel = viewModel()

    // Which screen is showing right now ("now" or "daily"), used to highlight the bottom bar
    val backStackEntry by navController.currentBackStackEntryAsState()
    val route = backStackEntry?.destination?.route

    // The background gradient and the city name follow the live weather
    val current = viewModel.weather?.toCurrentWeather()
    val gradient = current?.type?.gradient ?: RainyGradient

    Scaffold(
        modifier = Modifier.background(Brush.verticalGradient(gradient)),
        containerColor = Color.Transparent,
        contentColor = TextWhite,

        // Topbar shows the city from the API
        topBar = {
            Text(
                text = current?.city ?: "Weather",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier
                    .statusBarsPadding()
                    .padding(16.dp)
            )
        },

        // Bottombar will be Now & Daily
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = route == "now",
                    onClick = { navController.switchTo("now") },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Now") },
                    label = { Text("Now") }
                )
                NavigationBarItem(
                    selected = route == "daily",
                    onClick = { navController.switchTo("daily") },
                    icon = { Icon(Icons.Default.DateRange, contentDescription = "Daily") },
                    label = { Text("Daily") }
                )
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "now",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = "now") {
                CurrentScreen(viewModel)
            }
            composable(route = "daily") {
                DailyScreen(viewModel)
            }
        }
    }
}
