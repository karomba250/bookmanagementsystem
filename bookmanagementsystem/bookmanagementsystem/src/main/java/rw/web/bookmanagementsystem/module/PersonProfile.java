package rw.web.bookmanagementsystem.module;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "person_profile")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bio;

    // If you want to store date of birth, you can add this:
    // private LocalDate dateOfBirth;

    @OneToOne
    @JoinColumn(name = "person_id", referencedColumnName = "id")
    private Person person;

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }
}
