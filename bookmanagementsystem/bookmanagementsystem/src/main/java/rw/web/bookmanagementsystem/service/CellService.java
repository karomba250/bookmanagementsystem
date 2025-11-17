package rw.web.bookmanagementsystem.service;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import rw.web.bookmanagementsystem.module.Cell;
import rw.web.bookmanagementsystem.repository.CellRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CellService {

    private final CellRepository repository;

    public CellService(@NonNull CellRepository repository) {
        this.repository = repository;
    }

    // Create a new cell
    public Cell createCell(@NonNull Cell cell) {
        return repository.save(cell);
    }

    // Get all cells
    public List<Cell> getAllCells() {
        return repository.findAll();
    }

    // Get a cell by ID
    public Optional<Cell> getCellById(@NonNull Long id) {
        return repository.findById(id);
    }

    // Update a cell
    public Cell updateCell(@NonNull Long id, @NonNull Cell updatedCell) {
        return repository.findById(id).map(cell -> {
            cell.setName(updatedCell.getName());
            cell.setSector(updatedCell.getSector());
            return repository.save(cell);
        }).orElseThrow(() -> new RuntimeException("Cell not found with id " + id));
    }

    // Delete a cell
    public boolean deleteCell(@NonNull Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
