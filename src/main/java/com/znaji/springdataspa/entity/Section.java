package com.znaji.springdataspa.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sections")
@Setter @Getter @NoArgsConstructor @AllArgsConstructor
public class Section {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    @Column(name = "section_order")
    private int order;

    @ManyToOne()
    @JoinColumn(name = "book_fk")
    private Book book;

    @OneToMany(mappedBy = "section")
    private List<Lecture> lectures = new ArrayList<>();
}
