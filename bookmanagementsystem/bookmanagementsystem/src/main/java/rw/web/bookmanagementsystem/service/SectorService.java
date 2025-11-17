package rw.web.bookmanagementsystem.service;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import rw.web.bookmanagementsystem.module.Sector;
import rw.web.bookmanagementsystem.repository.SectorRepository;

import java.util.List;
import java.util.Optional;

@Service
public class SectorService {

    private final SectorRepository repository;

    public SectorService(@NonNull SectorRepository repository) {
        this.repository = repository;
    }

    // Create a new sector
    public Sector create(@NonNull Sector sector) {
        return repository.save(sector);
    }

    // Retrieve all sectors
    public List<Sector> getAll() {
        return repository.findAll();
    }

    // Retrieve a sector by ID
    public Optional<Sector> getById(@NonNull Long id) {
        return repository.findById(id);
    }

    // Update a sector
    public Sector update(@NonNull Long id, @NonNull Sector updated) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setName(updated.getName());
                    existing.setDistrict(updated.getDistrict());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Sector not found with id " + id));
    }

    // Delete a sector
    public void delete(@NonNull Long id) {
        repository.deleteById(id);
    }
}
