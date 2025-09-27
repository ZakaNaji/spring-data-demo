package com.znaji.springdataspa.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "authors")
@Setter @Getter @AllArgsConstructor @NoArgsConstructor
@Builder
@ToString(exclude = {"books", "lastModified"})
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE,generator = "auth_table")
    @TableGenerator(name = "auth_table", table = "HB_seq_table", initialValue = 1000, allocationSize = 10, pkColumnName = "sequence_name", pkColumnValue = "auth_sequence", valueColumnName = "sequence_value")
    private Long id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "email", unique = true, nullable = false)
    private String email;

    private int age;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(insertable = false)
    private LocalDateTime lastModified;

    @ManyToMany
    @JoinTable(
            name = "authors_books",
            joinColumns = @JoinColumn(name = "author_pk"),
            inverseJoinColumns = @JoinColumn(name = "book_pk")
    )
    private List<Book> books = new ArrayList<>();
}
