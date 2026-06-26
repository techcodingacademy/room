package com.example.erdemo.entities.relation

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import com.example.erdemo.entities.Student
import com.example.erdemo.entities.Subject

data class SubjectWithStudent(
    @Embedded val subject: Subject,
    @Relation(
        parentColumn = "subjectName",
        entityColumn = "studentName",
        associateBy = Junction(StudentAndSubjectCrossRef::class)
    )
    val students: List<Student>
)
