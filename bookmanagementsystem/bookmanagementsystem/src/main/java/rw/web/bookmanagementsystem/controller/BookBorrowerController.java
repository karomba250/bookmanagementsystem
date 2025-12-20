package rw.web.bookmanagementsystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;
import rw.web.bookmanagementsystem.dto.BookBorrowerResponse;
import rw.web.bookmanagementsystem.module.BookBorrower;
import rw.web.bookmanagementsystem.service.BookBorrowerService;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://192.168.137.83:5173")
@RequestMapping("/bookborrowers")
public class BookBorrowerController {

    @Autowired
    private BookBorrowerService bookBorrowerService;

    @GetMapping
    public List<BookBorrowerResponse> getAllBookBorrowers() {
        return bookBorrowerService.getAllBookBorrowers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookBorrowerResponse> getBookBorrowerById(@PathVariable Long id) {
        return bookBorrowerService.getBookBorrowerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @org.springframework.security.access.prepost.PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN','USER')")
    public BookBorrowerResponse createBookBorrower(@RequestBody BookBorrower borrower) {
        return bookBorrowerService.createBookBorrower(borrower);
    }

    @PutMapping("/{id}")
    @org.springframework.security.access.prepost.PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<BookBorrowerResponse> updateBookBorrower(@PathVariable Long id, @RequestBody BookBorrower updated) {
        BookBorrowerResponse result = bookBorrowerService.updateBookBorrower(id, updated);
        return result != null ? ResponseEntity.ok(result) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteBookBorrower(@PathVariable Long id) {
        return bookBorrowerService.deleteBookBorrower(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
