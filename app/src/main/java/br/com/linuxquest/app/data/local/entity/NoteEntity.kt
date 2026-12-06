package br.com.linuxquest.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import br.com.linuxquest.app.data.model.Note

@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val userId: String = "",
    val title: String = "",
    val content: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
) {
    fun toNote(): Note = Note(
        id = id.toString(),
        userId = userId,
        title = title,
        content = content,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}
