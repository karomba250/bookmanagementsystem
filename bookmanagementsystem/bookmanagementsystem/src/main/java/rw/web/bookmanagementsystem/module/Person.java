package rw.web.bookmanagementsystem.module;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "persons")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String phoneNumber;

    @ManyToOne
    @JoinColumn(name = "village_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Village village;

    public Person(String fullName, String email, String phoneNumber, Village village) {
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.village = village;
    }
}