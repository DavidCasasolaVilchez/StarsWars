package com.example.starswars.data.model

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.starswars.R
import kotlinx.parcelize.Parcelize
import java.time.LocalDateTime

@Entity
@Parcelize
data class People(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    var name: String = "",
    var gender: String = "",
    var birth_date: LocalDateTime? = null,
    var birth_year: Int? = 1000,
    var eye_color: String = "",
    var hair_color: String = "",
    var skin_color: String = "",
    var height: Int = 0,
    var mass: Int = 0,
    var is_inmortal: Boolean = false,
    var homeworld: Int = 0,
) : Parcelable {
    val categoriaPeso: Int
        get() {
            return when (mass) {
                in 0..65 -> R.drawable.pluma_icon
                in 66..110 -> R.drawable.people_icon
                else -> R.drawable.yunque_icon
            }
        }
}
