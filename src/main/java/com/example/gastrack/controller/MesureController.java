package com.example.gastrack.controller;

import com.example.gastrack.model.Mesure;
import com.example.gastrack.service.FirebaseService;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.firebase.cloud.FirestoreClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/mesures")
public class MesureController {

    private final Firestore db = FirestoreClient.getFirestore();

    @GetMapping("/bouteille/{bouteilleId}")
    public ResponseEntity<List<Mesure>> getHistorique(@PathVariable String bouteilleId) {
        try {
            // Get subcollection 'mesures' from bottle document
            List<QueryDocumentSnapshot> docs = db.collection("bouteilles")
                    .document(bouteilleId)
                    .collection("mesures")
                    .orderBy("dateMesure")
                    .get()
                    .get()
                    .getDocuments();

            List<Mesure> mesures = docs.stream()
                    .map(d -> d.toObject(Mesure.class))
                    .collect(Collectors.toList());
            
            return ResponseEntity.ok(mesures);
        } catch (ExecutionException | InterruptedException e) {
            return ResponseEntity.status(500).build();
        }
    }
}
