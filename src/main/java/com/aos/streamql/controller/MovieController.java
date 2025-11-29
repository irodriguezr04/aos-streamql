package com.aos.streamql.controller;

import com.aos.streamql.model.Movie;
import com.aos.streamql.model.Review; // Importar
import com.aos.streamql.repository.MovieRepository;
import com.aos.streamql.service.ReviewService; // Importar
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping; // Importar
import org.springframework.stereotype.Controller;
import com.aos.streamql.exception.MovieNotFoundException;

import java.util.List;

@Controller
public class MovieController {

    private final MovieRepository movieRepository;
    private final ReviewService reviewService; // Inyectamos el servicio nuevo

    public MovieController(MovieRepository movieRepository, ReviewService reviewService) {
        this.movieRepository = movieRepository;
        this.reviewService = reviewService;
    }

    @QueryMapping
    public List<Movie> allMovies(@Argument String genre) {
        if (genre != null && !genre.isEmpty()) {
            // Si me pasan un género, filtro
            return movieRepository.findByGenre(genre);
        }
        // Si no, devuelvo todas
        return movieRepository.findAll();
    }

    @QueryMapping
    public Movie movieByTitle(@Argument String title) {
        return movieRepository.findByTitle(title);
    }

    // --- MAGIA AQUÍ ---
    // Esto le dice a Spring: "Cuando en el JSON de respuesta haya un campo 'reviews' dentro de 'Movie'..."
    // "... ejecuta este código para rellenarlo".
    @SchemaMapping(typeName = "Movie", field = "reviews")
    public List<Review> getReviews(Movie movie) {
        // 'movie' es la película que se acaba de cargar de la BBDD H2.
        // Usamos su ID para pedir las reseñas al otro servicio.
        return reviewService.getReviewsForMovie(movie.getId());
    }

    @QueryMapping
    public Movie movieById(@Argument String id) {
        Long movieId = Long.parseLong(id);
        
        // Buscamos por ID. Si no está -> Lanzamos la excepción
        return movieRepository.findById(movieId)
                .orElseThrow(() -> new MovieNotFoundException(movieId));
    }
}