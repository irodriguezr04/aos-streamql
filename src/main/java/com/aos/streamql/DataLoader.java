package com.aos.streamql;

import com.aos.streamql.model.Actor;
import com.aos.streamql.model.Movie;
import com.aos.streamql.repository.ActorRepository;
import com.aos.streamql.repository.MovieRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final MovieRepository movieRepository;
    private final ActorRepository actorRepository; // Necesitamos este repo también

    // Inyectamos ambos repositorios
    public DataLoader(MovieRepository movieRepository, ActorRepository actorRepository) {
        this.movieRepository = movieRepository;
        this.actorRepository = actorRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // 1. CREAR Y GUARDAR ACTORES PRIMERO
        // Al hacer save(), Java actualiza estos objetos con el ID real de la base de datos
        Actor keanu = actorRepository.save(new Actor("Keanu Reeves", 58));
        Actor carrie = actorRepository.save(new Actor("Carrie-Anne Moss", 55));
        Actor brad = actorRepository.save(new Actor("Brad Pitt", 59));
        Actor edward = actorRepository.save(new Actor("Edward Norton", 53));

        // 2. CREAR PELÍCULAS USANDO LOS ACTORES YA GUARDADOS
        // Matrix tiene a Keanu y Carrie
        movieRepository.save(new Movie("Matrix", "Sci-Fi", "Wachowskis", 1999, List.of(keanu, carrie)));
        
        // Fight Club tiene a Brad y Edward
        movieRepository.save(new Movie("Fight Club", "Drama", "David Fincher", 1999, List.of(brad, edward)));
        
        // Troy REUTILIZA al mismo Brad Pitt (no se duplica en BBDD, solo se enlaza)
        movieRepository.save(new Movie("Troy", "Action", "Wolfgang Petersen", 2004, List.of(brad)));

        System.out.println("🎥 Películas y Actores cargados correctamente (Relación Many-to-Many)");
    }
}