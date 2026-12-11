package com.example.weatherapp.data.dao

import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    // API endpoint for the forecast (current weather + upcoming days):
    // https://api.weatherapi.com/v1/forecast.json?key=KEY&q=Halifax&days=3
    @GET("v1/forecast.json")
    suspend fun getForecast(
        @Query("key") key: String,
        @Query("q") location: String,
        @Query("days") days: Int = 3,
        @Query("aqi") airQuality: String = "no",
        @Query("alerts") alerts: String = "no"
    ): Weather
}
