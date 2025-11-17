package rw.web.bookmanagementsystem.module;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "authors")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String nationality;

    @Column(length = 2000)
    private String biography;

    // Convenience constructor
    public Author(String name) {
        this.name = name;
    }
}
