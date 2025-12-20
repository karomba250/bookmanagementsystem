package rw.web.bookmanagementsystem.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.web.bookmanagementsystem.module.District;
import rw.web.bookmanagementsystem.service.DistrictService;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.CrossOrigin;
    
@RestController
@CrossOrigin(origins = "http://192.168.137.83:5173")
@RequestMapping("/districts")
public class DistrictController {

    private final DistrictService districtService;

    public DistrictController(DistrictService districtService) {
        this.districtService = districtService;
    }

    // ✅ Create a new district
    @PostMapping
    public ResponseEntity<District> create(@RequestBody District district) {
        if (district == null) {
            return ResponseEntity.badRequest().build();
        }
        District saved = districtService.createDistrict(district);
        return ResponseEntity.ok(saved);
    }

    // ✅ Get all districts
    @GetMapping
    public ResponseEntity<List<District>> getAll() {
        List<District> districts = districtService.getAllDistricts();
        if (districts.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(districts);
    }

    // ✅ Get a district by ID
    @GetMapping("/{id}")
    public ResponseEntity<District> getById(@PathVariable Long id) {
        if (id == null) {
            return ResponseEntity.badRequest().build();
        }
        Optional<District> district = districtService.getDistrictById(id);
        return district.map(ResponseEntity::ok)
                       .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Update a district
    @PutMapping("/{id}")
    public ResponseEntity<District> update(@PathVariable Long id, @RequestBody District updated) {
        if (id == null || updated == null) {
            return ResponseEntity.badRequest().build();
        }
        try {
            District saved = districtService.updateDistrict(id, updated);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ✅ Delete a district
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (id == null) {
            return ResponseEntity.badRequest().build();
        }
        boolean deleted = districtService.deleteDistrict(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
