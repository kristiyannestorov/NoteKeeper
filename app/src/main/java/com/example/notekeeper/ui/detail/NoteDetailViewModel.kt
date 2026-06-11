package com.example.notekeeper.ui.detail
import androidx.lifecycle.*
import com.example.notekeeper.data.model.Note
import com.example.notekeeper.data.repository.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NoteDetailViewModel @Inject constructor(private val repository: NoteRepository) : ViewModel() {
    private val _note = MutableLiveData<Note?>()
    val note: LiveData<Note?> = _note
    private val _deleteComplete = MutableLiveData<Boolean>()
    val deleteComplete: LiveData<Boolean> = _deleteComplete

    fun loadNote(id: Long) { viewModelScope.launch { _note.value = repository.getNoteById(id) } }
    fun deleteNote() { viewModelScope.launch { _note.value?.let { repository.deleteNote(it); _deleteComplete.value = true } } }
}
