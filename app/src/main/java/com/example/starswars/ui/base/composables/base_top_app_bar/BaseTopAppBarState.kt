package com.example.starswars.ui.base.composables.base_top_app_bar

import androidx.compose.ui.graphics.vector.ImageVector
import com.example.starswars.data.model.Action


/**
 * Clase que representa el estado de la Top App Bar.
 * @property title         el título de la App Bar.
 * @property iconUpAction  el ícono utilizado para la navigationButton.
 * @property upAction      el evento de la navigationButton.
 * @property actions       la lista de acciones disponibles en la App Bar.
 */
data class BaseTopAppBarState(
    val title:String,
    val iconUpAction: ImageVector,
    var upAction:()->Unit,
    val actions:List<Action>
)