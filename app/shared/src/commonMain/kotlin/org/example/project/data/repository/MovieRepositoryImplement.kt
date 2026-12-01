package org.example.project.data.repository

import org.example.project.data.dto.MovieDto
import org.example.project.data.dto.RecipeDto
import org.example.project.data.mapper.toModel
import org.example.project.domain.repository.MovieRep
import org.example.project.domain.repository.RecipeRep
import org.example.project.models.MovieData
import org.example.project.models.RecipeData
import kotlin.time.Duration.Companion.hours

class MovieRepositoryImplement : MovieRep {
    val items = mutableListOf(
        MovieDto("Campanilla", "Fantasía", 1.3.hours),
        MovieDto("La Bella y la Bestia", "Animación", 1.25.hours),
        MovieDto("El Padrino", "Drama", 2.5.hours)
    )

    override fun getMovieList(): List<MovieData> {
        return items.map { it.toModel() }
    }
}