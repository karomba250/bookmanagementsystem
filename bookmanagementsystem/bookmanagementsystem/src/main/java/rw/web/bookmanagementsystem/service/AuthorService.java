package rw.web.bookmanagementsystem.service;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import rw.web.bookmanagementsystem.module.Author;
import rw.web.bookmanagementsystem.repository.AuthorRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {

    private final AuthorRepository repository;

    public AuthorService(AuthorRepository repository) {
        this.repository = repository;
    }

    // Create a new author
    public Author createAuthor(@NonNull Author author) {
        return repository.save(author);
    }

    // Retrieve all authors
    public List<Author> getAllAuthors() {
        return repository.findAll();
    }

    // Retrieve author by ID
    public Optional<Author> getAuthorById(@NonNull Long id) {
        return repository.findById(id);
    }

    // Update an author
    public Author updateAuthor(@NonNull Long id, @NonNull Author updatedAuthor) {
        return repository.findById(id).map(author -> {
            author.setName(updatedAuthor.getName());
            author.setNationality(updatedAuthor.getNationality());
            author.setBiography(updatedAuthor.getBiography());
            return repository.save(author);
        }).orElseThrow(() -> new RuntimeException("Author not found with id " + id));
    }

    // Delete an author
    public boolean deleteAuthor(@NonNull Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
