package org.example.project.data.repository

import org.example.project.data.dto.RecipeDto
import org.example.project.data.mapper.toModel
import org.example.project.domain.repository.RecipeRep
import org.example.project.models.RecipeData

class RecipeRepositoryImplement : RecipeRep {
    val items = mutableListOf(
        RecipeDto("Tarta de queso", "Postre", 24, false),
        RecipeDto("Tortilla de patatas", "Plato principal", 35, true),
        RecipeDto("Ensalada César", "Entrante", 15, false)
    )

    override fun getRecipeList(): List<RecipeData> {
        return items.map { it.toModel() }
    }
}