package com.example.starswars.ui.screen.people.creacion

import java.time.LocalDateTime

data class CreacionEdicionPeopleState(
    var name: String = "",
    var gender: String = "",
    var birthDate: LocalDateTime? = null,
    var eyeColor: String = "",
    var hairColor: String = "",
    var skinColor: String = "",
    var height: Int = 0,
    var mass: Int = 0,
    var isInmortal: Boolean = false,
    var homeworld: Int = 0,
    var valid: Boolean = false,
    var add: Boolean = false
) {}
