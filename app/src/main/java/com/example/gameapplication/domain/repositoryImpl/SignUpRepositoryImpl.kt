package com.example.gameapplication.domain.repositoryImpl

import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.data.core.constants.AppErrors
import com.example.gameapplication.data.core.constants.FirebaseConstants
import com.example.gameapplication.data.core.util.saveUser
import com.example.gameapplication.data.repository.SignUpRepository
import com.example.gameapplication.domain.SessionManager
import com.example.gameapplication.domain.UserSession
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class SignUpRepositoryImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth,
    private val firebaseFirestore: FirebaseFirestore,
    val sessionManager: SessionManager
) : SignUpRepository {

    private val collection = firebaseFirestore.collection(FirebaseConstants.users)

    override suspend fun signUpAsAuth(email: String, password: String, username: String): ContentState<Unit> {

        if (email.isBlank() || password.isBlank() || username.isBlank()) {
            return ContentState.Error(AppErrors.emptyField)
        }
        return try {
            val authResult = firebaseAuth
                .createUserWithEmailAndPassword(email, password)
                .await()

            val user = authResult.user ?: return ContentState.Error(AppErrors.unknownError)

            collection.saveUser(
                userId = user.uid,
                username = username,
                email = email,
                isGuest = false
            )
            /*sessionManager.currentUser = UserSession(
                userName = username,
                userId = user.uid,
                isGuest = false
            )*/

            ContentState.Success(Unit)

        } catch (e: Exception) {
            ContentState.Error(e.message ?: AppErrors.unknownError)
        }
    }

}