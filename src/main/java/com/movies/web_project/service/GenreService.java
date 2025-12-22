package com.movies.web_project.service;

import com.movies.web_project.entity.Movie;
import com.movies.web_project.entity.Genre;
import com.movies.web_project.repository.GenreRepository;
import com.movies.web_project.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Сервис для работы с жанрами.
 * Реализует CRUD и проверку перед удалением.
 */
@Service
@RequiredArgsConstructor
public class GenreService {

    private final GenreRepository genreRepository;
    private final MovieRepository movieRepository;

    /** Возвращает список всех жанров. */
    public List<Genre> getAllGenres() {
        return genreRepository.findAll();
    }

    /** Возвращает жанр по ID. */
    public Genre getGenreById(Long id) {
        return genreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Жанр с ID " + id + " не найден"));
    }

    /** Сохраняет или обновляет жанр. */
    @Transactional
    public Genre saveGenre(Genre genre) {
        return genreRepository.save(genre);
    }

    /**
     * Удаляет жанр.
     * Перед удалением проверяет, что к нему не привязаны фильмы.
     */
    @Transactional
    public void deleteGenre(Long id) {
        Genre genre = getGenreById(id);

        if (!genre.getMovies().isEmpty()) {
            throw new IllegalStateException("Нельзя удалить жанр, пока есть фильмы с этим жанром");
        }

        genreRepository.deleteById(id);
    }

    /**
     * Фильмы режиссёра
     * @param directorId
     */
    public List<Movie> getMoviesByDirector(Long directorId) {
        return movieRepository.findByDirectorId(directorId);
    }

    /**
     * Фильм по жанрам
     * @param genreId
     */
    public List<Movie> getMoviesByGenre(Long genreId) {
        return movieRepository.findByGenreId(genreId);
    }
}
