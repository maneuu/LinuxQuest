package br.com.linuxquest.app.data.repository

import br.com.linuxquest.app.data.model.Level
import br.com.linuxquest.app.data.remote.FirestoreProvider
import br.com.linuxquest.app.util.awaitTask
import com.google.firebase.firestore.FirebaseFirestore

class LevelRepository(
    private val db: FirebaseFirestore = FirestoreProvider.db
) {
    suspend fun getLevels(): Result<List<Level>> = runCatching {
        db.collection(FirestoreProvider.COLLECTION_LEVELS)
            .orderBy("order")
            .get()
            .awaitTask()
            .toObjects(Level::class.java)
    }

    suspend fun getLevelById(id: String): Result<Level?> = runCatching {
        db.collection(FirestoreProvider.COLLECTION_LEVELS)
            .document(id)
            .get()
            .awaitTask()
            .toObject(Level::class.java)
    }
}
