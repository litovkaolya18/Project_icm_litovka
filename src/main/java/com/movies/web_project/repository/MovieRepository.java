package com.movies.web_project.repository;

import com.movies.web_project.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Репозиторий для работы с сущностью Movie.
 * Содержит методы поиска по различным полям.
 */
@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
    List<Movie> findByDirector_NameContainingIgnoreCase(String name);
    List<Movie> findByGenre_NameContainingIgnoreCase(String name);

    List<Movie> findByTitleContainingIgnoreCase(String title);
    List<Movie> findByReleaseYear(Integer releaseYear);
    List<Movie> findByDirectorId(Long directorId);
    List<Movie> findByGenreId(Long genreId);
}
