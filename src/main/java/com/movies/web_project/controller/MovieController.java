package com.movies.web_project.controller;

import com.movies.web_project.entity.Movie;
import com.movies.web_project.entity.Director;
import com.movies.web_project.entity.Genre;
import com.movies.web_project.service.MovieService;
import com.movies.web_project.service.DirectorService;
import com.movies.web_project.service.GenreService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

/**
 * Главный контроллер приложения.
 * Управляет фильмами, режиссёрами и жанрами.
 */
@Controller
@RequestMapping("/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;
    private final DirectorService directorService;
    private final GenreService genreService;

    /**
     * MOVIES
     * */
    /** Отображает список фильмов. */
    @GetMapping
    public String listMovies(@RequestParam(required = false) String search, Model model) {
        List<Movie> movies = movieService.searchMovies(search);
        model.addAttribute("movies", movies);
        model.addAttribute("search", search);
        return "movies/list";
    }

    /** Форма создания фильма. */
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("movie", new Movie());
        model.addAttribute("directors", directorService.getAllDirectors());
        model.addAttribute("genres", genreService.getAllGenres());
        model.addAttribute("isEdit", false);
        return "movies/form";
    }

    /** Сохранение нового фильма. */
    @PostMapping("/save")
    public String saveMovie(
            @Valid @ModelAttribute("movie") Movie movie,
            BindingResult result,
            Model model
    ) {
        if (result.hasErrors()) {
            model.addAttribute("directors", directorService.getAllDirectors());
            model.addAttribute("genres", genreService.getAllGenres());
            model.addAttribute("isEdit", movie.getId() != null);
            return "movies/form";
        }

        movieService.saveMovie(movie);
        return "redirect:/movies";
    }

    /** Форма редактирования фильма. */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Movie movie = movieService.getMovieById(id);
        if (movie == null) {
            return "redirect:/movies?error=notfound";
        }

        model.addAttribute("movie", movie);
        model.addAttribute("directors", directorService.getAllDirectors());
        model.addAttribute("genres", genreService.getAllGenres());
        model.addAttribute("isEdit", true);

        return "movies/form";
    }

    /** Удаление фильма. */
    @GetMapping("/delete/{id}")
    public String deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
        return "redirect:/movies";
    }

    /** Просмотр фильма. */
    @GetMapping("/view/{id}")
    public String viewMovie(@PathVariable Long id, Model model) {
        Movie movie = movieService.getMovieById(id);
        if (movie == null) {
            return "redirect:/movies?error=notfound";
        }
        model.addAttribute("movie", movie);
        return "movies/view";
    }

    /**
     *  DIRECTORS
     */

    /** Список режиссёров. */
    @GetMapping("/directors")
    public String listDirectors(Model model) {
        model.addAttribute("directors", directorService.getAllDirectors());
        return "directors/list";
    }

    /** Форма создания режиссёра. */
    @GetMapping("/directors/new")
    public String showDirectorForm(Model model) {
        model.addAttribute("director", new Director());
        return "directors/form";
    }

    /** Сохранение режиссёра. */
    @PostMapping("/directors/save")
    public String saveDirector(
            @Valid @ModelAttribute("director") Director director,
            BindingResult result
    ) {
        validateDirector(director, result);

        if (result.hasErrors()) {
            return "directors/form";
        }

        directorService.saveDirector(director);
        return "redirect:/movies/directors";
    }

    /** Удаление режиссёра. */
    @GetMapping("/directors/delete/{id}")
    public String deleteDirector(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            directorService.deleteDirector(id);
        } catch (IllegalStateException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/movies/directors";
    }

    /** Форма редактирования режиссёра. */
    @GetMapping("/directors/edit/{id}")
    public String editDirector(@PathVariable Long id, Model model) {
        Director director = directorService.getDirectorById(id);
        if (director == null) {
            return "redirect:/movies/directors?error=notfound";
        }
        model.addAttribute("director", director);
        return "directors/edit";
    }

    /** Обновление режиссёра. */
    @PostMapping("/directors/update")
    public String updateDirector(
            @Valid @ModelAttribute("director") Director director,
            BindingResult result
    ) {
        validateDirector(director, result);

        if (result.hasErrors()) {
            return "directors/edit";
        }

        directorService.saveDirector(director);
        return "redirect:/movies/directors";
    }

    /**
     * GENRES
     */

    /** Список жанров. */
    @GetMapping("/genres")
    public String listGenres(Model model) {
        model.addAttribute("genres", genreService.getAllGenres());
        return "genres/list";
    }

    /** Форма создания жанра. */
    @GetMapping("/genres/new")
    public String showGenreForm(Model model) {
        model.addAttribute("genre", new Genre());
        return "genres/form";
    }

    /** Сохранение жанра. */
    @PostMapping("/genres/save")
    public String saveGenre(
            @Valid @ModelAttribute Genre genre,
            BindingResult result
    ) {
        if (result.hasErrors()) {
            return "genres/form";
        }
        genreService.saveGenre(genre);
        return "redirect:/movies/genres";
    }

    /** Удаление жанра. */
    @GetMapping("/genres/delete/{id}")
    public String deleteGenre(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            genreService.deleteGenre(id);
        } catch (IllegalStateException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/movies/genres";
    }

    /** Форма редактирования жанра. */
    @GetMapping("/genres/edit/{id}")
    public String editGenre(@PathVariable Long id, Model model) {
        Genre genre = genreService.getGenreById(id);
        if (genre == null) {
            return "redirect:/movies/genres?error=notfound";
        }
        model.addAttribute("genre", genre);
        return "genres/edit";
    }

    /** Обновление жанра. */
    @PostMapping("/genres/update")
    public String updateGenre(
            @Valid @ModelAttribute Genre genre,
            BindingResult result
    ) {
        if (result.hasErrors()) {
            return "genres/edit";
        }
        genreService.saveGenre(genre);
        return "redirect:/movies/genres";
    }

    /**
     * VALIDATION HELPERS
     */

    private void validateDirector(Director director, BindingResult result) {
        if (director.getBirthDate() != null &&
                director.getBirthDate().isAfter(LocalDate.now())) {
            result.rejectValue("birthDate", "error.birthDate",
                    "Дата рождения не может быть в будущем");
        }

        if (director.getBirthDate() != null &&
                director.getBirthDate().isBefore(LocalDate.of(1900, 1, 1))) {
            result.rejectValue("birthDate", "error.birthDate",
                    "Дата рождения должна быть после 1900 года");
        }
    }
}