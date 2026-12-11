package com.example.weatherapp.models

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import com.example.weatherapp.R
import com.example.weatherapp.ui.theme.RainyGradient
import com.example.weatherapp.ui.theme.SnowyGradient
import com.example.weatherapp.ui.theme.StormyGradient
import com.example.weatherapp.ui.theme.SunnyGradient

enum class WeatherType(
    val displayName: String,
    @param:DrawableRes val capybaraRes: Int,
    val gradient: List<Color>
) {
    SUNNY("Sunny", R.drawable.capy_sunny, SunnyGradient),
    RAINY("Rainy", R.drawable.capy_rainy, RainyGradient),
    THUNDER("Thunder", R.drawable.capy_thunder, StormyGradient),
    SNOWY("Snowy", R.drawable.capy_snow, SnowyGradient);

    companion object {
        // WeatherAPI.com condition codes: https://www.weatherapi.com/docs/weather_conditions.json
        private val thunderCodes = setOf(1087, 1273, 1276, 1279, 1282)
        private val snowCodes = setOf(
            1066, 1069, 1114, 1117, 1204, 1207, 1210, 1213, 1216, 1219, 1222,
            1225, 1237, 1249, 1252, 1255, 1258, 1261, 1264
        )
        private val rainCodes = setOf(
            1063, 1072, 1150, 1153, 1168, 1171, 1180, 1183, 1186, 1189, 1192,
            1195, 1198, 1201, 1240, 1243, 1246
        )

        // Pick one of my 4 capybaras from the API's condition code
        fun fromCode(code: Int): WeatherType = when (code) {
            in thunderCodes -> THUNDER
            in snowCodes -> SNOWY
            in rainCodes -> RAINY
            else -> SUNNY // clear, cloudy, overcast, mist, fog
        }
    }
}
