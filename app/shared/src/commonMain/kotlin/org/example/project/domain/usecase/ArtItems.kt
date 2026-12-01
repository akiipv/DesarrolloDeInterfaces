package org.example.project.domain.usecase

import org.example.project.domain.repository.ArtRep
import org.example.project.domain.repository.RecipeRep
import org.example.project.models.ArtData
import org.example.project.models.RecipeData

class ArtItems(
    private val repository: ArtRep
) {
    suspend operator fun invoke(): List<ArtData> {
        return repository.getArtList()
    }
}