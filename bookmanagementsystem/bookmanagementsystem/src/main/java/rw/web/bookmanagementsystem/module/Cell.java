package rw.web.bookmanagementsystem.module;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "cell")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cell {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    public Cell(String name, Sector sector) {
        this.name = name;
        this.sector = sector;
    }

    @ManyToOne
    @JoinColumn(name = "sector_id")
    @JsonIgnoreProperties({"cells"})
    private Sector sector;

    // One cell -> many villages
    @OneToMany(mappedBy = "cell", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Village> villages;
}
