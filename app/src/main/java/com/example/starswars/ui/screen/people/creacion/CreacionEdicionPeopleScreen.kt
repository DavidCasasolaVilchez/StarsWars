package com.example.starswars.ui.screen.people.creacion

import android.content.Context
import android.os.Build
import android.util.Log
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.starswars.R
import com.example.starswars.data.model.Action
import com.example.starswars.data.model.People
import com.example.starswars.permissions.AppPermissions
import com.example.starswars.ui.base.common.DefaultUiColors
import com.example.starswars.ui.base.common.LocalSpacing
import com.example.starswars.ui.base.common.LocalUiColors
import com.example.starswars.ui.base.common.Spacing
import com.example.starswars.ui.base.composables.HeaderBox
import com.example.starswars.ui.base.composables.IntroductorDeDatosDate
import com.example.starswars.ui.base.composables.IntroductorDeDatosInt
import com.example.starswars.ui.base.composables.IntroductorDeDatosString
import com.example.starswars.ui.base.composables.base_top_app_bar.BaseTopAppBarState
import com.example.starswars.ui.helper.NotificationHandler
import com.example.starswars.ui.helper.rememberPermissionsLauncher
import com.example.starswars.ui.home.Routes
import com.example.starswars.ui.theme.StartWarsTheme
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import kotlinx.coroutines.launch
import java.time.LocalDateTime

//region Screen
@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@Composable
fun CreacionPeopleScreen(
    modifier: Modifier,
    viewModel: CreacionPeopleViewModel = hiltViewModel(),
    navController: NavHostController,
    editPeople: Int? = null,
    onConfigureTopBar: (BaseTopAppBarState) -> Unit,
) {
    LaunchedEffect(Unit) {
        onConfigureTopBar(
            BaseTopAppBarState(
                title = "Añadir Personaje",
                iconUpAction = Icons.Default.Menu,
                upAction = { /* Accion para el drawer */ },
                actions = listOf(
                    Action.ActionImageVector(
                        name = "List",
                        icon = Icons.Default.List,
                        contentDescription = "Boton Listar",
                        onClick = { navController.navigate(Routes.LIST) },
                        isVisible = true
                    ),
                    Action.ActionImageVector(
                        name = "Refresh",
                        icon = Icons.Default.Refresh,
                        contentDescription = "Boton Refrescar",
                        onClick = { navController.navigate(Routes.ADD) },
                        isVisible = true
                    )
                )
            )
        )
    }



    var people by remember { mutableStateOf<People?>(null) }
    var isLoading by remember { mutableStateOf(false) }

    val events = CreacionEdicionPeopleEvents(
        onChangeName = viewModel::onNameChange,
        onChangeGender = viewModel::onGenderChange,
        onChangeBirthDate = viewModel::onBirthDateChange,
        onChangeEyeColor = viewModel::onEyeColorChange,
        onChangeHairColor = viewModel::onHairColorChange,
        onChangeSkinColor = viewModel::onSkinColorChange,
        onChangeHeight = viewModel::onHeightChange,
        onChangeMass = viewModel::onMassChange,
        onChangeIsImmortal = viewModel::onIsImmortalChange,
        onChangeHomeworld = viewModel::onHomeworldChange,
        onAddPeople = viewModel::addPeople,
        onEditPeople = viewModel::editPeople,
        onObtainPerson = viewModel::onObtainPeople,
        validate = viewModel::validateForm
    )

    LaunchedEffect(editPeople) {
        if (editPeople != null) {
            isLoading = true
            try {
                people = viewModel.searchPeople(editPeople)
                if (people != null) {
                    events.onChangeName(people!!.name)
                    events.onChangeGender(people!!.gender)
                    events.onChangeBirthDate(people!!.birth_date)
                    events.onChangeEyeColor(people!!.eye_color)
                    events.onChangeHairColor(people!!.hair_color)
                    events.onChangeSkinColor(people!!.skin_color)
                    events.onChangeHeight(people!!.height)
                    events.onChangeMass(people!!.mass)
                    events.onChangeHomeworld(people!!.homeworld)
                }
            } catch (e: Exception) {
                people = null
            } finally {
                isLoading = false
            }
        }
    }

    CompositionLocalProvider(
        LocalUiColors provides DefaultUiColors,
        LocalSpacing provides Spacing()
    ){
        StartWarsTheme {
            if (editPeople == null) {
                CreacionPeopleForm(
                    modifier = modifier,
                    navController = navController,
                    state = viewModel.state,
                    events = events
                )
            } else {
                if (isLoading) {
                    CircularProgressIndicator(modifier = Modifier.fillMaxSize())
                } else if (people != null) {
                    EdicionPeopleForm(
                        modifier = modifier,
                        people = people!!,
                        navController = navController,
                        state = viewModel.state,
                        events = events
                    )
                } else {
                    Text("Error al cargar la persona")
                }
            }
        }
    }
}

//endregion

//region Edicion Form
@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun EdicionPeopleForm (
    modifier: Modifier,
    navController: NavHostController,
    people: People,
    state: CreacionEdicionPeopleState,
    events: CreacionEdicionPeopleEvents
) {
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val notificationHandler = remember { NotificationHandler(context = context) }
    val paddings = LocalSpacing.current

    // Launcher genérico para permisos (aquí solo pedimos Notificaciones)
    val requestNotificationPermissionThenNotify = rememberPermissionsLauncher(
        permissions = listOf(AppPermissions.Notifications, AppPermissions.Camera),
        onAllGranted = {
            val nombre = state.name
            Log.d("Comprobaciones", "Pasa por el allgrand")
            notificationHandler.showSimpleNotification(
                contentTitle = "Personaje editado",
                contentText = "Se ha editado a ${nombre}"
            )
            navController.popBackStack()
        },
        onDenied = {
            Log.d("Comprobaciones", "Pasa por el denied")
            Toast.makeText(
                context,
                "Se han denegado los permisos",
                Toast.LENGTH_LONG
            ).show()
            navController.popBackStack()
        }
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        HeaderBox(stringResource(R.string.tituloEdicionPeople))

        Column(
            modifier = modifier
                .padding(horizontal = paddings.xxl)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(modifier = modifier.height(12.dp))

            Text(
                text = stringResource(R.string.subtexto_edicion_people),
                style = MaterialTheme.typography.titleMedium
            )

            // Atributos de tipo String

            IntroductorDeDatosString(
                titulo = "Nombre",
                propiedad = state.name,
                onChange = events.onChangeName
            )

            IntroductorDeDatosString(
                titulo = "Género",
                propiedad = state.gender,
                onChange = events.onChangeGender
            )

            IntroductorDeDatosDate(
                onDateChanged = events.onChangeBirthDate,
                fechaActual = LocalDateTime.now()
            )

            IntroductorDeDatosString(
                titulo = "Color de Ojos",
                propiedad = state.eyeColor,
                onChange = events.onChangeEyeColor
            )

            IntroductorDeDatosString(
                titulo = "Color de Pelo",
                propiedad = state.hairColor,
                onChange = events.onChangeHairColor
            )

            IntroductorDeDatosString(
                titulo = "Color de Piel",
                propiedad = state.skinColor,
                onChange = events.onChangeSkinColor
            )

            // Atributos de tipo Int

            Row(
                modifier = modifier
                    .padding(vertical = paddings.xl)
            ) {
                IntroductorDeDatosInt(
                    titulo = "Altura (cm)",
                    propiedad = state.height,
                    onChange = events.onChangeHeight
                )

                IntroductorDeDatosInt(
                    titulo = "Masa (kg)",
                    propiedad = state.mass,
                    onChange = events.onChangeMass
                )

                IntroductorDeDatosInt(
                    titulo = "Planeta Natal (ID)",
                    propiedad = state.homeworld,
                    onChange = events.onChangeHomeworld,
                    boolean = true
                )
            }

            ExtendedFloatingActionButton(
                onClick = {
                    // Ejecutamos la edición dentro de un scope de corrutina
                    scope.launch {
                        if(events.validate(state.name) || state.name == people.name) {
                            requestNotificationPermissionThenNotify()
                            events.onEditPeople(people)
                        } else {
                            Toast.makeText(
                                context,
                                "Ya existe un personaje con ese nombre, por favor use otro",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                containerColor = Color(0xFF4CAF50), // Color verde para edición
                contentColor = Color.White,
                expanded = true,
                icon = { Icon(Icons.Default.Edit, contentDescription = null) },
                text = { Text("GUARDAR CAMBIOS", fontWeight = FontWeight.Bold) }
            )
            Spacer(modifier = modifier.height(60.dp))
        }
    }
}

//endregion

//region Creacion Form
@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@Composable
fun CreacionPeopleForm (
    modifier: Modifier,
    navController: NavHostController,
    state: CreacionEdicionPeopleState = CreacionEdicionPeopleState(),
    events: CreacionEdicionPeopleEvents
){
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val notificationHandler = remember { NotificationHandler(context = context) }
    val paddings = LocalSpacing.current

    // Launcher genérico para permisos (aquí solo pedimos Notificaciones)
    val requestNotificationPermissionThenNotify = rememberPermissionsLauncher(
        permissions = listOf(AppPermissions.Notifications, AppPermissions.Camera),
        onAllGranted = {
            Log.d("Comprobaciones", "Pasa por el allgrand")
            val nombre = state.name
            Log.d("Comprobaciones", "Estado cuando se manda una notificacion -> ${state.name}")
            notificationHandler.showSimpleNotification(
                contentTitle = "Personaje creado",
                contentText = "Se ha dado de alta a ${nombre}"
            )
            navController.popBackStack()
        },
        onDenied = {
            Log.d("Comprobaciones", "Pasa por el denied")
            Toast.makeText(
                context,
                "Se han denegado los permisos",
                Toast.LENGTH_LONG
            ).show()
            navController.popBackStack()
        }
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        HeaderBox(stringResource(R.string.tituloCreacionPeople))

        Column(
            modifier = modifier
                .padding(horizontal = paddings.xxl)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(modifier = modifier.height(12.dp))

            Text(
                text = stringResource(R.string.subtexto_creacion_people),
                style = MaterialTheme.typography.titleMedium
            )

            // Atributos de tipo String

            IntroductorDeDatosString(
                titulo = "Nombre",
                propiedad = state.name,
                onChange = events.onChangeName
            )

            IntroductorDeDatosString(
                titulo = "Género",
                propiedad = state.gender,
                onChange = events.onChangeGender
            )

            IntroductorDeDatosDate(
                onDateChanged = events.onChangeBirthDate,
                fechaActual = LocalDateTime.now()
            )

            IntroductorDeDatosString(
                titulo = "Color de Ojos",
                propiedad = state.eyeColor,
                onChange = events.onChangeEyeColor
            )

            IntroductorDeDatosString(
                titulo = "Color de Pelo",
                propiedad = state.hairColor,
                onChange = events.onChangeHairColor
            )

            IntroductorDeDatosString(
                titulo = "Color de Piel",
                propiedad = state.skinColor,
                onChange = events.onChangeSkinColor
            )

            // Atributos de tipo Int

            Row (
                modifier = modifier
                    .padding(vertical = paddings.xl)
            ) {
                IntroductorDeDatosInt(
                    titulo = "Planeta Natal (ID)",
                    propiedad = state.homeworld,
                    onChange = events.onChangeHomeworld
                )

                IntroductorDeDatosInt(
                    titulo = "Altura (cm)",
                    propiedad = state.height,
                    onChange = events.onChangeHeight
                )

                IntroductorDeDatosInt(
                    titulo = "Masa (kg)",
                    propiedad = state.mass,
                    onChange = events.onChangeMass,
                    boolean = true
                )
            }

            ExtendedFloatingActionButton(
                onClick = {
                    scope.launch {
                        Log.d("Comprobaciones", "State.name -> ${state.name}")
                        if(events.validate(state.name)){
                            requestNotificationPermissionThenNotify()
                            events.onAddPeople()
                        } else {
                            Toast.makeText(
                                context,
                                "Ya existe un personaje con ese nombre, por favor use otro",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White,
                expanded = true,
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text("CREAR PERSONAJE", fontWeight = FontWeight.Bold) }
            )
            Spacer(modifier = modifier.height(60.dp))
        }
    }
}

//endregion

//region Previews

//? Estas funciones no son previewables.

//endregion