package rw.web.bookmanagementsystem.repository;

import rw.web.bookmanagementsystem.module.Village;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rw.web.bookmanagementsystem.module.Cell;
import java.util.Optional;

@Repository
public interface VillageRepository extends JpaRepository<Village, Long> {
        Optional<Village> findByNameAndCell(String name, Cell cell);
}
