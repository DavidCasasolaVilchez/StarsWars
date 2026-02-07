package com.example.starswars.ui.screen.people.listado

import com.example.starswars.data.model.People


sealed class PeopleListState() {

    data object Loading : PeopleListState()

    data object NoData : PeopleListState()

    data class Success(val data: List<People>) : PeopleListState()
    data class Error(val message: String) : PeopleListState()
}