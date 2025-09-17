package com.huz.jetpackcompose.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.huz.jetpackcompose.data.model.DummyItem
import com.huz.jetpackcompose.data.repository.DummyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val dummyRepository: DummyRepository
) : ViewModel() {

    // Private MutableStateFlow that can be updated from this ViewModel
    private val _dummyItems = MutableStateFlow<List<DummyItem>>(emptyList())
    // Public immutable StateFlow that the UI can observe
    val dummyItems: StateFlow<List<DummyItem>> = _dummyItems.asStateFlow()

    // Could also expose a UI state class for more complex screens (e.g., including loading/error states)
    // data class HomeUiState(
    //     val items: List<DummyItem> = emptyList(),
    //     val isLoading: Boolean = false,
    //     val error: String? = null
    // )
    // private val _uiState = MutableStateFlow(HomeUiState())
    // val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        fetchDummyItems()
    }

    private fun fetchDummyItems() {
        viewModelScope.launch {
            // _uiState.value = _uiState.value.copy(isLoading = true) // Example for HomeUiState
            dummyRepository.getDummyItems()
                .catch { exception ->
                    // Handle error, e.g., update UI state with error message
                    // _uiState.value = _uiState.value.copy(isLoading = false, error = exception.message)
                    _dummyItems.value = emptyList() // Or handle error appropriately
                    // Log the error or show a snackbar/toast
                }
                .collect { items ->
                    _dummyItems.value = items
                    // _uiState.value = _uiState.value.copy(isLoading = false, items = items, error = null)
                }
        }
    }
}
