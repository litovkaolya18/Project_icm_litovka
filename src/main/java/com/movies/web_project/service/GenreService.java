package com.movies.web_project.service;

import com.movies.web_project.entity.Movie;
import com.movies.web_project.entity.Genre;
import com.movies.web_project.repository.GenreRepository;
import com.movies.web_project.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GenreService {
    private final GenreRepository genreRepository;
    private final MovieRepository movieRepository;

    // === Genre CRUD ===

    public List<Genre> getAllGenres() {
        return genreRepository.findAll();
    }

    public Genre getGenreById(Long id) {
        return genreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Жанр с ID " + id + " не найден"));
    }

    @Transactional
    public Genre saveGenre(Genre genre) {
        return genreRepository.save(genre);
    }

    @Transactional
    public void deleteGenre(Long id) {
        genreRepository.deleteById(id);
    }

    // === MOVIES BY DIRECTOR ===
    public List<Movie> getMoviesByDirector(Long directorId) {
        return movieRepository.findByDirectorId(directorId);
    }

    // === MOVIES BY GENRE ===
    public List<Movie> getMoviesByGenre(Long genreId) {
        return movieRepository.findByGenreId(genreId);
    }
}

