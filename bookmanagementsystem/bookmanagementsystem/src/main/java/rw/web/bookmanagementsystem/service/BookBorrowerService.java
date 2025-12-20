package rw.web.bookmanagementsystem.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rw.web.bookmanagementsystem.dto.BookBorrowerResponse;
import rw.web.bookmanagementsystem.module.BookBorrower;
import rw.web.bookmanagementsystem.repository.BookBorrowerRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookBorrowerService {

    private final BookBorrowerRepository bookBorrowerRepository;

    public List<BookBorrowerResponse> getAllBookBorrowers() {
        return bookBorrowerRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public Optional<BookBorrowerResponse> getBookBorrowerById(Long id) {
        return bookBorrowerRepository.findById(id)
                .map(this::toResponse);
    }

    public BookBorrowerResponse createBookBorrower(BookBorrower borrower) {
        BookBorrower saved = bookBorrowerRepository.save(borrower);
        return toResponse(saved);
    }

    public BookBorrowerResponse updateBookBorrower(Long id, BookBorrower updated) {
        Optional<BookBorrower> existingOpt = bookBorrowerRepository.findById(id);
        if (existingOpt.isEmpty()) {
            return null;
        }

        // Ensure we update the existing record by ID
        updated.setId(existingOpt.get().getId());
        BookBorrower saved = bookBorrowerRepository.save(updated);
        return toResponse(saved);
    }

    public boolean deleteBookBorrower(Long id) {
        if (!bookBorrowerRepository.existsById(id)) {
            return false;
        }
        bookBorrowerRepository.deleteById(id);
        return true;
    }

    private BookBorrowerResponse toResponse(BookBorrower bb) {
        Long bookId = bb.getBook() != null ? bb.getBook().getId() : null;
        String bookTitle = bb.getBook() != null ? bb.getBook().getTitle() : null;
        Long personId = bb.getPerson() != null ? bb.getPerson().getId() : null;
        String personName = bb.getPerson() != null ? bb.getPerson().getFullName() : null;

        return new BookBorrowerResponse(
                bb.getId(),
                bookId,
                bookTitle,
                personId,
                personName,
                bb.getBorrowDate(),
                bb.getStatus()
        );
    }
}
