package org.example.project.domain.repository

import org.example.project.models.EstateData

interface EstateRep {
    fun getEstateList() : List<EstateData>
}