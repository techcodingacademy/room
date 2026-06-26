package com.example.erdemo.entities.relation

import androidx.room.Embedded
import androidx.room.Relation
import com.example.erdemo.entities.Director
import com.example.erdemo.entities.School

data class SchoolAndDirector(
    @Embedded val school: School,
    @Relation(
        parentColumn = "SchoolName",
        entityColumn = "schoolName"
    )
    val director: Director
)
