package rw.web.bookmanagementsystem.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rw.web.bookmanagementsystem.dto.BookResponse;
import rw.web.bookmanagementsystem.module.Author;
import rw.web.bookmanagementsystem.module.Book;
import rw.web.bookmanagementsystem.module.Category;
import rw.web.bookmanagementsystem.repository.BookRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    public List<BookResponse> getAllBooks() {
        return bookRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public Optional<BookResponse> getBookById(Long id) {
        return bookRepository.findById(id)
                .map(this::toResponse);
    }

    public BookResponse createBook(Book book) {
        Book saved = bookRepository.save(book);
        return toResponse(saved);
    }

    public BookResponse updateBook(Long id, Book updated) {
        Optional<Book> existingOpt = bookRepository.findById(id);
        if (existingOpt.isEmpty()) {
            throw new IllegalArgumentException("Book not found with id: " + id);
        }

        // keep the existing ID so JPA updates rather than inserts
        updated.setId(existingOpt.get().getId());
        Book saved = bookRepository.save(updated);
        return toResponse(saved);
    }

    public boolean deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            return false;
        }
        bookRepository.deleteById(id);
        return true;
    }

    private BookResponse toResponse(Book book) {
        Author author = book.getAuthor();
        Category category = book.getCategory();

        Long authorId = author != null ? author.getId() : null;
        String authorName = author != null ? author.getName() : null;
        Long categoryId = category != null ? category.getId() : null;
        String categoryName = category != null ? category.getName() : null;

        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getIsbn(),
                book.getPublicationYear(),
                book.getQuantity(),
                authorId,
                authorName,
                categoryId,
                categoryName
        );
    }
}
