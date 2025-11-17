package rw.web.bookmanagementsystem.module;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "village")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Village {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // ✅ Constructor
    public Village(String name, Cell cell) {
        this.name = name;
        this.cell = cell;
    }

    // Many villages -> one cell
    @ManyToOne
    @JoinColumn(name = "cell_id")
    @JsonIgnoreProperties({"villages"})
    private Cell cell;

    // One village -> many persons
    @OneToMany(mappedBy = "village", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Person> persons;
}
