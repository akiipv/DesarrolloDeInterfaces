package org.example.project.domain.repository

import org.example.project.models.StudentData

interface StudentRep {
    fun getStudentList() : List<StudentData>
}