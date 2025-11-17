package rw.web.bookmanagementsystem.repository;

import rw.web.bookmanagementsystem.module.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {
    Person findByEmail(String email);
}
