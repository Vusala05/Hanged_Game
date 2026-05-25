package com.example.gameapplication.data.core.util


import com.google.firebase.Timestamp
import com.google.firebase.firestore.CollectionReference
import kotlinx.coroutines.tasks.await

suspend fun CollectionReference.saveUser(
    userId: String,
    username: String,
    email: String?,
    isGuest: Boolean
) {
    val userMap = hashMapOf(
        "userId" to userId,
        "username" to username,
        "isGuest" to isGuest,
        "createdAt" to Timestamp.now()
    )

    email?.let {
        userMap["email"] = it
    }

    this.document(userId)
        .set(userMap)
        .await()
}