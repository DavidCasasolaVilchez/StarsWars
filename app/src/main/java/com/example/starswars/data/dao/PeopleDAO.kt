package com.example.starswars.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.starswars.data.model.People
import kotlinx.coroutines.flow.Flow

@Dao
interface PeopleDAO {

    @Insert
    fun insert(people: People)

    @Insert(onConflict = OnConflictStrategy.ABORT)
    fun insertNoRepetidos(people: People)

    @Delete
    fun delete(people: People)

    @Update
    fun update(people: People)

    @Query("SELECT * FROM people")
    fun getAll(): List<People>

    @Query("SELECT * FROM people WHERE people.id = :id")
    fun getById(id: Int): People


    @Query("SELECT EXISTS(SELECT * FROM people WHERE people.name = :name)")
    fun exists(name: String): Boolean

    @Query("SELECT COUNT(*) FROM people")
    fun size(): Int

    @Query("SELECT * FROM people")
    fun getAllFlow(): Flow<List<People>>

    @Query("SELECT * FROM people ORDER BY people.name COLLATE NOCASE ")
    fun getAllByName(): List<People>

    @Query("SELECT * FROM people ORDER BY people.name COLLATE NOCASE DESC")
    fun getAllByNameDesc(): List<People>


}