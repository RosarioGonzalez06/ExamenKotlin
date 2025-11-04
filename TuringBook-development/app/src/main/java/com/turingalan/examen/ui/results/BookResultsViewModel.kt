package com.turingalan.examen.ui.results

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
class TaskListViewModel @Inject constructor(private val savedStateHandle: SavedStateHandle, private val repository: BookRepository): ViewModel(){
    private val _uiState: MutableStateFlow<BookUiState> = MutableStateFlow(BookUiState.Initial)
    val uiState: StateFlow<BookUiState>
        get()= _uiState.asStateFlow()
    init {
        loadTask()
    }
    fun loadTask() {
        viewModelScope.launch {
            _uiState.value = BookUiState.Loading
            val allTasks = repository.readAll()
            //_uiState.value = BookUiState.Success(allTasks.asBookUiState())
        }
    }
}


fun Book.asListItemUiState(): BookItemUiState {
    return BookItemUiState(
        id = this.id,
        title = this.title,
        author=this.author,
        editorial=this.editorial

    )
}


//fun List<Book>.asBookUiState(): Book<BookItemUiState> = this.map(Book::asBookItemUiState)




data class BookItemUiState(
    val id: Long,
    val title: String,
    val author: String,
    val editorial: String
)
sealed class BookUiState {
    object Initial : BookUiState()
    object Loading : BookUiState()
    data class Success(val books: List<BookItemUiState>) : BookUiState()
}
