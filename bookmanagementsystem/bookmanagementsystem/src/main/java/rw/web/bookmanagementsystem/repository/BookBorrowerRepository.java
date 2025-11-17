package rw.web.bookmanagementsystem.repository;

import rw.web.bookmanagementsystem.module.BookBorrower;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookBorrowerRepository extends JpaRepository<BookBorrower, Long> {
}
