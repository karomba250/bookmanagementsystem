package rw.web.bookmanagementsystem.repository;

import rw.web.bookmanagementsystem.module.BookBorrower;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import rw.web.bookmanagementsystem.module.Book;
import rw.web.bookmanagementsystem.module.Person;

import java.util.Optional;

@Repository
public interface BookBorrowerRepository extends JpaRepository<BookBorrower, Long> {
        boolean existsByPersonAndBook(Person person, Book book);
}
