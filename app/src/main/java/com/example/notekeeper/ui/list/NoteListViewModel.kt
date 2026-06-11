package com.example.notekeeper.ui.list
import androidx.lifecycle.*
import com.example.notekeeper.data.model.Note
import com.example.notekeeper.data.repository.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NoteListViewModel @Inject constructor(private val repository: NoteRepository) : ViewModel() {
    private val searchQuery = MutableLiveData("")
    val notes: LiveData<List<Note>> = searchQuery.switchMap { query ->
        if (query.isNullOrBlank()) repository.allNotes.asLiveData()
        else repository.searchNotes(query).asLiveData()
    }
    fun setSearchQuery(q: String) { searchQuery.value = q }
    fun deleteNote(note: Note) { viewModelScope.launch { repository.deleteNote(note) } }
}
