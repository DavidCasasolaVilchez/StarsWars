package com.example.starswars.ui.base.common

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.starswars.ui.theme.AmarilloOro
import com.example.starswars.ui.theme.azul_jedi
import com.example.starswars.ui.theme.gris_droides

//region Espaciadores

data class Spacing(
    val xs: Dp = 4.dp,
    val sm: Dp = 6.dp,
    val md: Dp = 8.dp,
    val lg: Dp = 12.dp,
    val xl: Dp = 16.dp,
    val xxl: Dp = 24.dp
)

val LocalSpacing = compositionLocalOf { Spacing() }

//endregion

//region Colores

data class UiColors(
    val primaryText: Color,
    val secondaryText: Color,
    val accent: Color,
    val fabBackground: Color,
    val fabContent: Color,
    val danger: Color
)

val DefaultUiColors = UiColors(
    primaryText = Color.Black,
    secondaryText = Color.DarkGray,
    accent = AmarilloOro,
    fabBackground = azul_jedi,
    fabContent = gris_droides,
    danger = Color.Red
)

val LocalUiColors = compositionLocalOf { DefaultUiColors }

//endregion

