package com.example.weatherapp.ui

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.BuildConfig
import com.example.weatherapp.data.dao.Weather
import com.example.weatherapp.data.dao.WeatherApi
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainViewModel : ViewModel() {
    // Stores the JSON data returned from API
    var weather by mutableStateOf<Weather?>(null)
        private set

    var error by mutableStateOf<String?>(null)
        private set

    // Halifax, Nova Scotia (latitude,longitude so the API can't confuse it with another Halifax)
    private val location = "44.6488,-63.5752"

    // Implement the WeatherApi with Retrofit builder
    private val api = Retrofit.Builder()
        .baseUrl("https://api.weatherapi.com/") // API hostname
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(WeatherApi::class.java) // Interface

    // Load the weather as soon as the app opens
    init {
        getWeather()
    }

    fun getWeather() {
        if (BuildConfig.WEATHER_API_KEY.isBlank()) {
            error = "Missing API key. Add WEATHER_API_KEY=... to local.properties."
            return
        }

        // Launch co-routine
        viewModelScope.launch {
            try {
                weather = api.getForecast(BuildConfig.WEATHER_API_KEY, location)
                error = null
            } catch (e: Exception) {
                Log.e("MainViewModel", e.toString())
                error = "Could not load the weather. Check your internet connection and try again."
            }
        }
    }
}
