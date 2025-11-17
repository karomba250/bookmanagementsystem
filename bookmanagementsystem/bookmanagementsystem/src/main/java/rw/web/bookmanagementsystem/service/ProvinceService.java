package rw.web.bookmanagementsystem.service;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import rw.web.bookmanagementsystem.module.Province;
import rw.web.bookmanagementsystem.repository.ProvinceRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ProvinceService {

    private final ProvinceRepository repository;

    public ProvinceService(@NonNull ProvinceRepository repository) {
        this.repository = repository;
    }

    // Create a new province
    public Province create(@NonNull Province province) {
        return repository.save(province);
    }

    // Retrieve all provinces
    public List<Province> getAll() {
        return repository.findAll();
    }

    // Retrieve a province by ID
    public Optional<Province> getById(@NonNull Long id) {
        return repository.findById(id);
    }

    // Update a province
    public Province update(@NonNull Long id, @NonNull Province updated) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setName(updated.getName());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Province not found with id " + id));
    }

    // Delete a province
    public void delete(@NonNull Long id) {
        repository.deleteById(id);
    }
}
