package org.example.project.presentation.states

import org.example.project.models.ArtData

data class ArtScreenState(
    val items: List<ArtState> = emptyList(),
    val selectedItem: ArtState? = null
)