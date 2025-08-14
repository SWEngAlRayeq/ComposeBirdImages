package app.bird_images.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.bird_images.domain.usecase.GetRandomBirdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class BirdUiState(
    val imageUrl: String? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class BirdViewModel @Inject constructor(
    private val getBirdImageUseCase: GetRandomBirdUseCase
): ViewModel() {

    private val _state = MutableStateFlow(BirdUiState(isLoading = true))
    val state: StateFlow<BirdUiState> = _state

    init {
        fetchBirdImage()
    }

    fun fetchBirdImage() {
        _state.value = BirdUiState(isLoading = true)
        viewModelScope.launch {
            val response = getBirdImageUseCase()
            if (response.isSuccess){
                _state.value = BirdUiState(imageUrl = response.getOrNull()?.imageUrl)
            } else {
                _state.value = BirdUiState(error = response.exceptionOrNull()?.message)
            }
        }
    }

}