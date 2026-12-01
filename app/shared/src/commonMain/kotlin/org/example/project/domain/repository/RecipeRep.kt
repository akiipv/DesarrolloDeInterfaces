package org.example.project.domain.repository

import org.example.project.models.RecipeData

interface RecipeRep {
    fun getRecipeList() : List<RecipeData>
}