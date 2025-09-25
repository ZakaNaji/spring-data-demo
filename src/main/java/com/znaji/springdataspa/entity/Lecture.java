package com.znaji.springdataspa.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "lectures")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Lecture {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "section_fk")
    private Section section;

    @OneToOne
    @JoinColumn(name = "resource_fk")
    private Resource resource;
}
