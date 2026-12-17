package com.example.weatherapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.weatherapp.models.toCurrentWeather
import com.example.weatherapp.ui.MainViewModel
import com.example.weatherapp.ui.components.LoadingOrError
import com.example.weatherapp.ui.components.WeatherCard
import com.example.weatherapp.ui.theme.TextSoft

@Composable
fun CurrentScreen(viewModel: MainViewModel, modifier: Modifier = Modifier) {
    val weather = viewModel.weather

    // No data yet: show a spinner, or the error with a retry button
    if (weather == null) {
        LoadingOrError(viewModel.error, onRetry = { viewModel.getWeather() }, modifier = modifier)
        return
    }

    val current = weather.toCurrentWeather()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = current.type.capybaraRes),
            contentDescription = "${current.type.displayName} capybara",
            modifier = Modifier.size(220.dp)
        )

        Text("${current.temp}°C", style = MaterialTheme.typography.displayLarge)
        Text(current.condition, style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(24.dp))

        WeatherCard(modifier = Modifier.fillMaxWidth()) {
            Text("Feels like ${current.feelsLike}°C", style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(4.dp))
            Text(
                "Wind ${current.windDirection} at ${current.windKph} km/h",
                style = MaterialTheme.typography.bodyLarge,
                color = TextSoft
            )
        }
    }
}
