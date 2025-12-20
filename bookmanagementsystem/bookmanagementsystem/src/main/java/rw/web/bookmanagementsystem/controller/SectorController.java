package rw.web.bookmanagementsystem.controller;

import rw.web.bookmanagementsystem.module.Sector;
import rw.web.bookmanagementsystem.service.SectorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.CrossOrigin;
    
@RestController
@CrossOrigin(origins = "http://192.168.137.83:5173")
@RequestMapping("/sectors")
public class SectorController {

    private final SectorService sectorService;

    public SectorController(SectorService sectorService) {
        this.sectorService = sectorService;
    }

    // ✅ Create a new sector
    @PostMapping
    public ResponseEntity<Sector> create(@RequestBody Sector sector) {
        if (sector == null) {
            return ResponseEntity.badRequest().build();
        }
        Sector saved = sectorService.create(sector);
        return ResponseEntity.ok(saved);
    }

    // ✅ Get all sectors
    @GetMapping
    public ResponseEntity<List<Sector>> getAll() {
        List<Sector> sectors = sectorService.getAll();
        if (sectors.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(sectors);
    }

    // ✅ Get a sector by ID
    @GetMapping("/{id}")
    public ResponseEntity<Sector> getById(@PathVariable Long id) {
        if (id == null) {
            return ResponseEntity.badRequest().build();
        }
        Optional<Sector> sector = sectorService.getById(id);
        return sector.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Update a sector
    @PutMapping("/{id}")
    public ResponseEntity<Sector> update(@PathVariable Long id, @RequestBody Sector updated) {
        if (id == null || updated == null) {
            return ResponseEntity.badRequest().build();
        }
        try {
            Sector saved = sectorService.update(id, updated);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ✅ Delete a sector
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (id == null) {
            return ResponseEntity.badRequest().build();
        }
        sectorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
