package com.example.bsperson;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "person")
@NoArgsConstructor
public class PersonEntity {

    @Id
    @Column(name="id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="email", unique = true)
    private String email;
    @Column(name="first_name")
    private String firstName;
    @Column(name="password")
    private String password;
    @Embedded //Incorporado
    Audit audit = new Audit();
}