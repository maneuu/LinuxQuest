package br.com.linuxquest.app.data.repository

import br.com.linuxquest.app.data.local.dao.NoteDao
import br.com.linuxquest.app.data.local.entity.NoteEntity
import br.com.linuxquest.app.data.model.Note
import br.com.linuxquest.app.util.SessionManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class NoteRepository(
    private val noteDao: NoteDao
) {
    private fun currentUserId(): String = SessionManager.userId ?: "guest_user"

    fun getNotesFlow(): Flow<List<Note>> =
        noteDao.getNotesByUser(currentUserId()).map { list -> list.map { it.toNote() } }

    suspend fun getNotes(): List<Note> = getNotesFlow().first()

    suspend fun addNote(title: String, content: String) {
        val now = System.currentTimeMillis()
        noteDao.insertNote(
            NoteEntity(
                userId = currentUserId(),
                title = title,
                content = content,
                createdAt = now,
                updatedAt = now
            )
        )
    }

    suspend fun updateNote(id: String, title: String, content: String) {
        val noteId = id.toLongOrNull() ?: return
        val now = System.currentTimeMillis()
        noteDao.updateNote(
            NoteEntity(
                id = noteId,
                userId = currentUserId(),
                title = title,
                content = content,
                createdAt = now,
                updatedAt = now
            )
        )
    }

    suspend fun deleteNote(id: String) {
        val noteId = id.toLongOrNull() ?: return
        noteDao.deleteNoteById(noteId)
    }
}
