package com.example.starswars.data.repository

import android.util.Log
import com.example.starswars.data.dao.PeopleDAO
import com.example.starswars.data.model.People
import com.example.starswars.data.model.PeopleException
import com.example.starswars.network.BaseResult
import jakarta.inject.Inject
import jakarta.inject.Singleton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch

@Singleton
class PeopleRepository @Inject constructor(
    private val peopleDAO: PeopleDAO
) {
    // Para mantener actualizada siempre la base de datos
    private val _peoples = MutableStateFlow<List<People>>(emptyList())
    val peoples: StateFlow<List<People>> = _peoples.asStateFlow()

    /**
     * Es una serie de instrucciones que se ejecutan al instanciar la clase
     */
    init {
        initialice()
    }

    /**
     * Inicia el dataset añadiendo 5 objetos de ejemplo
     */
    private fun initialice() {
        // En un entorno profesional, el ViewModel suele colectar directamente del DAO,
        // pero si quieres que el repositorio mantenga el estado:
        CoroutineScope(Dispatchers.IO).launch {
            peopleDAO.getAllFlow().collect { list ->
                _peoples.value = list
            }
        }
    }

    /**
     * Comprueba si existe un personaje con ese nombre
     */
    fun exists(name : String): Flow<BaseResult<Boolean>> = flow {
        try {
            emit(BaseResult.Success(peopleDAO.exists(name)))
        } catch (e: Exception) {
            emit(BaseResult.Error(PeopleException.AlreadyExists))
        }
    }.flowOn(Dispatchers.IO)


    /**
     * Añade un objeto a la lista y la actualiza
     */
    fun addPeople(people : People): Flow<BaseResult<People>> = flow {
        try {
            peopleDAO.insertNoRepetidos(people)
            emit(BaseResult.Success(people))
        } catch (e: Exception) {
            emit(BaseResult.Error(PeopleException.AlreadyExists))
        }
    }.flowOn(Dispatchers.IO) // Ejecuta la operación en un hilo distinto del main


    /**
     * Elimina una Persona de la BD
     */
    fun delete(people: People) : Flow<BaseResult<Boolean>> = flow{
        try {
            Log.d("Comprobaciones", "Ha pasado por el delete")
            peopleDAO.delete(people)
            emit(BaseResult.Success(true))
        } catch (e: Exception) {
            emit(BaseResult.Error(PeopleException.NotFound))
        }
    }.flowOn(Dispatchers.IO)


    /**
     * Devuelve el tamaño de la lista.
     */
    fun getSize() : Flow<Int> = flow {
        emit(peopleDAO.size())
    }.flowOn(Dispatchers.IO)

    /**
     * Actualiza un personaje existente en la lista
     * @param people El personaje con los datos actualizados
     * @return BaseResult con el personaje actualizado o error si no se encuentra
     */
    fun updatePeople(people: People): Flow<BaseResult<People>> = flow {
        try {
            peopleDAO.update(people)
            emit(BaseResult.Success(people))
        } catch (e: Exception) {
            emit(BaseResult.Error(PeopleException.NotFound))
        }
    }.flowOn(Dispatchers.IO)


    /**
     * Obtiene un objeto de la lista por su id, hace uso de BaseResult para que en caso de ser incorrecto devuelve una excepción, y en caso de
     * ser correcto devuelve el objeto.
     */
    fun getPeople(id: Int): Flow<BaseResult<People>> = flow{
        try {
            val people = peopleDAO.getById(id)
            emit(BaseResult.Success(people))
        } catch (e: Exception) {
            emit(BaseResult.Error(PeopleException.NotFound))
        }
    }.flowOn(Dispatchers.IO)

    fun getPeople(): Flow<BaseResult<List<People>>> = flow {
        try {
            val peoples = peopleDAO.getAll()
            peoples.forEach {p -> Log.d("Comprobaciones", "${p.name}") }
            emit(BaseResult.Success(peoples))
        } catch (e: Exception) {
            emit(BaseResult.Error(PeopleException.NotFound))
        }
    }.flowOn(Dispatchers.IO)


    /**
     * Devuelve todos los personajes ordenados por nombre
     */
    fun getPeopleByName(ascend: Boolean): Flow<BaseResult<List<People>>> = flow{
        try {
            var peoples: List<People>

            if (ascend) {
                peoples = peopleDAO.getAllByName()
            }
            else {
                peoples = peopleDAO.getAllByNameDesc()
            }

            emit(BaseResult.Success(peoples))
        } catch (e: Exception) {
            emit(BaseResult.Error(PeopleException.NotFound))
        }
    }.flowOn(Dispatchers.IO)

}