package com.example.start_wars.ui.home
/*
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.start_wars.ui.base.composables.BaseDrawer.BaseDrawerState
import com.example.start_wars.ui.base.composables.baseTopAppBar.BaseTopAppBarState
import com.example.start_wars.ui.screen.creacion.CreacionPeopleScreen

object PeopleGraph {
    const val GRAPH_ROUTE = "people"
    const val LIST = "${GRAPH_ROUTE}/list"
    const val EDIT = "${GRAPH_ROUTE}/edit"
    const val ADD = "${GRAPH_ROUTE}/add"
}

fun NavGraphBuilder.peopleGraph (
    modifier: Modifier,
    navController: NavHostController,
    onConfigureTopBar: (BaseTopAppBarState) -> Unit,
    onConfigureDrawer: (BaseDrawerState) -> Unit,
    onUpAction: () -> Unit
) {
    editPeople(

    ) {
        composable(
            route = "${PeopleGraph.EDIT}/{peopleId}",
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
    }
}


*/


















