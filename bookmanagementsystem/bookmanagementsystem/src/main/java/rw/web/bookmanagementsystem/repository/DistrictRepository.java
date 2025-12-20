package rw.web.bookmanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rw.web.bookmanagementsystem.module.District;
import rw.web.bookmanagementsystem.module.Province;
import java.util.Optional;

@Repository
public interface DistrictRepository extends JpaRepository<District, Long> {
        Optional<District> findByNameAndProvince(String name, Province province);
}
