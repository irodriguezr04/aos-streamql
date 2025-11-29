package com.aos.streamql.repository;

import com.aos.streamql.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
    // ¡Magia! Solo con escribir esto, Spring sabe hacer la query SQL
    Movie findByTitle(String title);
    // Spring Data crea la query SQL automáticamente al leer "findByGenre"
    List<Movie> findByGenre(String genre);
}