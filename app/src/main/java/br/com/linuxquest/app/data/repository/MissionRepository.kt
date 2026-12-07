package br.com.linuxquest.app.data.repository

import br.com.linuxquest.app.data.model.Mission
import br.com.linuxquest.app.data.remote.FirestoreProvider
import br.com.linuxquest.app.util.awaitTask
import com.google.firebase.firestore.FirebaseFirestore

class MissionRepository(
    private val db: FirebaseFirestore = FirestoreProvider.db
) {
    suspend fun getMissionsByLessonId(lessonId: String): Result<List<Mission>> = runCatching {
        db.collection(FirestoreProvider.COLLECTION_MISSIONS)
            .whereEqualTo("lessonId", lessonId)
            .orderBy("order")
            .get()
            .awaitTask()
            .toObjects(Mission::class.java)
    }

    suspend fun getMissionById(id: String): Result<Mission?> = runCatching {
        db.collection(FirestoreProvider.COLLECTION_MISSIONS)
            .document(id)
            .get()
            .awaitTask()
            .toObject(Mission::class.java)
    }
}
