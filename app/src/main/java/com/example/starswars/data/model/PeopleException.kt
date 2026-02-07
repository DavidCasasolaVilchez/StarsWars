package com.example.starswars.data.model

sealed class PeopleException(message : String) : Exception(message) {
    data object NotFound : PeopleException("El personaje no se encuentra en la base de datos")
    data object AlreadyExists : PeopleException("El personaje ya existe en la base de datos")
}