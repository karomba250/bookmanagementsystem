package rw.web.bookmanagementsystem.service;

import rw.web.bookmanagementsystem.module.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private List<Book> books = new ArrayList<>(); // Replace with real DB in future

    public List<Book> getAllBooks() {
        return books;
    }

    public Optional<Book> getBookById(Long id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst();
    }

    public Book createBook(Book book) {
        books.add(book);
        return book;
    }

    public Book updateBook(Long id, Book updated) {
        Optional<Book> existing = getBookById(id);
        if (existing.isPresent()) {
            books.remove(existing.get());
            books.add(updated);
            return updated;
        }
        return null;
    }

    public boolean deleteBook(Long id) {
        return books.removeIf(b -> b.getId().equals(id));
    }
}
