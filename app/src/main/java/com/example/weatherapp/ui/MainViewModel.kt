package com.example.weatherapp.ui

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.models.CurrentWeather
import com.example.weatherapp.data.//placeholderapi
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainViewModel : ViewModel() {
    // Stores the JSON data returned from API
    var weather by mutableStateOf<Weather?>(null)
        private set

    var error by mutableStateOf<String?>(null)
        private set

    // Implement the PokemonApi with Retrofit builder
    private val api = Retrofit.Builder()
        .baseUrl("https://pokeapi.co/") // API hostname
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(PokemonApi::class.java) // Interface

    fun searchPokemon(name: String) {
        // Launch co-routine
        viewModelScope.launch {
            try {
                pokemon = api.searchPokemon(name)
                error = null;
            } catch(e: Exception){
                Log.e("MainViewModel",e.toString())
                error = "The Pokemon $name was not found. Try again!"
            }
        }
    }
}