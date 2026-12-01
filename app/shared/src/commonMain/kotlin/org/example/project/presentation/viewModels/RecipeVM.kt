package org.example.project.presentation.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.project.domain.usecase.EstateItems
import org.example.project.domain.usecase.RecipeItems
import org.example.project.models.RecipeData
import org.example.project.presentation.mapper.toState
import org.example.project.presentation.states.RecipeScreenState

class RecipeVM(
    private val useCase: RecipeItems
) : ViewModel() {
    private val _uiState = MutableStateFlow(RecipeScreenState())
    val uiState: StateFlow<RecipeScreenState> = _uiState.asStateFlow()

    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        viewModelScope.launch {
            try {
                val domainItems = useCase()
                val uiItems = domainItems.map { it.toState() }

                _uiState.update { currentState ->
                    currentState.copy(recipies = uiItems)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun modifyFavorite(name: String) {
        _uiState.update { currentState ->
            currentState.copy(
                recipies = currentState.recipies.map { item ->
                    if (item.name == name) item.copy(favorite = if (item.favorite == "⭐") "" else "⭐")
                    else item
                }
            )
        }
    }
}