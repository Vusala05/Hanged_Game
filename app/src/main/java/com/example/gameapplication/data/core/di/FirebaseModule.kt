package com.example.gameapplication.data.core.di

import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object FirebaseModule {

    @Provides
    @Singleton
    fun provideFirebase(): Firebase = Firebase

    @Provides
    @Singleton
    fun provideFirebaseAuth(firebase : Firebase) : FirebaseAuth = firebase.auth

    @Provides
    @Singleton
    fun provideFirebaseFirestore(firebase: Firebase) : FirebaseFirestore = firebase.firestore

}
