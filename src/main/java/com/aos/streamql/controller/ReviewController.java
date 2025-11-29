package com.aos.streamql.controller;

import com.aos.streamql.exception.MovieNotFoundException;
import com.aos.streamql.model.Review;
import com.aos.streamql.repository.MovieRepository;
import com.aos.streamql.service.ReviewService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;

@Controller
@Validated
public class ReviewController {

    private final ReviewService reviewService;
    private final MovieRepository movieRepository; // ¿Tienes esto declarado?

    // ¿Tienes el constructor inyectando AMBOS?
    public ReviewController(ReviewService reviewService, MovieRepository movieRepository) {
        this.reviewService = reviewService;
        this.movieRepository = movieRepository;
    }

    @MutationMapping
    public Review addReview(
            @Argument @Size(min = 3, max = 20) String username,
            @Argument @Size(max = 200) String comment,
            @Argument @Min(1) @Max(5) Integer rating,
            @Argument String movieId) {
        
        Long id = Long.parseLong(movieId);

        // --- ESTE BLOQUE ES EL QUE TE FALTA O NO SE ESTÁ EJECUTANDO ---
        if (!movieRepository.existsById(id)) {
            // Si el ID es 999, esto DEBE saltar
            throw new MovieNotFoundException(id);
        }
        // -------------------------------------------------------------
        
        return reviewService.addReview(username, comment, rating, id);
    }
}