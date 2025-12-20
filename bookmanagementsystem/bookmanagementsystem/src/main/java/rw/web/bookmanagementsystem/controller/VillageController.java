package rw.web.bookmanagementsystem.controller;

import rw.web.bookmanagementsystem.module.Village;
import rw.web.bookmanagementsystem.service.VillageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.CrossOrigin;
    
@RestController
@CrossOrigin(origins = "http://192.168.137.83:5173")
@RequestMapping("/villages")
public class VillageController {

    private final VillageService villageService;

    public VillageController(VillageService villageService) {
        this.villageService = villageService;
    }

    // ✅ Create a new village
    @PostMapping
    public ResponseEntity<Village> create(@RequestBody Village village) {
        if (village == null) {
            return ResponseEntity.badRequest().build();
        }
        Village saved = villageService.create(village);
        return ResponseEntity.ok(saved);
    }

    // ✅ Get all villages
    @GetMapping
    public ResponseEntity<List<Village>> getAll() {
        List<Village> villages = villageService.getAll();
        if (villages.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(villages);
    }

    // ✅ Get a village by ID
    @GetMapping("/{id}")
    public ResponseEntity<Village> getById(@PathVariable Long id) {
        if (id == null) {
            return ResponseEntity.badRequest().build();
        }
        Optional<Village> village = villageService.getById(id);
        return village.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Update a village
    @PutMapping("/{id}")
    public ResponseEntity<Village> update(@PathVariable Long id, @RequestBody Village updated) {
        if (id == null || updated == null) {
            return ResponseEntity.badRequest().build();
        }
        try {
            Village saved = villageService.update(id, updated);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ✅ Delete a village
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (id == null) {
            return ResponseEntity.badRequest().build();
        }
        villageService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
