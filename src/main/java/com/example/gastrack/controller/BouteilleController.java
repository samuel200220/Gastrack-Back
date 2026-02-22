package com.example.gastrack.controller;

import com.example.gastrack.model.Bouteille;
import com.example.gastrack.service.FirebaseService;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/bouteilles")
public class BouteilleController {

    @Autowired
    private FirebaseService firebaseService;

    @PostMapping
    public ResponseEntity<Bouteille> createBouteille(@RequestBody Map<String, Object> data) {
        try {
            // Check if bottle ID is provided or generate one (for demo, we expect it in mapping if nested)
            // But usually we just add and let Firestore handle OR take from payload
            String id = data.get("id") != null ? data.get("id").toString() : null;
            if (id == null) {
                // Generate a random ID if not provided, or handle as needed
                id = String.valueOf(System.currentTimeMillis());
                data.put("id", Integer.parseInt(id));
            }
            
            firebaseService.createDocument("bouteilles", id, data);
            
            // Re-fetch or reconstruct to return
            DocumentSnapshot doc = firebaseService.getDocument("bouteilles", id);
            return ResponseEntity.status(HttpStatus.CREATED).body(doc.toObject(Bouteille.class));
        } catch (ExecutionException | InterruptedException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Bouteille>> getBouteillesByUser(@PathVariable Integer userId) {
        try {
            // Note: In a real app, 'user' field in Firestore might be a Reference.
            // Here we assume it's a map containing 'idUser' or a path string as per frontend logic.
            List<QueryDocumentSnapshot> docs = firebaseService.getCollection("bouteilles");
            List<Bouteille> bottles = docs.stream()
                    .map(d -> d.toObject(Bouteille.class))
                    .filter(b -> {
                        // Logic to filter by user ID (checking nested user map or path)
                        // Simplified for demo: assume user object in Firestore has idUser
                        return b.getUserPath() != null && b.getUserPath().contains(userId.toString());
                    })
                    .collect(Collectors.toList());
            return ResponseEntity.ok(bottles);
        } catch (ExecutionException | InterruptedException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboardData(@PathVariable String id) {
        try {
            DocumentSnapshot doc = firebaseService.getDocument("bouteilles", id);
            if (doc.exists()) {
                Bouteille b = doc.toObject(Bouteille.class);
                Map<String, Object> dashboard = new HashMap<>();
                dashboard.put("niveauActuel", b.getNiveauActuel());
                dashboard.put("joursRestants", b.getJoursRestants());
                dashboard.put("etat", b.getEtat());
                dashboard.put("alertesRecentes", b.getAlertesRecentes());
                dashboard.put("niveau", b.getNiveauActuel()); // compatibility
                return ResponseEntity.ok(dashboard);
            }
            return ResponseEntity.notFound().build();
        } catch (ExecutionException | InterruptedException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}/predictions")
    public ResponseEntity<Map<String, Object>> getPredictions(@PathVariable String id) {
        try {
            DocumentSnapshot doc = firebaseService.getDocument("bouteilles", id);
            if (doc.exists()) {
                Bouteille b = doc.toObject(Bouteille.class);
                Map<String, Object> predictions = new HashMap<>();
                predictions.put("joursRestants", b.getJoursRestants());
                predictions.put("consommationVitesse", "Normale");
                predictions.put("dateEstimeeRecharge", "Calcul en cours...");
                return ResponseEntity.ok(predictions);
            }
            return ResponseEntity.notFound().build();
        } catch (ExecutionException | InterruptedException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
