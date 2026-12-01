package org.example.project.presentation.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.project.domain.usecase.EstateItems
import org.example.project.models.EstateData
import org.example.project.presentation.mapper.toState
import org.example.project.presentation.states.EstateScreenState
import kotlin.collections.copy

class EstateVM(
    private val useCase: EstateItems
) : ViewModel() {
    private val _uiState = MutableStateFlow(EstateScreenState())
    val uiState: StateFlow<EstateScreenState> = _uiState.asStateFlow()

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

    fun modifyWaterNeed(id: Int) {
        _uiState.update { currentState ->
            currentState.copy(
                items = currentState.items.map { item ->
                    if (item.id == id) item.copy(needsWater = !item.needsWater)
                    else item
                }
            )
        }
    }
}