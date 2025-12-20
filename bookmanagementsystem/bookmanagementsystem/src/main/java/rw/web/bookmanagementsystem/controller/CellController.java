package rw.web.bookmanagementsystem.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.web.bookmanagementsystem.module.Cell;
import rw.web.bookmanagementsystem.service.CellService;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.CrossOrigin;
    
@RestController
@CrossOrigin(origins = "http://192.168.137.83:5173")
@RequestMapping("/cells")
public class CellController {

    private final CellService cellService;

    public CellController(CellService cellService) {
        this.cellService = cellService;
    }

    // ✅ Create a new cell
    @PostMapping
    public ResponseEntity<Cell> create(@RequestBody Cell cell) {
        if (cell == null) {
            return ResponseEntity.badRequest().build();
        }
        Cell saved = cellService.createCell(cell);
        return ResponseEntity.ok(saved);
    }

    // ✅ Get all cells
    @GetMapping
    public ResponseEntity<List<Cell>> getAll() {
        List<Cell> cells = cellService.getAllCells();
        if (cells.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(cells);
    }

    // ✅ Get a cell by ID
    @GetMapping("/{id}")
    public ResponseEntity<Cell> getById(@PathVariable Long id) {
        if (id == null) {
            return ResponseEntity.badRequest().build();
        }
        Optional<Cell> cell = cellService.getCellById(id);
        return cell.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Update a cell
    @PutMapping("/{id}")
    public ResponseEntity<Cell> update(@PathVariable Long id, @RequestBody Cell updated) {
        if (id == null || updated == null) {
            return ResponseEntity.badRequest().build();
        }
        try {
            Cell saved = cellService.updateCell(id, updated);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ✅ Delete a cell
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (id == null) {
            return ResponseEntity.badRequest().build();
        }
        boolean deleted = cellService.deleteCell(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
