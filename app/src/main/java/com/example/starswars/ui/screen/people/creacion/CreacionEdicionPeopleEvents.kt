package com.example.starswars.ui.screen.people.creacion

import com.example.starswars.data.model.People
import java.time.LocalDateTime


data class CreacionEdicionPeopleEvents (
    val onChangeName: (String) -> Unit,
    val onChangeGender: (String) -> Unit,
    val onChangeBirthDate: (LocalDateTime?) -> Unit,
    val onChangeEyeColor: (String) -> Unit,
    val onChangeHairColor: (String) -> Unit,
    val onChangeSkinColor: (String) -> Unit,
    val onChangeHeight: (Int) -> Unit,
    val onChangeMass: (Int) -> Unit,
    val onChangeIsImmortal: (Boolean) -> Unit,
    val onChangeHomeworld: (Int) -> Unit,
    val onAddPeople: () -> Unit,
    val onEditPeople: suspend (people: People) -> Unit,
    val validate: suspend (String) -> Boolean,
    val onObtainPerson: () -> People
) { }