package rw.web.bookmanagementsystem.module;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "district")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class District {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    // Many districts belong to one province
    @ManyToOne
    @JoinColumn(name = "province_id")
    @JsonIgnoreProperties({"districts"})
    private Province province;

    // One district has many sectors
    @OneToMany(mappedBy = "district", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Sector> sectors;

    public District(String name, Province province) {
        this.name = name;
        this.province = province;
    }
}
