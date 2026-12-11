package com.example.weatherapp.data.dao

import com.google.gson.annotations.SerializedName

// These classes match the JSON returned by WeatherAPI.com (forecast.json)

data class Weather (
    val location: Location,
    val current: Current,
    val forecast: Forecast
)

data class Location(
    val name: String
)

data class Condition(
    val text: String,   // e.g. "Light rain"
    val code: Int       // WeatherAPI condition code, used to pick the capybara
)

data class Current(
    @SerializedName("temp_c") val tempCelsius: Float,
    @SerializedName("feelslike_c") val feelsLikeCelsius: Float,
    @SerializedName("wind_kph") val windKph: Float,
    @SerializedName("wind_dir") val windDirection: String,
    val condition: Condition
)

data class Forecast(
    @SerializedName("forecastday") val forecastDays: List<ForecastDay>
)

data class ForecastDay(
    val date: String,
    val day: Day
)

data class Day(
    @SerializedName("maxtemp_c") val maxTempCelsius: Float,
    @SerializedName("mintemp_c") val minTempCelsius: Float,
    val condition: Condition
)
