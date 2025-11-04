package com.turingalan.examen.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.turingalan.examen.data.model.Book
import com.turingalan.examen.data.repository.BookRepository
import com.turingalan.examen.destinations
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookDetailViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    private val BookRepository: BookRepository,


    ): ViewModel() {
    private val _uiState= MutableStateFlow(DetailUiState())
    val uiState: StateFlow<DetailUiState>
            =_uiState.asStateFlow()
    private var taskId: Long = 0
    init {
        viewModelScope.launch {
            val route= savedStateHandle.toRoute<destinations.Detail>()
            taskId=route.id
            loadTask()
        }


    }
    private fun loadTask() {
        viewModelScope.launch {
            val task = BookRepository.readOne(taskId)
            task?.let {
                _uiState.value = it.toDetailUiState()
            }
        }
    }

    fun Book.toDetailUiState(): DetailUiState = DetailUiState(
        title = this.title,
        author = this.author,
        editorial = this.editorial,
        isbn = this.isbn,
        publicationYear = this.publicationYear.toString(),
        editionYear = this.editionYear.toString(),
    )
}
data class DetailUiState(
    val title:String="",
    val author:String="",
    val editorial:String="",
    val isbn:String="",
    val publicationYear:String="",
    val editionYear:String="",
    val isDone:Boolean= false,
)
