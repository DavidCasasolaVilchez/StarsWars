package com.example.starswars.ui.base.composables.base_drawer

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun BaseDrawer(
    state: BaseDrawerState,
    drawerState: DrawerState
) {
    val scope = rememberCoroutineScope()
    ModalDrawerSheet {
        Text(
            "STAR WARS APP",
            modifier = Modifier.padding(24.dp),
            style = MaterialTheme.typography.titleLarge
        )
        HorizontalDivider()

        state.listScreens.forEach { drawerItem ->
            NavigationDrawerItem(
                label = { Text(drawerItem.title) },
                icon = { drawerItem.icon },
                selected = false,
                onClick = {
                    drawerItem.onClick()
                    scope.launch { drawerState.close() }
                },
                modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
            )
        }
    }
}


@Preview(
    name = "Drawer Base",
    showBackground = true
)
@Composable
fun BaseDrawerPreview()
{
    BaseDrawer(
        state = BaseDrawerState(listScreens = listOf()),
        drawerState = DrawerState(DrawerValue.Open)
    )
}