package rw.web.bookmanagementsystem.repository;

import rw.web.bookmanagementsystem.module.Village;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VillageRepository extends JpaRepository<Village, Long> {
}
