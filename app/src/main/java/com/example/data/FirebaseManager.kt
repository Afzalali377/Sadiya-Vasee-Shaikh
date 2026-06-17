package com.example.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirebaseManager {
    val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }
    val firestore: FirebaseFirestore by lazy { FirebaseFirestore.getInstance() }

    suspend fun saveJamaatRecord(userId: String, record: Map<String, Any>) {
        try {
            firestore.collection("users").document(userId)
                .collection("jamaat_records").add(record).await()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    suspend fun getJamaatRecords(userId: String): List<Map<String, Any>> {
        return try {
            val snapshot = firestore.collection("users").document(userId)
                .collection("jamaat_records").get().await()
            snapshot.documents.mapNotNull { it.data }
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}
