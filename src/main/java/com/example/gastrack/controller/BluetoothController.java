package com.example.gastrack.controller;

import com.example.gastrack.model.Bluetooth;
import com.example.gastrack.service.FirebaseService;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/bluetooth")
public class BluetoothController {

    @Autowired
    private FirebaseService firebaseService;

    @GetMapping
    public ResponseEntity<List<Bluetooth>> getAllBluetooth() {
        try {
            List<QueryDocumentSnapshot> docs = firebaseService.getCollection("bluetooth");
            List<Bluetooth> devices = docs.stream()
                    .map(d -> d.toObject(Bluetooth.class))
                    .collect(Collectors.toList());
            return ResponseEntity.ok(devices);
        } catch (ExecutionException | InterruptedException e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PatchMapping("/{id}/connexion")
    public ResponseEntity<Bluetooth> updateConnexion(@PathVariable String id, @RequestParam boolean connexion) {
        try {
            Map<String, Object> updates = new HashMap<>();
            updates.put("connexion", connexion);
            firebaseService.updateDocument("bluetooth", id, updates);
            
            return ResponseEntity.ok(firebaseService.getDocument("bluetooth", id).toObject(Bluetooth.class));
        } catch (ExecutionException | InterruptedException e) {
            return ResponseEntity.status(500).build();
        }
    }
}
