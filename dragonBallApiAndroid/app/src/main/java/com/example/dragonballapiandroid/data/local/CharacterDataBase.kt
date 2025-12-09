package com.example.dragonballapiandroid.data.local

import androidx.room.Database
import androidx.room.RoomDatabase



@Database(entities= [CharacterEntity::class], version = 1, exportSchema = false)

abstract class CharacterDataBase(): RoomDatabase() {
    abstract fun getCharacterDao(): CharacterDao
}