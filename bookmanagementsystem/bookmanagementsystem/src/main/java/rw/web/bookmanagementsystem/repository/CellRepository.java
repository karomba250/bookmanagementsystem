package rw.web.bookmanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rw.web.bookmanagementsystem.module.Cell;

@Repository
public interface CellRepository extends JpaRepository<Cell, Long> {
}
