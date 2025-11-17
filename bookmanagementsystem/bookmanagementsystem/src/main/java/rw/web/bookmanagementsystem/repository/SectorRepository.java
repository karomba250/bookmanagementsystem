package rw.web.bookmanagementsystem.repository;

import rw.web.bookmanagementsystem.module.Sector;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SectorRepository extends JpaRepository<Sector, Long> {
}
