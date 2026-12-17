package com.example.questfirebase_0077.repositori

import com.example.questfirebase_0077.modeldata.Siswa
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

interface RepositorySiswa {
    suspend fun getDataSiswa(): List<Siswa>
    suspend fun postDataSiswa(siswa: Siswa)
    suspend fun getSatuSiswa(id: Long): Siswa?
    suspend fun editSatuSiswa(id: Long, siswa: Siswa)
    suspend fun hapusSatuSiswa(id: Long)
}

class FirebaseRepositorySiswa : RepositorySiswa {
    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection("siswa")

    override suspend fun getDataSiswa(): List<Siswa> {
        return collection.get().await().documents.mapNotNull { doc ->
            val id = doc.getLong("id") ?: doc.id.toLongOrNull() ?: return@mapNotNull null
            Siswa(
                id = id,
                nama = doc.getString("nama") ?: "",
                alamat = doc.getString("alamat") ?: "",
                telpon = doc.getString("telpon") ?: ""
            )
        }
    }

    override suspend fun postDataSiswa(siswa: Siswa) {
        val idToUse = if (siswa.id == 0L) System.currentTimeMillis() else siswa.id
        val docRef = collection.document(idToUse.toString())
        val data = hashMapOf(
            "id" to idToUse,
            "nama" to siswa.nama,
            "alamat" to siswa.alamat,
            "telpon" to siswa.telpon
        )
        docRef.set(data).await()
    }

    override suspend fun getSatuSiswa(id: Long): Siswa? {
        val docSnapshot = collection.document(id.toString()).get().await()
        if (docSnapshot.exists()) {
            val docId = docSnapshot.getLong("id") ?: id
            return Siswa(
                id = docId,
                nama = docSnapshot.getString("nama") ?: "",
                alamat = docSnapshot.getString("alamat") ?: "",
                telpon = docSnapshot.getString("telpon") ?: ""
            )
        }
        val querySnapshot = collection.whereEqualTo("id", id).get().await()
        val doc = querySnapshot.documents.firstOrNull() ?: return null
        return Siswa(
            id = doc.getLong("id") ?: id,
            nama = doc.getString("nama") ?: "",
            alamat = doc.getString("alamat") ?: "",
            telpon = doc.getString("telpon") ?: ""
        )
    }

    override suspend fun editSatuSiswa(id: Long, siswa: Siswa) {
        val docRef = collection.document(id.toString())
        val data = hashMapOf(
            "id" to id,
            "nama" to siswa.nama,
            "alamat" to siswa.alamat,
            "telpon" to siswa.telpon
        )
        docRef.set(data).await()
    }

    override suspend fun hapusSatuSiswa(id: Long) {
        collection.document(id.toString()).delete().await()
    }
}