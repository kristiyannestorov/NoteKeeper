package com.example.notekeeper.ui.addedit
import androidx.lifecycle.*
import com.example.notekeeper.data.model.Note
import com.example.notekeeper.data.repository.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddEditNoteViewModel @Inject constructor(private val repository: NoteRepository) : ViewModel() {
    private val _note = MutableLiveData<Note?>()
    val note: LiveData<Note?> = _note
    private val _saveComplete = MutableLiveData<Boolean>()
    val saveComplete: LiveData<Boolean> = _saveComplete
    private val _photoPath = MutableLiveData<String?>()
    val photoPath: LiveData<String?> = _photoPath

    fun loadNote(id: Long) {
        if (id == -1L) return
        viewModelScope.launch {
            _note.value = repository.getNoteById(id)
            _photoPath.value = _note.value?.photoPath
        }
    }

    fun setPhotoPath(path: String?) { _photoPath.value = path }

    fun saveNote(title: String, content: String) {
        if (title.isBlank()) return
        viewModelScope.launch {
            val existing = _note.value
            if (existing == null) {
                repository.insertNote(Note(title = title.trim(), content = content.trim(), photoPath = _photoPath.value))
            } else {
                repository.updateNote(existing.copy(title = title.trim(), content = content.trim(), photoPath = _photoPath.value, updatedAt = System.currentTimeMillis()))
            }
            _saveComplete.value = true
        }
    }
}
