package com.example.erdemo.entities.relation

import androidx.room.Entity

@Entity(primaryKeys = ["studentName,subjectName"])
data class StudentAndSubjectCrossRef(
    val studentName: String,
    val subjectName: String

)
