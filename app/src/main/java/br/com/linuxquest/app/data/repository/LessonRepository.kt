package br.com.linuxquest.app.data.repository

import br.com.linuxquest.app.data.model.Lesson
import br.com.linuxquest.app.data.remote.FirestoreProvider
import br.com.linuxquest.app.util.awaitTask
import com.google.firebase.firestore.FirebaseFirestore

class LessonRepository(
    private val db: FirebaseFirestore = FirestoreProvider.db
) {
    suspend fun getLessonsByLevelId(levelId: String): Result<List<Lesson>> = runCatching {
        db.collection(FirestoreProvider.COLLECTION_LESSONS)
            .whereEqualTo("levelId", levelId)
            .orderBy("order")
            .get()
            .awaitTask()
            .toObjects(Lesson::class.java)
    }

    suspend fun getLessonById(id: String): Result<Lesson?> = runCatching {
        db.collection(FirestoreProvider.COLLECTION_LESSONS)
            .document(id)
            .get()
            .awaitTask()
            .toObject(Lesson::class.java)
    }
}
