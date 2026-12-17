package com.example.weatherapp.models

import com.example.weatherapp.data.dao.Weather
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.math.roundToInt

// Converts the API's JSON classes (data/dao) into the simple classes my screens display.

fun Weather.toCurrentWeather(): CurrentWeather = CurrentWeather(
    city = location.name,
    temp = current.tempCelsius.roundToInt(),
    feelsLike = current.feelsLikeCelsius.roundToInt(),
    condition = current.condition.text,
    windDirection = current.windDirection,
    windKph = current.windKph.roundToInt(),
    type = WeatherType.fromCode(current.condition.code)
)

fun Weather.toDailyForecasts(): List<DailyForecast> = forecast.forecastDays.map {
    DailyForecast(
        date = formatDate(it.date),
        type = WeatherType.fromCode(it.day.condition.code),
        high = it.day.maxTempCelsius.roundToInt(),
        low = it.day.minTempCelsius.roundToInt(),
        summary = it.day.condition.text
    )
}

// "2026-12-11" -> "Today" or "Sat, Dec 12"
private fun formatDate(isoDate: String): String {
    val date = LocalDate.parse(isoDate)
    return if (date == LocalDate.now()) "Today"
    else date.format(DateTimeFormatter.ofPattern("EEE, MMM d", Locale.getDefault()))
}
