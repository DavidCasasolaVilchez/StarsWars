package com.example.starswars.ui.screen.people.listado


import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FilterAlt
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.example.starswars.R
import com.example.starswars.data.model.Action
import com.example.starswars.data.model.People
import com.example.starswars.ui.base.common.DefaultUiColors
import com.example.starswars.ui.base.common.LocalSpacing
import com.example.starswars.ui.base.common.LocalUiColors
import com.example.starswars.ui.base.common.Spacing
import com.example.starswars.ui.base.composables.HeaderBox
import com.example.starswars.ui.base.composables.base_drawer.BaseDrawerItem
import com.example.starswars.ui.base.composables.base_drawer.BaseDrawerState
import com.example.starswars.ui.base.composables.base_top_app_bar.BaseTopAppBarState
import com.example.starswars.ui.base.screens.AlertDialogOkCancel
import com.example.starswars.ui.base.screens.LoadingScreen
import com.example.starswars.ui.base.screens.NoDataScreen
import com.example.starswars.ui.home.Routes
import com.example.starswars.ui.theme.AmarilloOro
import com.example.starswars.ui.theme.StartWarsTheme
import com.example.starswars.ui.theme.azul_jedi
import com.example.starswars.ui.theme.gris_droides
import java.time.LocalDateTime


//region Screen
@Composable
fun PeopleListScreen(
    modifier: Modifier,
    navController: NavHostController,
    viewModel: PeopleListViewModel = hiltViewModel(),
    onConfigureTopBar: (BaseTopAppBarState) -> Unit,
    onConfigureDrawer: (BaseDrawerState) -> Unit,
    onUpAction: () -> Unit
){
    LaunchedEffect(Unit) {
        viewModel.getData()

        onConfigureTopBar(
            BaseTopAppBarState(
                title = "Listar Personaje",
                iconUpAction = Icons.Default.Menu,
                upAction = { onUpAction() },
                actions = listOf(
                    Action.ActionImageVector(
                        name = "Filter By Name",
                        icon = Icons.Default.FilterAlt,
                        contentDescription = "Boton Filtrar",
                        onClick = { viewModel.getDataFilteredByName() },
                        isVisible = true
                    ),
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

        onConfigureDrawer(
            BaseDrawerState(
                listScreens = listOf(
                    BaseDrawerItem(
                        title = "About Us",
                        icon = Icons.Default.People,
                        onClick = { navController.navigate(Routes.ABOUTUS) }
                    )
                )
            )
        )

    }

    val currentState by viewModel.state.collectAsStateWithLifecycle()

    CompositionLocalProvider(
        LocalUiColors provides DefaultUiColors,
        LocalSpacing provides Spacing()
    ) {
        StartWarsTheme {
            when (currentState) {
                PeopleListState.Loading -> {
                    Log.d("PeopleListScreen", "Mostrando Loading")
                    LoadingScreen()
                }

                PeopleListState.NoData -> {
                    Log.d("PeopleListScreen", "Mostrando NoData")
                    NoDataScreen()
                }

                is PeopleListState.Success -> {
                    val data = (currentState as PeopleListState.Success).data
                    PeopleListContent(
                        modifier = modifier,
                        list = data,
                        onPeopleClick = { people ->
                            navController.navigate(Routes.EDIT + "/${people.id}")
                        },
                        onDeleteClick = { people ->
                            viewModel.delete(people = people)
                        },
                        onFABClick = {
                            navController.navigate(Routes.ADD)
                        }
                    )
                    Log.d("PeopleListScreen", "Mostrando Success con ${data.size} personas")
                }

                is PeopleListState.Error -> NoDataScreen()
            }

        }
    }
}
//endregion

//region Content
@Composable
fun PeopleListContent(
    modifier: Modifier,
    list: List<People>,
    onPeopleClick: (People) -> Unit = {},
    onDeleteClick: (People) -> Unit = {},
    onFABClick:() -> Unit
) {
    val context = LocalContext.current
    val listState = rememberLazyListState()
    val paddings = LocalSpacing.current

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HeaderBox(stringResource(R.string.tituloListadoPeople))

            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f) // Esto hace que ocupe el espacio restante
            ) {
                items(
                    list,
                ) { people ->
                    PeopleItem(
                        context = context,
                        modifier = Modifier,
                        people = people,
                        onEditClick = onPeopleClick,
                        onDeleteClick = onDeleteClick
                    )
                }
            }
        }

        // FAB en posición fija flotante
        FloatingActionButton(
            onClick = onFABClick,
            containerColor = azul_jedi,
            contentColor = gris_droides,
            modifier = modifier
                .align(Alignment.BottomEnd)
                .padding(paddings.xl)
        ) {
            Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = "Boton añadir",
            )
        }
    }
}
//endregion

//region Item
@Composable
fun PeopleItem(
    context: Context,
    modifier: Modifier,
    people: People,
    onEditClick: (People) -> Unit = {},
    onDeleteClick: (People) -> Unit = {}
) {
    val textColor = LocalUiColors.current
    val paddings = LocalSpacing.current

    var showDeleteDialog by remember {mutableStateOf(false)}

    Card(
        shape = MaterialTheme.shapes.small,
        colors = CardDefaults.cardColors(Color.LightGray),
        modifier = modifier
            .padding(paddings.md, paddings.sm)
            .height(50.dp)
            .fillMaxWidth(),

        ){
        Row (
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = modifier
                .padding(
                    horizontal = paddings.lg,
                    vertical = paddings.sm
                )
                .clickable {
                    Toast.makeText(
                        context,
                        "Se ha pulsado sobre ${people.name}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
        ){
            Image(
                painter = painterResource(people.categoriaPeso),
                contentDescription = stringResource(R.string.imgPeople),
                contentScale = ContentScale.FillHeight,
                modifier = modifier
                    .border(width = 1.dp, color = AmarilloOro)
                    .padding(paddings.sm)
            )
            Column {
                Text(
                    text = "Nombre: " + people.name,
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                    color = textColor.primaryText,
                    modifier = Modifier
                        .padding(start = paddings.xl)
                )
                Text(
                    text = "Peso: " + people.mass.toString() + " kg - Altura: " + people.height.toString() + " cm",
                    style = MaterialTheme.typography.bodySmall,
                    color = textColor.secondaryText,
                    modifier = Modifier
                        .padding(start = paddings.xl)
                )
            }

            Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.Absolute.Right,
                modifier = modifier
                    .fillMaxWidth(),
            ) {
                IconButton(
                    onClick = { onEditClick(people) }
                ) {
                    Icon(
                        imageVector = Icons.Filled.Edit,
                        contentDescription = "Boton Editar de ${people.name}",
                        modifier = modifier,
                    )
                }

                IconButton(
                    onClick = {
                        showDeleteDialog = true
                    },
                ) {
                    Icon(
                        imageVector = Icons.Filled.Delete,
                        contentDescription = "Boton Eliminar de ${people.name}",
                        modifier = modifier,
                        tint = Color.Red
                    )
                }
            }
        }
    }

    // Mostrar el diálogo cuando showDeleteDialog sea true
    if (showDeleteDialog) {
        AlertDialogOkCancel (
            title = "Confirmar Borrado de ${people.name}",
            text = "Esta acción no se puede deshacer.\n¿Desea confirmar el borrado de ${people.name}?",
            okText = "Borrar",
            cancelText = "Cancelar",
            onDismiss = {
                showDeleteDialog = false
                Log.d("Comprobaciones", "Ha pasado por el dismiss")
            },
            onConfirm = {
                showDeleteDialog = false
                Log.d("Comprobaciones", "Ha pasado por el confirm")
                onDeleteClick(people)
            }
        )
    }
}
//endregion

//region Previews

@Preview (
    name = "Listado",
    fontScale = 1.2f,
    showBackground = true
)
@Composable
fun AccountListPreview() {
    val list = mutableListOf<People>()
    list.add(People(name = "Luke Skywalker", gender = "Masculino", birth_date = LocalDateTime.now(), eye_color = "Azul", hair_color = "Rubio", skin_color = "Claro", height = 172, mass = 77, is_inmortal = false, homeworld = 1))
    list.add(People(name = "Leia Organa", gender = "Femenino", birth_date = LocalDateTime.now(), eye_color = "Marrón", hair_color = "Castaño", skin_color = "Claro", height = 150, mass = 49, is_inmortal = false, homeworld = 2))
    list.add(People(name = "Chewbacca", gender = "Masculino", birth_date = LocalDateTime.now(), eye_color = "Azul", hair_color = "Marrón", skin_color = "Cubierto de pelo", height = 228, mass = 112, is_inmortal = false, homeworld = 2))
    list.add(People(name = "Yoda", gender = "Masculino", birth_date = LocalDateTime.now(), eye_color = "Verde", hair_color = "Blanco", skin_color = "Verde", height = 66, mass = 17, is_inmortal = true, homeworld = 28))
    list.add(People(name = "Darth Vader", gender = "Masculino", birth_date = LocalDateTime.now(), eye_color = "Amarillo", hair_color = "Ninguno", skin_color = "Pálido", height = 202, mass = 136, is_inmortal = false, homeworld = 1))
    list.add(People(name = "Obi-Wan Kenobi", gender = "Masculino", birth_date = LocalDateTime.now(), eye_color = "Azul-Gris", hair_color = "Rubio", skin_color = "Claro", height = 182, mass = 77, is_inmortal = false, homeworld = 20))
    list.add(People(name = "Han Solo", gender = "Masculino", birth_date = LocalDateTime.now(), eye_color = "Marrón", hair_color = "Castaño", skin_color = "Claro", height = 180, mass = 80, is_inmortal = false, homeworld = 22))
    list.add(People(name = "Padmé Amidala", gender = "Femenino", birth_date = LocalDateTime.now(), eye_color = "Marrón", hair_color = "Castaño", skin_color = "Claro", height = 165, mass = 45, is_inmortal = false, homeworld = 8))
    list.add(People(name = "R2-D2", gender = "n/a", birth_date = LocalDateTime.now(), eye_color = "Rojo", hair_color = "n/a", skin_color = "Blanco, Azul", height = 96, mass = 32, is_inmortal = false, homeworld = 8))

    PeopleListContent(
        modifier = Modifier,
        list = list,
        onFABClick = {}
    )
}

//endregion