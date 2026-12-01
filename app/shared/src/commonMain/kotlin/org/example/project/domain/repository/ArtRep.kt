package org.example.project.domain.repository

import org.example.project.models.ArtData

interface ArtRep {
    fun getArtList() : List<ArtData>
}