package com.example.starswars.ui.screen.people.creacion

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.starswars.R
import com.example.starswars.data.model.People
import com.example.starswars.data.repository.PeopleRepository
import com.example.starswars.network.BaseResult
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberPermissionState
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.time.LocalDateTime


@HiltViewModel
class CreacionPeopleViewModel @Inject constructor(
    private val peopleRepository: PeopleRepository
) : ViewModel() {

    var state by mutableStateOf(CreacionEdicionPeopleState())
        private set

    //region OnChanges
    /**
     * Cambia el nombre del personaje
     */
    fun onNameChange(name: String) {
        state = state.copy(name = name)
    }

    /**
     * Cambia el género del personaje
     */
    fun onGenderChange(gender: String) {
        state = state.copy(gender = gender)
    }

    /**
     * Cambia la fecha de nacimiento del personaje
     */
    fun onBirthDateChange(birthDate: LocalDateTime?) {
        state = state.copy(birthDate = birthDate)
    }

    /**
     * Cambia el color de ojos del personaje
     */
    fun onEyeColorChange(eyeColor: String) {
        state = state.copy(eyeColor = eyeColor)
    }

    /**
     * Cambia el color de pelo del personaje
     */
    fun onHairColorChange(hairColor: String) {
        state = state.copy(hairColor = hairColor)
    }

    /**
     * Cambia el color de piel del personaje
     */
    fun onSkinColorChange(skinColor: String) {
        state = state.copy(skinColor = skinColor)
    }

    /**
     * Cambia la altura del personaje
     */
    fun onHeightChange(height: Int) {
        state = state.copy(height = height)
    }

    /**
     * Cambia el peso del personaje
     */
    fun onMassChange(mass: Int) {
        state = state.copy(mass = mass)
    }

    /**
     * Cambia el estado de inmortalidad del personaje
     */
    fun onIsImmortalChange(isInmortal: Boolean) {
        state = state.copy(isInmortal = isInmortal)
    }

    /**
     * Cambia el planeta de origen del personaje
     */
    fun onHomeworldChange(homeworld: Int) {
        state = state.copy(homeworld = homeworld)
    }
    //endregion

    /**
     * Añade un personaje a la base de datos
     */
    fun addPeople() {
        viewModelScope.launch {
            peopleRepository.addPeople(
                onObtainPeople()
            ).collect {
                resetearForms()
            }
        }
    }

    /**
     * Confirma la edición y la añade a la base de datos
     */
    fun editPeople(people: People) {
        viewModelScope.launch {
            if(validateForm(people.name)) {
                peopleRepository.updatePeople(
                    people.copy(
                        name = state.name,
                        gender = state.gender,
                        birth_date = state.birthDate,
                        birth_year = state.birthDate?.year,
                        eye_color = state.eyeColor,
                        hair_color = state.hairColor,
                        skin_color = state.skinColor,
                        height = state.height,
                        mass = state.mass,
                        is_inmortal = state.isInmortal,
                        homeworld = state.homeworld,
                    )
                ).collect {
                    resetearForms()
                    state = state.copy(add = true)
                }
            }
        }
    }

    /**
     * Resetea los valores del formulario
     */
    private fun resetearForms() {
        onNameChange("")
        onGenderChange("")
        onBirthDateChange(LocalDateTime.now())
        onEyeColorChange("")
        onHairColorChange("")
        onSkinColorChange("")
        onHeightChange(0)
        onMassChange(0)
        onHomeworldChange(0)
    }

    /**
     * Obtiene una persona a través de su ID
     */
    suspend fun searchPeople(id: Int): People? {
        return peopleRepository.getPeople(id)
            .first { result ->
                result is BaseResult.Success || result is BaseResult.Error
            }
            .let { result ->
                when (result) {
                    is BaseResult.Success -> result.data
                    is BaseResult.Error -> null
                }
            }
    }

    /**
     * Valida el formulario
     */
    suspend fun validateForm(name: String) : Boolean {
        return peopleRepository.exists(name)
            .first { result ->
                result is BaseResult.Success || result is BaseResult.Error
            }
            .let { result ->
                when (result) {
                    is BaseResult.Success<Boolean> -> !result.data && state.name.isNotEmpty() &&
                            state.gender.isNotEmpty() && state.birthDate != null && state.eyeColor.isNotEmpty() &&
                            state.hairColor.isNotEmpty() && state.skinColor.isNotEmpty() && state.height != 0 && state.mass != 0
                    is BaseResult.Error -> false
                }
            }

    }


    /**
     * Crea una objeto de la clase People con los datos de el estado
     */
    fun onObtainPeople() : People {
        return People (
            name = state.name,
            gender = state.gender,
            birth_date = state.birthDate,
            birth_year = state.birthDate?.year,
            eye_color = state.eyeColor,
            hair_color = state.hairColor,
            skin_color = state.skinColor,
            height = state.height,
            mass = state.mass,
            is_inmortal = state.isInmortal,
            homeworld = state.homeworld,
        )
    }
}























