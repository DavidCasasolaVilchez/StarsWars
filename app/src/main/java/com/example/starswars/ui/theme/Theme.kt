package com.example.starswars.ui.theme

import android.os.Build
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val esquemaOscuro = darkColorScheme(
    primary = azul_jedi,
    secondary = rojo_sith,
    tertiary = doradoc3po,
    background = negro_espacial,
    error = gris_droides
)

private val esquemaClaro = lightColorScheme(
    primary = azul_jedi,
    secondary = rojo_sith,
    tertiary = doradoc3po,
    background = negro_espacial,
    error = gris_droides

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun StartWarsTheme(
    darkTheme: Boolean = false, // Siempre false
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            lightColorScheme() // Siempre light
        }
        else -> esquemaClaro // Tu esquema de colores claro
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}