package com.example.splitshare.di

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestoreSettings
import com.google.firebase.firestore.memoryCacheSettings
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object FirebaseModule {

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides
    @Singleton
    fun provideFirestore(): FirebaseFirestore {
        val firestore = FirebaseFirestore.getInstance()
        // Persistent local cache is enabled by default on Android SDK >= 24.4,
        // giving basic offline read support out of the box. Explicit settings
        // shown here for clarity / easy tuning.
        firestore.firestoreSettings = firestoreSettings {
            // Swap to memoryCacheSettings {} if you don't want on-disk cache.
            setLocalCacheSettings(memoryCacheSettings {})
        }
        return firestore
    }
}
