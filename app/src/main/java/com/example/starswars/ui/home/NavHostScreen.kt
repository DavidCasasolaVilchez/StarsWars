package com.example.starswars.ui.home

import android.util.Log
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.starswars.ui.base.composables.base_drawer.BaseDrawerState
import com.example.starswars.ui.base.composables.base_top_app_bar.BaseTopAppBarState
import com.example.starswars.ui.base.screens.AboutUsScreen
import com.example.starswars.ui.screen.people.creacion.CreacionPeopleScreen
import com.example.starswars.ui.screen.people.listado.PeopleListScreen
import com.google.accompanist.navigation.animation.AnimatedNavHost


//Crear Grafos para hacer más eficiente los navConrtoller


object Routes {
    const val LIST : String = "list"
    const val ADD : String = "add"
    const val ABOUTUS : String = "aboutus"
    const val EDIT : String = "edit"
}

/**
 * Nav host screen
 * Se define el contenedor del grafo de navegación
 *
 * @param navController
 */
@OptIn(ExperimentalAnimationApi::class)
@Composable
fun NavHostScreen(
    modifier: Modifier,
    navController: NavHostController,
    onConfigureTopBar: (BaseTopAppBarState) -> Unit,
    onConfigureDrawer: (BaseDrawerState) -> Unit,
    onUpAction: () -> Unit
){
    AnimatedNavHost(
        navController = navController,
        startDestination = Routes.LIST,
        modifier = modifier,
        enterTransition = {
            slideInHorizontally(
                initialOffsetX = { it },
                animationSpec = tween(1500)
            ) + fadeIn()
        },
        exitTransition = {
            slideOutHorizontally(
                targetOffsetX = { -it },
                animationSpec = tween(1500)
            ) + fadeOut()
        },
        popEnterTransition = {
            slideInHorizontally(
                initialOffsetX = { -it },
                animationSpec = tween(1500)
            ) + fadeIn()
        },
        popExitTransition = {
            slideOutHorizontally(
                targetOffsetX = { it },
                animationSpec = tween(1500)
            ) + fadeOut()
        }
    ){
        //º Se define la navegación de nuestra aplicación vinculada

        //+ PeopleList
        composable(
            Routes.LIST
        ){
            PeopleListScreen(
                modifier = modifier,
                navController = navController,
                onConfigureTopBar = onConfigureTopBar,
                onConfigureDrawer = onConfigureDrawer,
                onUpAction = onUpAction
            )
        }

        //+ Add
        composable(
            Routes.ADD
        ){
            CreacionPeopleScreen(
                modifier = Modifier,
                navController = navController,
                onConfigureTopBar = onConfigureTopBar,
            )
        }

        //+ Edit
        composable(
            route = Routes.EDIT + "/{peopleId}",
            arguments = listOf(
                navArgument("peopleId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val peopleId = backStackEntry.arguments?.getInt("peopleId") ?: -1
            CreacionPeopleScreen(
                modifier = Modifier.fillMaxSize(),
                editPeople = peopleId,
                navController = navController,
                onConfigureTopBar = onConfigureTopBar,
            )
        }

        //+ AboutUs
        composable(
            Routes.ABOUTUS
        ){
            AboutUsScreen(
                navController = navController,
                onConfigureTopBar = onConfigureTopBar,
                onConfigureDrawer = onConfigureDrawer,
                onUpAction = {
                    navController.popBackStack()
                }
            )
        }
    }
}