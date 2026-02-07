package com.example.starswars.ui.base.composables

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fitInside
import androidx.compose.foundation.layout.fitOutside
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.RectRulers
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.starswars.ui.theme.rojo_sith
import com.example.starswars.R
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId


@Composable
fun IntroductorDeDatosString(titulo: String, propiedad: String, onChange: (String) -> Unit, boolean: Boolean = false){
    val focusManager = LocalFocusManager.current
    Column {
        /*Text(
            text = titulo,
            style = MaterialTheme.typography.bodySmall
        )*/
        OutlinedTextField(
            value = propiedad,
            onValueChange = { onChange(it) },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(
                    text = titulo,
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = MaterialTheme.colorScheme.secondary
                    )
                )
            },
            supportingText = {
                if (propiedad.isEmpty()) {
                    Text(
                        text = stringResource(R.string.obligatorio),
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = rojo_sith
                        )
                    )
                }
            },
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words, // Mayúscula en cada palabra (nombres)
                imeAction = if (boolean) ImeAction.Done else ImeAction.Next
            ),
            keyboardActions = KeyboardActions(
                onNext = {
                    // Mueve el foco al siguiente elemento en el orden del layout
                    focusManager.moveFocus(FocusDirection.Next)
                },
                onDone = {
                    focusManager.clearFocus()
                }
            )
        )
    }
}


@Composable
fun IntroductorDeDatosInt(titulo: String, propiedad: Int, onChange: (Int) -> Unit, boolean: Boolean = false){
    val focusManager = LocalFocusManager.current
    Column {
        OutlinedTextField(
            value = propiedad.toString(),
            onValueChange = {
                if (it.toIntOrNull() != null)
                    onChange(it.toInt())
            },
            label = {
                Text(
                    text = titulo,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = MaterialTheme.colorScheme.secondary
                    ),
                    textAlign = TextAlign.Center
                )
            },
            modifier = Modifier
                .width(110.dp)
                .padding(horizontal = 8.dp),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number, // Teclado numérico
                imeAction = if (boolean) ImeAction.Done else ImeAction.Next
            ),
            keyboardActions = KeyboardActions(
                onNext = {
                    // Mueve el foco al siguiente elemento en el orden del layout
                    focusManager.moveFocus(FocusDirection.Next)
                },
                onDone = {
                    focusManager.clearFocus()
                }
            )
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IntroductorDeDatosDate(
    fechaActual: LocalDateTime?,
    onDateChanged: (LocalDateTime?) -> Unit
) {
    // Inicializamos el estado con la fecha actual si existe
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = fechaActual?.atZone(ZoneId.systemDefault())?.toInstant()?.toEpochMilli()
    )

    // Lanzamos un efecto cada vez que el estado del picker cambie
    LaunchedEffect(datePickerState.selectedDateMillis) {
        datePickerState.selectedDateMillis?.let { millis ->
            val nuevaFecha = LocalDateTime.ofInstant(
                Instant.ofEpochMilli(millis),
                ZoneId.systemDefault()
            )
            // Solo notificamos si la fecha es distinta a la que ya tenemos
            if (nuevaFecha != fechaActual) {
                onDateChanged(nuevaFecha)
            }
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val maxWidth = maxWidth
        // El DatePicker necesita aproximadamente 360dp para verse bien.
        // Calculamos el ratio si la pantalla es más pequeña que eso.
        val ratio = if (maxWidth < 360.dp) (maxWidth / 360.dp) else 1f

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Fecha de nacimiento",
                style = MaterialTheme.typography.labelLarge,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            DatePicker(
                state = datePickerState,
                showModeToggle = false,
                title = null,
                headline = null,
                modifier = Modifier
                    // Forzamos el ancho a 360dp y luego escalamos hacia abajo
                    .requiredWidth(360.dp)
                    .graphicsLayer {
                        scaleX = ratio
                        scaleY = ratio
                        transformOrigin = TransformOrigin(0.5f, 0f)
                    }
            )
        }
    }
}



@Preview (
    name = "Introductor de Datos de tipo String",
    fontScale = 1.2f,
    showBackground = true
)
@Composable
fun PrevieIntroductorDeDatosString() {
    IntroductorDeDatosString(
        titulo = "Nombre",
        propiedad = "",
        onChange = {}
    )
}

@Preview (
    name = "Introductor de Datos de tipo LocalDateTime",
    fontScale = 1.2f,
    showBackground = true
)
@Composable
fun PrevieIntroductorDeDatosDate() {
    IntroductorDeDatosDate(
        onDateChanged = {},
        fechaActual = LocalDateTime.now()
    )
}

@Preview (
    name = "Introductor de Datos de tipo Int",
    fontScale = 1.2f,
    showBackground = true
)
@Composable
fun PrevieIntroductorDeDatosInt() {
    IntroductorDeDatosInt(
        titulo = "Planeta natal (ID)",
        propiedad = 0,
        onChange = {}
    )
}


