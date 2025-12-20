package rw.web.bookmanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rw.web.bookmanagementsystem.module.Cell;

import rw.web.bookmanagementsystem.module.Sector;

import java.util.Optional;

@Repository
public interface CellRepository extends JpaRepository<Cell, Long> {
    Optional<Cell> findByNameAndSector(String name, Sector sector);
}