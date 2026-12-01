package org.example.project.domain.usecase

import org.example.project.domain.repository.MovieRep
import org.example.project.domain.repository.RecipeRep
import org.example.project.models.MovieData
import org.example.project.models.RecipeData

class MovieItems(
    private val repository: MovieRep
) {
    suspend operator fun invoke(): List<MovieData> {
        return repository.getMovieList()
    }
}