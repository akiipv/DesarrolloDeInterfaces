package org.example.project.data.repository

import org.example.project.data.dto.ArtDto
import org.example.project.data.dto.RecipeDto
import org.example.project.data.mapper.toModel
import org.example.project.domain.repository.ArtRep
import org.example.project.domain.repository.RecipeRep
import org.example.project.models.ArtData
import org.example.project.models.RecipeData

class ArtRepositoryImplement : ArtRep {
    val items = mutableListOf(
        ArtDto(1, "Obra 1", "Melendi", 2002, "Una obra sencilla"),
        ArtDto(2, "Obra 2", "Maluma", 1890, "Loquilla"),
        ArtDto(3, "Obra 3", "Yo", 2026, "Nose")
    )

    override fun getArtList(): List<ArtData> {
        return items.map { it.toModel() }
    }
}