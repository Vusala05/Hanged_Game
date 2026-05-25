package com.example.gameapplication.domain.repositoryImpl

import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.data.core.constants.AppErrors
import com.example.gameapplication.data.core.constants.FirebaseConstants
import com.example.gameapplication.data.core.util.saveUser
import com.example.gameapplication.data.repository.SignInRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class SignInRepositoryImpl @Inject constructor (
    val firebaseAuth: FirebaseAuth,
    val firebaseFirestore: FirebaseFirestore) : SignInRepository {

        override suspend fun signIn(
        email: String,
        password: String
    ): ContentState<Unit> {
        if (email.isBlank() || password.isBlank()) {
            return ContentState.Error(AppErrors.emptyField)
        }

        return try {
            firebaseAuth
                .signInWithEmailAndPassword(email, password)
                .await()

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

            collection.saveUser(
                userId = user.uid,
                username = "Guest_${user.uid.take(5)}",
                email = null,
                isGuest = true
            )

            ContentState.Success(Unit)

        } catch (e: Exception) {
            ContentState.Error(e.message ?: AppErrors.unknownError)
        }
    }
}