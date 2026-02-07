package com.example.starswars.ui.screen.people.listado

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.starswars.data.model.People
import com.example.starswars.data.repository.PeopleRepository
import com.example.starswars.network.BaseResult
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


@HiltViewModel
class PeopleListViewModel @Inject constructor(
    private val peopleRepository: PeopleRepository
) : ViewModel() {
    private val _state = MutableStateFlow<PeopleListState>(PeopleListState.Loading)
    val state: StateFlow<PeopleListState> = _state.asStateFlow()

    var ascend by mutableStateOf<Boolean>(true)

    /**
     * Función que obtiene datos de la base de datos
     */
    fun getData() {
        viewModelScope.launch {
            Log.d("Comprobaciones", "Pasa por getData")
            _state.value = PeopleListState.Loading
            peopleRepository.getPeople().collect { result ->
                Log.d("Comprobaciones", "Pasa por Collect")
                (result as BaseResult.Success).data.forEach { people -> Log.d("Comprobaciones", "${people.name}") }
                when (result) {
                    is BaseResult.Success -> {
                        _state.value = if (result.data.isEmpty()) {
                            Log.d("Comprobaciones", "Vacío")
                            PeopleListState.NoData
                        } else {
                            PeopleListState.Success(result.data)
                        }
                    }
                    is BaseResult.Error -> {
                        _state.value = PeopleListState.NoData
                        Log.d("Comprobaciones", "${result.exception.message}")
                    }
                }
            }
        }
    }

    /**
     * Función que obtiene datos de la base de datos filtrados por nombre
     */
    fun getDataFilteredByName() {
        viewModelScope.launch {
            _state.value = PeopleListState.Loading
            peopleRepository.getPeopleByName(ascend).collect { result ->
                //(result as BaseResult.Success).data.forEach { people -> Log.d("Comprobaciones", "${people.name}") }
                when (result) {
                    is BaseResult.Success -> {
                        _state.value = if (result.data.isEmpty()) {
                            PeopleListState.NoData
                        } else {
                            ascend = !ascend
                            PeopleListState.Success(result.data)
                        }
                    }
                    is BaseResult.Error -> {
                        _state.value = PeopleListState.NoData
                    }
                }
            }
        }
    }


    /**
     * Función que borra un personaje de la base de datos
     */
    fun delete(people: People) {
        viewModelScope.launch {
            peopleRepository.delete(people).collect {  }
            getData()
        }
    }
}


















