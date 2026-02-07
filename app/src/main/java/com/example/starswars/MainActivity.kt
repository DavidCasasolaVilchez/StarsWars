package com.example.starswars


import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.example.starswars.data.model.Action
import com.example.starswars.ui.base.composables.base_drawer.BaseDrawer
import com.example.starswars.ui.base.composables.base_drawer.BaseDrawerState
import com.example.starswars.ui.base.composables.base_top_app_bar.BaseTopAppBar
import com.example.starswars.ui.base.composables.base_top_app_bar.BaseTopAppBarState
import com.example.starswars.ui.home.NavHostScreen
import com.example.starswars.ui.home.Routes
import com.example.starswars.ui.theme.StartWarsTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            val snackbarHostState = remember { SnackbarHostState() }
            val scope = rememberCoroutineScope() // Para lanzar corrutinas (SnackBar)
            var isDrawerGesturesEnabled by remember {mutableStateOf(true)}


            var drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

            var topBarState by remember {
                mutableStateOf(
                    BaseTopAppBarState(
                        title="Listado",
                        iconUpAction = Icons.Default.Menu,
                        upAction = { scope.launch{ drawerState.open() } },
                        actions = listOf(
                            Action.ActionImageVector(
                                name = "Add",
                                icon = Icons.Default.Add,
                                contentDescription = "Boton Añadir",
                                onClick = { navController.navigate(Routes.ADD) },
                                isVisible = true
                            ),
                            Action.ActionImageVector(
                                name = "Refresh",
                                icon = Icons.Default.Refresh,
                                contentDescription = "Boton Refrescar",
                                onClick = { navController.navigate(Routes.LIST) },
                                isVisible = true
                            )
                        )
                    )
                )
            }

            var drawerContentState by remember {
                mutableStateOf(
                    BaseDrawerState(
                        listOf()
                    )
                )
            }

            StartWarsTheme {
                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        BaseDrawer(drawerContentState, drawerState)
                    },
                    gesturesEnabled = isDrawerGesturesEnabled,
                ) {
                    Scaffold(
                        modifier = Modifier
                            .fillMaxSize()
                            .windowInsetsPadding(WindowInsets.safeDrawing),
                        topBar = { BaseTopAppBar(state = topBarState) },
                        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },

                        bottomBar = {
                            BottomAppBar (
                                modifier = Modifier
                                    .height(50.dp),
                                actions = {
                                    TextButton(
                                        content = { Text(text = stringResource(R.string.aboutus)) },
                                        onClick = { navController.navigate(Routes.ABOUTUS) },
                                    )
                                }
                            )
                        }
                    ) { innerPadding ->
                        NavHostScreen(
                            navController = navController,
                            modifier = Modifier.padding(innerPadding),
                            onUpAction = {
                                scope.launch {
                                    if(drawerState.currentValue == DrawerValue.Closed) {
                                        drawerState.open()
                                    } else {
                                        drawerState.close()
                                    }
                                }
                            },
                            onConfigureTopBar = { newState ->
                                topBarState = newState.copy(
                                    iconUpAction = Icons.Default.Menu,
                                    upAction = { scope.launch { drawerState.open() } }
                                )
                            },
                            onConfigureDrawer = { newState ->
                                drawerContentState = newState
                            },
                        )
                    }
                }
            }
        }
    }
}