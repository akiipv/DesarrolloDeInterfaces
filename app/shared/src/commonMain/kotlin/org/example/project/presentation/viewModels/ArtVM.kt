package org.example.project.presentation.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.project.domain.repository.ArtRep
import org.example.project.domain.usecase.ArtItems
import org.example.project.domain.usecase.EstateItems
import org.example.project.models.ArtData
import org.example.project.presentation.mapper.toState
import org.example.project.presentation.states.ArtScreenState
import org.example.project.presentation.states.ArtState

class ArtVM(
    private val useCase: ArtItems
) : ViewModel() {
    private val _uiState = MutableStateFlow(ArtScreenState())
    val uiState: StateFlow<ArtScreenState> = _uiState.asStateFlow()

    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        viewModelScope.launch {
            try {
                val domainItems = useCase()
                val uiItems = domainItems.map { it.toState() }

                _uiState.update { currentState ->
                    currentState.copy(items = uiItems)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun selectItem(item: ArtState) {
        _uiState.update { currentState ->
            currentState.copy(selectedItem = item)
        }
    }

    fun clearSelection() {
        _uiState.update { currentState ->
            currentState.copy(selectedItem = null)
        }
    }
}