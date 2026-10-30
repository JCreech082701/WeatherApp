package com.example.weatherapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.weatherapp.ui.MainViewModel
import kotlin.math.roundToInt

@Composable
fun CurrentWeatherScreen(viewModel: MainViewModel) {
    val weather = viewModel.weather

    viewModel.getWeather("Halifax, Canada")

    weather?.let {
        // to-do: install Coil and display AsyncImage() to show web hosted image

        Column() {
            // Location
            Text("Location: ${weather.location.name}")
            // Current Weather
            Text("Temp ${weather.current.tempCelsius.roundToInt()}°C")
            Text("Temp: ${weather.current.windKph.roundToInt()}km/h")

            //Forecast (List)
            LazyColumn() {
                items(weather.forecast.forecastDays) { item ->
                    Text("Date: ${item.date}") //to-do formate date like Mon, Tues, Wed, Thu, Fri, Sat, Sun

                    Text("Max Temp: ${item.day.maxTempCelsius.roundtoInt()}°C")
                    Text("Min Temp: ${item.day.minTempCelsius.roundtoInt()}°C")
                }
            }
        }
    }
}