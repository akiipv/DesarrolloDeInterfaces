package org.example.project.domain.usecase

import org.example.project.domain.repository.RecipeRep
import org.example.project.models.RecipeData

class RecipeItems(
    private val repository: RecipeRep
) {
    suspend operator fun invoke(): List<RecipeData> {
        return repository.getRecipeList()
    }
}