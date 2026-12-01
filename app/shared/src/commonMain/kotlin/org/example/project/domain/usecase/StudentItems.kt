package org.example.project.domain.usecase

import org.example.project.domain.repository.RecipeRep
import org.example.project.domain.repository.StudentRep
import org.example.project.models.RecipeData
import org.example.project.models.StudentData

class StudentItems(
    private val repository: StudentRep
) {
    suspend operator fun invoke(): List<StudentData> {
        return repository.getStudentList()
    }
}