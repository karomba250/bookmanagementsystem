package rw.web.bookmanagementsystem.service;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import rw.web.bookmanagementsystem.module.PersonProfile;
import rw.web.bookmanagementsystem.repository.PersonProfileRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PersonProfileService {

    private final PersonProfileRepository repository;

    public PersonProfileService(@NonNull PersonProfileRepository repository) {
        this.repository = repository;
    }

    // Create a new profile
    public PersonProfile create(@NonNull PersonProfile profile) {
        return repository.save(profile);
    }

    // Get all profiles
    public List<PersonProfile> getAll() {
        return repository.findAll();
    }

    // Get a profile by ID
    public Optional<PersonProfile> getById(@NonNull Long id) {
        return repository.findById(id);
    }

    // Update an existing profile
    public PersonProfile update(@NonNull Long id, @NonNull PersonProfile updated) {
        return repository.findById(id).map(profile -> {
            profile.setBio(updated.getBio());
            // Do not update associated person to avoid referencing issues
            return repository.save(profile);
        }).orElseThrow(() -> new RuntimeException("Profile not found with id " + id));
    }

    // Delete a profile
    public void delete(@NonNull Long id) {
        repository.deleteById(id);
    }
}
