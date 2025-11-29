package com.aos.streamql.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor; // JPA necesita un constructor vacío

@Entity // Esto le dice a Spring que guarde esto en una tabla
@Data
@NoArgsConstructor
public class Actor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int age;

    public Actor(String name, int age) {
        this.name = name;
        this.age = age;
    }
}