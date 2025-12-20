package rw.web.bookmanagementsystem.repository;

import rw.web.bookmanagementsystem.module.Sector;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import rw.web.bookmanagementsystem.module.District;
import java.util.Optional;

@Repository
public interface SectorRepository extends JpaRepository<Sector, Long> {
        Optional<Sector> findByNameAndDistrict(String name, District district);
}
