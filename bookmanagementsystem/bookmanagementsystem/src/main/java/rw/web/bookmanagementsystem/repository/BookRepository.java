package rw.web.bookmanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rw.web.bookmanagementsystem.module.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
}
