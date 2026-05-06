package com.teach.actividadfirebase.data

import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class ProductRepository(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    private val productsCollection = firestore.collection("products")

    fun observeProducts(): Flow<List<Product>> = callbackFlow {
        val registration = productsCollection
            .orderBy("name")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }

                val products = snapshot?.documents
                    ?.mapNotNull { it.toObject(Product::class.java) }
                    .orEmpty()
                trySend(products)
            }

        awaitClose { registration.remove() }
    }

    suspend fun addProduct(product: Product) {
        val document = productsCollection.document()
        document.set(product.copy(id = document.id)).await()
    }
}

