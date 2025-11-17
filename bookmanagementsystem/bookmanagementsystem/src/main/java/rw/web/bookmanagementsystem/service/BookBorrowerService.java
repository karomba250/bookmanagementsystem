package rw.web.bookmanagementsystem.service;

import rw.web.bookmanagementsystem.module.BookBorrower;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookBorrowerService {

    private List<BookBorrower> borrowers = new ArrayList<>(); // for now, in-memory

    public List<BookBorrower> getAllBookBorrowers() {
        return borrowers;
    }

    public Optional<BookBorrower> getBookBorrowerById(Long id) {
        return borrowers.stream().filter(b -> b.getId().equals(id)).findFirst();
    }

    public BookBorrower createBookBorrower(BookBorrower borrower) {
        borrowers.add(borrower);
        return borrower;
    }

    public BookBorrower updateBookBorrower(Long id, BookBorrower updated) {
        Optional<BookBorrower> existing = getBookBorrowerById(id);
        if (existing.isPresent()) {
            borrowers.remove(existing.get());
            borrowers.add(updated);
            return updated;
        }
        return null;
    }

    public boolean deleteBookBorrower(Long id) {
        return borrowers.removeIf(b -> b.getId().equals(id));
    }
}
