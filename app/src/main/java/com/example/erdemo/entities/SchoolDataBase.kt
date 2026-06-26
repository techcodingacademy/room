package com.example.erdemo.entities

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.erdemo.entities.relation.SchoolDao

@Database(
    entities = [],
    version = 1
)
abstract class SchoolDataBase : RoomDatabase() {
    abstract val schoolDoa: SchoolDao
}