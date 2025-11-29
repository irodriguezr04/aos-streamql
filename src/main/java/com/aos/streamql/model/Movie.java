package com.aos.streamql.model;

// Si usas Lombok (si no, tendrás que crear getters/setters y constructor a mano)
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Movie {
    private String id;
    private String title;
    private String genre;
    private String director;
    private Integer releaseYear;
}