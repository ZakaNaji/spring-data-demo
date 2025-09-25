package com.znaji.springdataspa.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "books")
@Setter @Getter @NoArgsConstructor @AllArgsConstructor
@SuperBuilder
public class Book extends BaseEntity{

    private String title;

    private String description;

    @ManyToMany(mappedBy = "books")
    private List<Author> authors = new ArrayList<>();

    @OneToMany(mappedBy = "book")
    private List<Section> sections = new ArrayList<>();
}
