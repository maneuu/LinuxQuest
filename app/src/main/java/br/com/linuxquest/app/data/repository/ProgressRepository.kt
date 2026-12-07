package br.com.linuxquest.app.data.repository

import br.com.linuxquest.app.data.model.User
import br.com.linuxquest.app.data.remote.FirestoreProvider
import br.com.linuxquest.app.util.SessionManager
import br.com.linuxquest.app.util.awaitTask
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions

class ProgressRepository(
    private val db: FirebaseFirestore = FirestoreProvider.db
) {
    suspend fun getProgress(): User {
        val uid = SessionManager.userId ?: return User()
        return db.collection(FirestoreProvider.COLLECTION_USERS)
            .document(uid)
            .get()
            .awaitTask()
            .toObject(User::class.java) ?: User()
    }

    suspend fun completeMission(missionId: String, lessonId: String, xpReward: Int) {
        val uid = SessionManager.userId ?: return
        val progress = getProgress()
        if (progress.completedMissions.contains(missionId)) return

        val changes = mapOf(
            "xp" to FieldValue.increment(xpReward.toLong()),
            "completedMissions" to FieldValue.arrayUnion(missionId),
            "completedLessons" to FieldValue.arrayUnion(lessonId)
        )
        db.collection(FirestoreProvider.COLLECTION_USERS)
            .document(uid)
            .set(changes, SetOptions.merge())
            .awaitTask()
    }
}
