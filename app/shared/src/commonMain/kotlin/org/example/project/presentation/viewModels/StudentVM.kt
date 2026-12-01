package org.example.project.presentation.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.project.domain.usecase.EstateItems
import org.example.project.domain.usecase.StudentItems
import org.example.project.models.StudentData
import org.example.project.presentation.mapper.toState
import org.example.project.presentation.states.StudentScreenState
import org.example.project.presentation.states.StudentState

class StudentVM(
    private val useCase: StudentItems
) : ViewModel() {
    private val _uiState = MutableStateFlow(StudentScreenState())
    val uiState: StateFlow<StudentScreenState> = _uiState.asStateFlow()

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

    fun addStudent(name: String?, practice: Double?, theory: Double?) {
        if (!name.isNullOrEmpty() || practice != null || theory != null) {
            val student = StudentData(name!!, theory!!, practice!!)
            _uiState.update { currentState ->
                currentState.copy(items = currentState.items.plus(student.toState()).sortedBy { it.name })
            }
        }
    }
}