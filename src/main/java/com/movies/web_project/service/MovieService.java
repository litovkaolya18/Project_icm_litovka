package com.movies.web_project.service;

import com.movies.web_project.entity.Movie;
import com.movies.web_project.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.ArrayList;

/**
 * Сервис для работы с фильмами.
 * Реализует CRUD и расширенный поиск.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MovieService {
    private final MovieRepository movieRepository;

    /** Возвращает список всех фильмов. */
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    /** Возвращает фильм по ID. */
    public Movie getMovieById(Long id) {
        return movieRepository.findById(id).orElse(null);
    }

    /** Сохраняет или обновляет фильм. */
    @Transactional
    public Movie saveMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    /** Удаляет фильм по ID. */
    @Transactional
    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }

    /**
     * Выполняет поиск по названию, режиссёру, жанру или году.
     *
     * @param query строка поиска
     * @return список найденных фильмов
     */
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

        /** Ищем по названию, режиссёру и жанру */
        List<Movie> byTitle = movieRepository.findByTitleContainingIgnoreCase(query);
        List<Movie> byDirector = movieRepository.findByDirector_NameContainingIgnoreCase(query);
        List<Movie> byGenre = movieRepository.findByGenre_NameContainingIgnoreCase(query);

        /** Объединяем результаты без дублей */
        Set<Movie> result = new LinkedHashSet<>();
        result.addAll(byTitle);
        result.addAll(byDirector);
        result.addAll(byGenre);

        return new ArrayList<>(result);
    }

}
