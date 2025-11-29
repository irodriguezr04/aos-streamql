package com.aos.streamql.model;

import lombok.AllArgsConstructor;
import lombok.Data;

// No usamos @Entity porque simulamos que esto viene de "otro lado" (NoSQL, Redis, etc.)
@Data
@AllArgsConstructor
public class Review {
    private Integer id;
    private String username;
    private String comment;
    private Integer rating; // Del 1 al 5
    private Long movieId;   // Para saber a qué peli pertenece
}