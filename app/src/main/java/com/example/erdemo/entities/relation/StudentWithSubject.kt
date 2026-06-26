package com.example.erdemo.entities.relation

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import com.example.erdemo.entities.Student
import javax.security.auth.Subject

data class StudentWithSubject(
    @Embedded val student: Student,
    @Relation(
        parentColumn = "studentName",
        entityColumn = "subjectName",
        associateBy = Junction(StudentAndSubjectCrossRef::class)
    )
   val subjects:List<Subject>
)
