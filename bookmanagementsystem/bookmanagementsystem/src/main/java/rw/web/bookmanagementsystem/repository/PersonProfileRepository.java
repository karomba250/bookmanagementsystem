package rw.web.bookmanagementsystem.repository;

import rw.web.bookmanagementsystem.module.PersonProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonProfileRepository extends JpaRepository<PersonProfile, Long> {
}
