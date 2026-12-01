package org.example.project.domain.usecase

import org.example.project.domain.repository.EstateRep
import org.example.project.domain.repository.RecipeRep
import org.example.project.models.EstateData
import org.example.project.models.RecipeData

class EstateItems(
    private val repository: EstateRep
) {
    suspend operator fun invoke(): List<EstateData> {
        return repository.getEstateList()
    }
}