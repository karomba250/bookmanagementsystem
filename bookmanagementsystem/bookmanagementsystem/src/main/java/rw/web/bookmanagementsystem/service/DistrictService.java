package rw.web.bookmanagementsystem.service;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import rw.web.bookmanagementsystem.module.District;
import rw.web.bookmanagementsystem.repository.DistrictRepository;

import java.util.List;
import java.util.Optional;

@Service
public class DistrictService {

    private final DistrictRepository repository;

    public DistrictService(@NonNull DistrictRepository repository) {
        this.repository = repository;
    }

    // Create a new district
    public District createDistrict(@NonNull District district) {
        return repository.save(district);
    }

    // Get all districts
    public List<District> getAllDistricts() {
        return repository.findAll();
    }

    // Get a district by ID
    public Optional<District> getDistrictById(@NonNull Long id) {
        return repository.findById(id);
    }

    // Update an existing district
    public District updateDistrict(@NonNull Long id, @NonNull District updatedDistrict) {
        return repository.findById(id).map(district -> {
            district.setName(updatedDistrict.getName());
            district.setProvince(updatedDistrict.getProvince());
            return repository.save(district);
        }).orElseThrow(() -> new RuntimeException("District not found with id " + id));
    }

    // Delete a district
    public boolean deleteDistrict(@NonNull Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
