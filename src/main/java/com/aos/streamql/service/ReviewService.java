package com.aos.streamql.service;

import com.aos.streamql.model.Review;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class ReviewService {
    
    // Simulamos una base de datos NoSQL en memoria
    private final List<Review> reviews = new ArrayList<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    public ReviewService() {
        // Datos falsos iniciales
        reviews.add(new Review(idGenerator.getAndIncrement(), "User1", "Me encantó Matrix!", 5, 1L)); // ID 1 es Matrix
        reviews.add(new Review(idGenerator.getAndIncrement(), "Hater1", "Aburrida...", 2, 1L));
        reviews.add(new Review(idGenerator.getAndIncrement(), "FanBrad", "Brad Pitt es el mejor", 5, 3L)); // ID 3 es Troy
    }

    // Método para obtener reseñas de una peli específica
    public List<Review> getReviewsForMovie(Long movieId) {
        return reviews.stream()
                .filter(review -> review.getMovieId().equals(movieId))
                .collect(Collectors.toList());
    }

    // Método para añadir una reseña nueva (Mutación)
    public Review addReview(String username, String comment, Integer rating, Long movieId) {
        Review newReview = new Review(idGenerator.getAndIncrement(), username, comment, rating, movieId);
        reviews.add(newReview);
        return newReview;
    }
}