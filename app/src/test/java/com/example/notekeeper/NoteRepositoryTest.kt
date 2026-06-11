package com.example.notekeeper
import com.example.notekeeper.data.database.NoteDao
import com.example.notekeeper.data.model.Note
import com.example.notekeeper.data.repository.NoteRepository
import io.mockk.*
import io.mockk.impl.annotations.MockK
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class NoteRepositoryTest {
    @MockK lateinit var noteDao: NoteDao
    lateinit var repository: NoteRepository

    @Before fun setUp() { MockKAnnotations.init(this); repository = NoteRepository(noteDao) }
    @After fun tearDown() { unmockkAll() }

    @Test fun `insertNote returns id`() = runTest { val n = Note(title="T", content="C"); coEvery { noteDao.insertNote(n) } returns 42L; assertEquals(42L, repository.insertNote(n)) }
    @Test fun `deleteNote calls dao`() = runTest { val n = Note(id=1L, title="T", content="C"); coEvery { noteDao.deleteNote(n) } just Runs; repository.deleteNote(n); coVerify { noteDao.deleteNote(n) } }
    @Test fun `updateNote calls dao`() = runTest { val n = Note(id=1L, title="T", content="C"); coEvery { noteDao.updateNote(n) } just Runs; repository.updateNote(n); coVerify { noteDao.updateNote(n) } }
    @Test fun `getNoteById returns note`() = runTest { val n = Note(id=5L, title="T", content="C"); coEvery { noteDao.getNoteById(5L) } returns n; assertEquals(n, repository.getNoteById(5L)) }
    @Test fun `getNoteById returns null when missing`() = runTest { coEvery { noteDao.getNoteById(99L) } returns null; assertNull(repository.getNoteById(99L)) }
}
