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

import java.util.List;

@Controller
@RequestMapping("/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;
    private final DirectorService directorService;
    private final GenreService genreService;

    // ===================== MOVIES =====================

    @GetMapping
    public String listMovies(@RequestParam(required = false) String search, Model model) {
        List<Movie> movies = movieService.searchMovies(search);
        model.addAttribute("movies", movies);
        model.addAttribute("search", search);
        return "movies/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("movie", new Movie());
        model.addAttribute("directors", directorService.getAllDirectors());
        model.addAttribute("genres", genreService.getAllGenres());
        model.addAttribute("isEdit", false);
        return "movies/form";
    }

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

    @GetMapping("/delete/{id}")
    public String deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
        return "redirect:/movies";
    }

    @GetMapping("/view/{id}")
    public String viewMovie(@PathVariable Long id, Model model) {
        Movie movie = movieService.getMovieById(id);
        if (movie == null) {
            return "redirect:/movies?error=notfound";
        }
        model.addAttribute("movie", movie);
        return "movies/view";
    }

    // ===================== DIRECTORS =====================

    @GetMapping("/directors")
    public String listDirectors(Model model) {
        model.addAttribute("directors", directorService.getAllDirectors());
        return "directors/list";
    }

    @GetMapping("/directors/new")
    public String showDirectorForm(Model model) {
        model.addAttribute("director", new Director());
        return "directors/form";
    }


    @PostMapping("/directors/save")
    public String saveDirector(
            @Valid @ModelAttribute Director director,
            BindingResult result
    ) {
        if (result.hasErrors()) {
            return "directors/form";
        }
        directorService.saveDirector(director);
        return "redirect:/movies/directors";
    }

    @GetMapping("/directors/delete/{id}")
    public String deleteDirector(@PathVariable Long id) {
        directorService.deleteDirector(id);
        return "redirect:/movies/directors";
    }

    @GetMapping("/directors/edit/{id}")
    public String editDirector(@PathVariable Long id, Model model) {
        Director director = directorService.getDirectorById(id);
        model.addAttribute("director", director);
        return "directors/edit";
    }

    @PostMapping("/directors/update")
    public String updateDirector(@ModelAttribute Director director) {
        directorService.saveDirector(director);
        return "redirect:/movies/directors";
    }

    // ===================== GENRES =====================

    @GetMapping("/genres")
    public String listGenres(Model model) {
        model.addAttribute("genres", genreService.getAllGenres());
        return "genres/list";
    }

    @GetMapping("/genres/new")
    public String showGenreForm(Model model) {
        model.addAttribute("genre", new Genre());
        return "genres/form";
    }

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

    @GetMapping("/genres/delete/{id}")
    public String deleteGenre(@PathVariable Long id) {
        genreService.deleteGenre(id);
        return "redirect:/movies/genres";
    }

    @GetMapping("/genres/edit/{id}")
    public String editGenre(@PathVariable Long id, Model model) {
        Genre genre = genreService.getGenreById(id);
        model.addAttribute("genre", genre);
        return "genres/edit";
    }

    @PostMapping("/genres/update")
    public String updateGenre(@ModelAttribute Genre genre) {
        genreService.saveGenre(genre);
        return "redirect:/movies/genres";
    }
}
