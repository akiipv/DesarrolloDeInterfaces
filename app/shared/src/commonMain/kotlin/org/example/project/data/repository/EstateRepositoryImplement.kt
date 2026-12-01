package org.example.project.data.repository

import org.example.project.data.dto.EstateDto
import org.example.project.data.dto.RecipeDto
import org.example.project.data.mapper.toModel
import org.example.project.domain.repository.EstateRep
import org.example.project.domain.repository.RecipeRep
import org.example.project.models.EstateData
import org.example.project.models.RecipeData

class EstateRepositoryImplement : EstateRep {
    val items = mutableListOf(
        EstateDto(1, "Finca finquette", "Lechuga de agua", 44, true),
        EstateDto(2, "Lejana Pradera", "Mango menta", 37, false),
        EstateDto(3, "Las Pozas de Marea", "Remolacha corazón", 46, false)
    )

    override fun getEstateList(): List<EstateData> {
        return items.map { it.toModel() }
    }
}