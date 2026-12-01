package org.example.project.domain.repository

import org.example.project.models.MovieData

interface MovieRep {
    fun getMovieList() : List<MovieData>
}