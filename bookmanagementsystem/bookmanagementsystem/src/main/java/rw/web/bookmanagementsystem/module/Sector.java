package rw.web.bookmanagementsystem.module;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "sector")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sector {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Many sectors -> one district
    @ManyToOne
    @JoinColumn(name = "district_id")
    @JsonIgnoreProperties({"sectors"})
    private District district;

    // One sector -> many cells
    @OneToMany(mappedBy = "sector", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Cell> cells;

    public Sector(String name, District district) {
        this.name = name;
        this.district = district;
    }
}
