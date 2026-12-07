package br.com.linuxquest.app.data.repository

import br.com.linuxquest.app.data.model.Command
import br.com.linuxquest.app.data.remote.FirestoreProvider
import br.com.linuxquest.app.util.awaitTask
import com.google.firebase.firestore.FirebaseFirestore

class CommandRepository(
    private val db: FirebaseFirestore = FirestoreProvider.db
) {
    suspend fun getCommands(): Result<List<Command>> = runCatching {
        db.collection(FirestoreProvider.COLLECTION_COMMANDS)
            .get()
            .awaitTask()
            .toObjects(Command::class.java)
    }

    suspend fun getCommandById(id: String): Result<Command?> = runCatching {
        db.collection(FirestoreProvider.COLLECTION_COMMANDS)
            .document(id)
            .get()
            .awaitTask()
            .toObject(Command::class.java)
    }

    suspend fun getCommandsByCategory(category: String): Result<List<Command>> = runCatching {
        db.collection(FirestoreProvider.COLLECTION_COMMANDS)
            .whereEqualTo("category", category)
            .get()
            .awaitTask()
            .toObjects(Command::class.java)
    }
}
