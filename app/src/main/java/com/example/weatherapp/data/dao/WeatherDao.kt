package com.example.weatherapp.data.dao

import com.google.gson.annotations.SerializedName

data class Weather (
    val location: Location,
    val current: Current,
    val forecast: Forecast
)

data class Location(
    val name: String
)


data class Current(
    @SerializedName("temp_c") val tempCelsius: Float,
    @SerializedName("wind_kph") val windKph: Float,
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
    @SerializedName("mintemp_c") val minTempCelsius: Float
)