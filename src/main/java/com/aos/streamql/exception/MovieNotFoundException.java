package com.aos.streamql.exception;

public class MovieNotFoundException extends RuntimeException {
    public MovieNotFoundException(Long id) {
        super("La película con ID " + id + " no existe en nuestra base de datos.");
    }
}