package com.example.weatherapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weatherapp.models.toDailyForecasts
import com.example.weatherapp.ui.MainViewModel
import com.example.weatherapp.ui.components.DayCard
import com.example.weatherapp.ui.components.LoadingOrError

@Composable
fun DailyScreen(viewModel: MainViewModel, modifier: Modifier = Modifier) {
    val weather = viewModel.weather

    // No data yet: show a spinner, or the error with a retry button
    if (weather == null) {
        LoadingOrError(viewModel.error, onRetry = { viewModel.getWeather() }, modifier = modifier)
        return
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(weather.toDailyForecasts()) { day ->
            DayCard(day)
        }
    }
}
