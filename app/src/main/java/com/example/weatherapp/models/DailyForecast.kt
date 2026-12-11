package com.example.weatherapp.models

// What one card on the "Daily" screen displays
data class DailyForecast(
    val date: String,
    val type: WeatherType,
    val high: Int,
    val low: Int,
    val summary: String
)
