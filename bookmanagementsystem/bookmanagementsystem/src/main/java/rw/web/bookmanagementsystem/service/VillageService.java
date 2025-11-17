package rw.web.bookmanagementsystem.service;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import rw.web.bookmanagementsystem.module.Village;
import rw.web.bookmanagementsystem.repository.VillageRepository;

import java.util.List;
import java.util.Optional;

@Service
public class VillageService {

    private final VillageRepository repository;

    public VillageService(@NonNull VillageRepository repository) {
        this.repository = repository;
    }

    // Create a new village
    public Village create(@NonNull Village village) {
        return repository.save(village);
    }

    // Retrieve all villages
    public List<Village> getAll() {
        return repository.findAll();
    }

    // Retrieve a village by ID
    public Optional<Village> getById(@NonNull Long id) {
        return repository.findById(id);
    }

    // Update a village
    public Village update(@NonNull Long id, @NonNull Village updated) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setName(updated.getName());
                    existing.setCell(updated.getCell());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Village not found with id " + id));
    }

    // Delete a village
    public void delete(@NonNull Long id) {
        repository.deleteById(id);
    }
}
