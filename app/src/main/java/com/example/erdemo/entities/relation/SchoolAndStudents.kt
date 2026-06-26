package com.example.erdemo.entities.relation

import androidx.room.Embedded
import androidx.room.Relation
import com.example.erdemo.entities.School
import com.example.erdemo.entities.Student

data class SchoolAndStudents(
    @Embedded val school: School,
    @Relation(
         parentColumn = "schoolName",
        entityColumn = "schoolName"
    )
    val students: List<Student>
)
