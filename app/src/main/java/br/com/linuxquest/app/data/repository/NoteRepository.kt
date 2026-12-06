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
    private fun currentUserId(): String {
        return SessionManager.userId ?: "guest_user"
    }

    fun getNotesFlow(): Flow<List<Note>> {
        return noteDao.getNotesByUser(currentUserId()).map { entities ->
            entities.map { it.toNote() }
        }
    }

    suspend fun getNotes(): List<Note> {
        return getNotesFlow().first()
    }

    suspend fun addNote(title: String, content: String) {
        val now = System.currentTimeMillis()
        val entity = NoteEntity(
            userId = currentUserId(),
            title = title,
            content = content,
            createdAt = now,
            updatedAt = now
        )
        noteDao.insertNote(entity)
    }

    suspend fun updateNote(id: String, title: String, content: String) {
        val now = System.currentTimeMillis()
        val noteId = id.toLongOrNull() ?: return
        val entity = NoteEntity(
            id = noteId,
            userId = currentUserId(),
            title = title,
            content = content,
            createdAt = now,
            updatedAt = now
        )
        noteDao.updateNote(entity)
    }

    suspend fun deleteNote(id: String) {
        val noteId = id.toLongOrNull() ?: return
        noteDao.deleteNoteById(noteId)
    }
}
