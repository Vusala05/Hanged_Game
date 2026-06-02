package com.example.gameapplication.domain.repositoryImpl

import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.data.core.constants.AppErrors
import com.example.gameapplication.data.core.constants.FirebaseConstants
import com.example.gameapplication.data.core.util.saveUser
import com.example.gameapplication.data.repository.SignInRepository
import com.example.gameapplication.domain.SessionManager
import com.example.gameapplication.domain.UserSession
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class SignInRepositoryImpl @Inject constructor (
    val firebaseAuth: FirebaseAuth,
    val firebaseFirestore: FirebaseFirestore,
    val sessionManager: SessionManager) : SignInRepository {

    override suspend fun signIn(email: String, password: String): ContentState<Unit> {

        if (email.isBlank() || password.isBlank()) {
            return ContentState.Error(AppErrors.emptyField)
        }

        return try {

            firebaseAuth.signInWithEmailAndPassword(email, password).await()

            val uid = firebaseAuth.currentUser?.uid ?: ""

            val doc = firebaseFirestore
                .collection("users")
                .document(uid)
                .get()
                .await()

            val username = doc.getString("username") ?: ""

           /* sessionManager.currentUser = UserSession(
                userId = uid,
                userName = username,
                isGuest = false
            )*/

            ContentState.Success(Unit)

        } catch (e: Exception) {
            ContentState.Error(e.message ?: AppErrors.unknownError)
        }
    }


    override suspend fun signInAsGuest(): ContentState<Unit> {
        val collection = firebaseFirestore.collection(FirebaseConstants.users)
        return try {

            val authResult = firebaseAuth
                .signInAnonymously()
                .await()

            val user = authResult.user
                ?: return ContentState.Error(AppErrors.unknownError)

            val username = "Guest_${user.uid.take(5)}"
            collection.saveUser(
                userId = user.uid,
                username = username ,
                email = null,
                isGuest = true
            )


           /* sessionManager.currentUser = UserSession(
                userId = firebaseAuth.currentUser?.uid ?: "",
                userName = username,
                isGuest = true
            )*/

            ContentState.Success(Unit)

        } catch (e: Exception) {
            ContentState.Error(e.message ?: AppErrors.unknownError)
        }
    }
}