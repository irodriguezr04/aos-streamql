package com.aos.streamql.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String title;
    private String genre;
    private String director;
    private Integer releaseYear;

    // CAMBIO IMPORTANTE: Usamos @ManyToMany
    // FetchType.EAGER asegura que cargue los actores al pedir la peli
    @ManyToMany(fetch = FetchType.EAGER) 
    @JoinTable(
        name = "movie_actors", // Nombre de la tabla intermedia
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "actor_id")
    )
    private List<Actor> actors;

    public Movie(String title, String genre, String director, Integer releaseYear, List<Actor> actors) {
        this.title = title;
        this.genre = genre;
        this.director = director;
        this.releaseYear = releaseYear;
        this.actors = actors;
    }
}