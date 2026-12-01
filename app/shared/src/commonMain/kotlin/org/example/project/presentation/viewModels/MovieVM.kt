package org.example.project.presentation.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.project.domain.usecase.EstateItems
import org.example.project.domain.usecase.MovieItems
import org.example.project.models.MovieData
import org.example.project.presentation.mapper.toState
import org.example.project.presentation.states.MovieScreenState
import kotlin.time.Duration.Companion.hours

class MovieVM(
    private val useCase: MovieItems
) : ViewModel() {
    private val _uiState = MutableStateFlow(MovieScreenState())
    val uiState: StateFlow<MovieScreenState> = _uiState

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
}