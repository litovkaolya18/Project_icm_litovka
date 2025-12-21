package com.movies.web_project.service;

import com.movies.web_project.entity.Movie;
import com.movies.web_project.repository.MovieRepository;
//import com.movies.web_project.repository.DirectorRepository;
//import com.movies.web_project.repository.GenreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.ArrayList;


@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MovieService {
    private final MovieRepository movieRepository;

    // === Movie CRUD ===
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public Movie getMovieById(Long id) {
        return movieRepository.findById(id).orElse(null);
    }

    @Transactional
    public Movie saveMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    @Transactional
    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }

    // Поиск
    public List<Movie> searchMovies(String query) {

        if (query == null || query.trim().isEmpty()) {
            return movieRepository.findAll();
        }

        query = query.trim();

        // Попробуем распознать год
        Integer year = null;
        try {
            year = Integer.parseInt(query);
        } catch (NumberFormatException ignored) {}

        // Если это год — ищем по году
        if (year != null) {
            return movieRepository.findByReleaseYear(year);
        }

        // Ищем по названию, режиссёру и жанру
        List<Movie> byTitle = movieRepository.findByTitleContainingIgnoreCase(query);
        List<Movie> byDirector = movieRepository.findByDirector_NameContainingIgnoreCase(query);
        List<Movie> byGenre = movieRepository.findByGenre_NameContainingIgnoreCase(query);

        // Объединяем результаты без дублей
        Set<Movie> result = new LinkedHashSet<>();
        result.addAll(byTitle);
        result.addAll(byDirector);
        result.addAll(byGenre);

        return new ArrayList<>(result);
    }

}
