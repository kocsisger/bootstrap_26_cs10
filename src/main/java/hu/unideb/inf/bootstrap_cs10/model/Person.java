package hu.unideb.inf.bootstrap_cs10.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "people")
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;
    @Column(name = "first_name", nullable = false)
    String firstName;
    @Column(name = "last_name", nullable = false)
    String lastName;
    @Column(nullable = false)
    String email;
    boolean enabled;
}
