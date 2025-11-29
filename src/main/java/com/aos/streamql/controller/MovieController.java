package com.aos.streamql.controller;

import com.aos.streamql.model.Movie;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.List;

@Controller
public class MovieController {

    // Simulamos una base de datos en memoria
    private final List<Movie> movieDB = new ArrayList<>();

    public MovieController() {
        // Datos falsos para probar hoy
        movieDB.add(new Movie("1", "Inception", "Sci-Fi", "Christopher Nolan", 2010));
        movieDB.add(new Movie("2", "The Godfather", "Crime", "Francis Ford Coppola", 1972));
        movieDB.add(new Movie("3", "Shrek", "Animation", "Andrew Adamson", 2001));
    }

    // Este nombre "allMovies" debe coincidir con el schema.graphqls
    @QueryMapping
    public List<Movie> allMovies() {
        return movieDB;
    }

    // Buscador por título
    @QueryMapping
    public Movie movieByTitle(@Argument String title) {
        return movieDB.stream()
                .filter(movie -> movie.getTitle().equalsIgnoreCase(title))
                .findFirst()
                .orElse(null);
    }
}