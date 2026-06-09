package com.example.playervault

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class UiState {
    object Loading : UiState()
    data class Success(val players: List<Player>) : UiState()
    data class Error(val message: String) : UiState()
}

class PlayerViewModel : ViewModel() {
    private val apiService = ApiService.create()

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState

    init {
        fetchPlayers("Manchester_United")
    }

    fun fetchPlayers(team: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val response = apiService.searchPlayers(team)
                _uiState.value = UiState.Success(response.players ?: emptyList())
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun searchPlayers(query: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val response = apiService.searchPlayerByName(query)
                _uiState.value = UiState.Success(response.players ?: emptyList())
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}
