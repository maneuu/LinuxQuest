package br.com.linuxquest.app.data.repository

import br.com.linuxquest.app.data.model.Achievement
import br.com.linuxquest.app.data.remote.FirestoreProvider
import br.com.linuxquest.app.util.awaitTask
import com.google.firebase.firestore.FirebaseFirestore

class AchievementRepository(
    private val db: FirebaseFirestore = FirestoreProvider.db
) {
    suspend fun getAchievements(): Result<List<Achievement>> = runCatching {
        db.collection(FirestoreProvider.COLLECTION_ACHIEVEMENTS)
            .get()
            .awaitTask()
            .toObjects(Achievement::class.java)
    }

    suspend fun getAchievementById(id: String): Result<Achievement?> = runCatching {
        db.collection(FirestoreProvider.COLLECTION_ACHIEVEMENTS)
            .document(id)
            .get()
            .awaitTask()
            .toObject(Achievement::class.java)
    }
}
