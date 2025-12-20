package rw.web.bookmanagementsystem.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.web.bookmanagementsystem.module.Province;
import rw.web.bookmanagementsystem.service.ProvinceService;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.CrossOrigin;
    
@RestController
@CrossOrigin(origins = "http://192.168.137.83:5173")
@RequestMapping("/provinces")
public class ProvinceController {

    private final ProvinceService provinceService;

    public ProvinceController(ProvinceService provinceService) {
        this.provinceService = provinceService;
    }

    // ✅ Create a new province
    @PostMapping
    public ResponseEntity<Province> create(@RequestBody Province province) {
        if (province == null) {
            return ResponseEntity.badRequest().build();
        }
        Province saved = provinceService.create(province);
        return ResponseEntity.ok(saved);
    }

    // ✅ Get all provinces
    @GetMapping
    public ResponseEntity<List<Province>> getAll() {
        List<Province> provinces = provinceService.getAll();
        if (provinces.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(provinces);
    }

    // ✅ Get province by ID
    @GetMapping("/{id}")
    public ResponseEntity<Province> getById(@PathVariable Long id) {
        if (id == null) {
            return ResponseEntity.badRequest().build();
        }
        Optional<Province> province = provinceService.getById(id);
        return province.map(ResponseEntity::ok)
                       .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Update a province
    @PutMapping("/{id}")
    public ResponseEntity<Province> update(@PathVariable Long id, @RequestBody Province updated) {
        if (id == null || updated == null) {
            return ResponseEntity.badRequest().build();
        }
        try {
            Province saved = provinceService.update(id, updated);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ✅ Delete a province
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (id == null) {
            return ResponseEntity.badRequest().build();
        }
        provinceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
