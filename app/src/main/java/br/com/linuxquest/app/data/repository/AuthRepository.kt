package br.com.linuxquest.app.data.repository

import br.com.linuxquest.app.data.model.User
import br.com.linuxquest.app.data.remote.FirestoreProvider
import br.com.linuxquest.app.util.SessionManager
import br.com.linuxquest.app.util.awaitTask
import com.google.firebase.firestore.FirebaseFirestore

class AuthRepository(
    private val db: FirebaseFirestore = FirestoreProvider.db
) {
    private val users get() = db.collection(FirestoreProvider.COLLECTION_USERS)

    fun getCurrentUserId(): String? = SessionManager.userId

    suspend fun login(email: String, password: String) {
        val result = users.whereEqualTo("email", email).limit(1).get().awaitTask()
        val user = result.documents.firstOrNull()?.toObject(User::class.java)
            ?: throw Exception("E-mail não encontrado")

        if (user.password != password) throw Exception("Senha incorreta")
        SessionManager.userId = user.id
    }

    suspend fun createAccount(username: String, email: String, password: String) {
        val existing = users.whereEqualTo("email", email).limit(1).get().awaitTask()
        if (!existing.isEmpty) throw Exception("Já existe uma conta com esse e-mail")

        val newUser = User(
            username = username,
            email = email,
            password = password,
            createdAt = System.currentTimeMillis()
        )
        val newDoc = users.add(newUser).awaitTask()
        SessionManager.userId = newDoc.id
    }

    suspend fun getUser(uid: String): User? =
        users.document(uid).get().awaitTask().toObject(User::class.java)

    fun logout() {
        SessionManager.userId = null
    }
}
