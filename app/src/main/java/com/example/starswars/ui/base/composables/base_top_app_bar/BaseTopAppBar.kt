package com.example.starswars.ui.base.composables.base_top_app_bar

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Camera
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.starswars.data.model.Action


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BaseTopAppBar(state: BaseTopAppBarState) {
    val visible = state.actions.filter { it.isVisible }
    val notVisible = state.actions.filter { !it.isVisible }
    TopAppBar(
        title = {
            Text(
                text = state.title, modifier = Modifier.fillMaxWidth(),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
            )
        },
        navigationIcon = {
            IconButton(onClick = state.upAction) {
                Icon(
                    imageVector = state.iconUpAction,
                    contentDescription = "",
                )
            }
        },
        actions = {
            if (visible.isNotEmpty()) visible.forEach {
                IconButton(onClick = it.onClick) {
                    when (it) {
                        is Action.ActionImageVector -> {
                            Icon(
                                imageVector = it.icon!!,
                                contentDescription = it.contentDescription,
                            )
                        }

                        is Action.ActionPainter -> {
                            Icon(
                                painter = it.icon!!,
                                contentDescription = it.contentDescription,
                            )
                        }
                    }
                }
            }
            if (notVisible.isNotEmpty()) TopAppBarDropDownMenu(state.actions.filter { !it.isVisible })
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.White
        )
    )
}

@Preview (
    name = "Base Top App Bar",
    fontScale = 1.2f,
    showBackground = true
)
@Composable
fun BaseTopAppBarPreview()
{
    BaseTopAppBar(
        state = BaseTopAppBarState(
            title = "Texto de Ejemplo",
            iconUpAction = Icons.Default.Camera,
            upAction = {},
            actions = listOf()
        )
    )
}