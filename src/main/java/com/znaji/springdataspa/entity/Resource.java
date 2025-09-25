package com.znaji.springdataspa.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "resources")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "dc")
public class Resource {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    private int size;

    private String url;

    @OneToOne()
    @JoinColumn(name = "lecture_fk")
    private Lecture lecture;
}
