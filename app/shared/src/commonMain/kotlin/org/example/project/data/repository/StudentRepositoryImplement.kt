package org.example.project.data.repository

import org.example.project.data.dto.RecipeDto
import org.example.project.data.dto.StudentDto
import org.example.project.data.mapper.toModel
import org.example.project.domain.repository.RecipeRep
import org.example.project.domain.repository.StudentRep
import org.example.project.models.RecipeData
import org.example.project.models.StudentData

class StudentRepositoryImplement : StudentRep {
    val items = mutableListOf(
        StudentDto("Alejandro", 5.00, 6.70),
        StudentDto("Isa", 6.70, 3.00),
        StudentDto("Jivars", 8.00, 4.00)
    )

    override fun getStudentList(): List<StudentData> {
        return items.map { it.toModel() }
    }
}