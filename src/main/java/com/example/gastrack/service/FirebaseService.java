package com.example.gastrack.service;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.google.firebase.cloud.FirestoreClient;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

@Service
public class FirebaseService {

    private final Firestore db;

    public FirebaseService(Firestore db) {
        this.db = db;
    }

    public String createDocument(String collection, String docId, Object data)
            throws ExecutionException, InterruptedException {

        ApiFuture<WriteResult> future =
                db.collection(collection)
                  .document(docId)   // ✅ CORRECTION ICI
                  .set(data);

        return future.get().getUpdateTime().toString();
    }

    public String addDocument(String collection, Object data)
            throws ExecutionException, InterruptedException {

        ApiFuture<DocumentReference> future =
                db.collection(collection).add(data);

        return future.get().getId();
    }

    public DocumentSnapshot getDocument(String collection, String docId)
            throws ExecutionException, InterruptedException {

        DocumentReference docRef =
                db.collection(collection)
                  .document(docId);   // ✅ CORRECTION

        ApiFuture<DocumentSnapshot> future = docRef.get();

        return future.get();
    }

    public List<QueryDocumentSnapshot> getCollection(String collection)
            throws ExecutionException, InterruptedException {

        ApiFuture<QuerySnapshot> future =
                db.collection(collection).get();

        return future.get().getDocuments();
    }

    public List<QueryDocumentSnapshot> getDocumentsByField(
            String collection,
            String field,
            Object value)
            throws ExecutionException, InterruptedException {

        ApiFuture<QuerySnapshot> future =
                db.collection(collection)
                  .whereEqualTo(field, value)
                  .get();

        return future.get().getDocuments();
    }

    public String updateDocument(
            String collection,
            String docId,
            Map<String, Object> updates)
            throws ExecutionException, InterruptedException {

        DocumentReference docRef =
                db.collection(collection)
                  .document(docId);   // ✅ CORRECTION

        ApiFuture<WriteResult> future = docRef.update(updates);

        return future.get().getUpdateTime().toString();
    }

    public String deleteDocument(String collection, String docId)
            throws ExecutionException, InterruptedException {

        ApiFuture<WriteResult> future =
                db.collection(collection)
                  .document(docId)   // ✅ CORRECTION
                  .delete();

        return future.get().getUpdateTime().toString();
    }
}