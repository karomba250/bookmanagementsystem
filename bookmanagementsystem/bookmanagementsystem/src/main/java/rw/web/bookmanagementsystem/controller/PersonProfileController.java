package rw.web.bookmanagementsystem.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.web.bookmanagementsystem.module.PersonProfile;
import rw.web.bookmanagementsystem.service.PersonProfileService;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.CrossOrigin;
    
@RestController
@CrossOrigin(origins = "http://192.168.137.83:5173")
@RequestMapping("/person-profiles")
public class PersonProfileController {

    private final PersonProfileService personProfileService;

    public PersonProfileController(PersonProfileService personProfileService) {
        this.personProfileService = personProfileService;
    }

    // ✅ Create a new profile
    @PostMapping
    public ResponseEntity<PersonProfile> create(@RequestBody PersonProfile profile) {
        if (profile == null) {
            return ResponseEntity.badRequest().build();
        }
        PersonProfile saved = personProfileService.create(profile);
        return ResponseEntity.ok(saved);
    }

    // ✅ Get all profiles
    @GetMapping
    public ResponseEntity<List<PersonProfile>> getAll() {
        List<PersonProfile> profiles = personProfileService.getAll();
        if (profiles.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(profiles);
    }

    // ✅ Get profile by ID
    @GetMapping("/{id}")
    public ResponseEntity<PersonProfile> getById(@PathVariable Long id) {
        if (id == null) {
            return ResponseEntity.badRequest().build();
        }
        Optional<PersonProfile> profile = personProfileService.getById(id);
        return profile.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Update a profile
    @PutMapping("/{id}")
    public ResponseEntity<PersonProfile> update(@PathVariable Long id, @RequestBody PersonProfile updated) {
        if (id == null || updated == null) {
            return ResponseEntity.badRequest().build();
        }
        try {
            PersonProfile saved = personProfileService.update(id, updated);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ✅ Delete a profile
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (id == null) {
            return ResponseEntity.badRequest().build();
        }
        personProfileService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
