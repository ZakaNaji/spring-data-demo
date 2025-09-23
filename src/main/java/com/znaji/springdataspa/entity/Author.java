package com.znaji.springdataspa.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "authors")
@Setter @Getter @AllArgsConstructor @NoArgsConstructor
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "authors_sequence")
    @SequenceGenerator(name = "authors_sequence", sequenceName = "auth_seq", initialValue = 1000, allocationSize = 10)
    private Long id;

    private String firstName;

    private String lastName;

    @Column(nullable = false)
    private String email;

    private int age;
}
