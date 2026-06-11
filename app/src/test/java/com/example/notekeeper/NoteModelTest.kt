package com.example.notekeeper
import com.example.notekeeper.data.model.Note
import org.junit.Assert.*
import org.junit.Test

class NoteModelTest {
    @Test fun `default id is zero`() = assertEquals(0L, Note(title="T", content="C").id)
    @Test fun `copy updates fields`() { val n = Note(id=1L, title="A", content="B").copy(title="Z"); assertEquals("Z", n.title); assertEquals(1L, n.id) }
    @Test fun `photoPath defaults to null`() = assertNull(Note(title="T", content="C").photoPath)
    @Test fun `photoPath stored correctly`() = assertEquals("/p.jpg", Note(title="T", content="C", photoPath="/p.jpg").photoPath)
    @Test fun `createdAt set on creation`() { val b = System.currentTimeMillis(); val n = Note(title="T", content="C"); val a = System.currentTimeMillis(); assertTrue(n.createdAt in b..a) }
    @Test fun `equal notes compare correctly`() { val ts = 1000L; assertEquals(Note(1L,"A","B",null,ts,ts), Note(1L,"A","B",null,ts,ts)) }
}
