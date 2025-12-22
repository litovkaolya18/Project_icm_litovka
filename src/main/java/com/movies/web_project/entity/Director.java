package com.movies.web_project.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Past;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Сущность режиссёра.
 * Содержит основную информацию о человеке, снявшем фильм.
 */
@Entity
@Table(name = "director")
@Data
public class Director {
    /** Уникальный идентификатор режиссёра. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Дата рождения режиссёра. */
    @Past(message = "Дата рождения должна быть в прошлом")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthDate;

    /** Имя режиссёра. */
    @NotBlank(message = "Имя обязательно")
    @Size(max = 100, message = "Имя слишком длинное")
    @Column(nullable = false, length = 100)
    private String name;

    /** Страна происхождения режиссёра. */
    @Size(max = 50, message = "Название страны слишком длинное")
    private String country;

    /** Список фильмов, снятых режиссёром.
     * Отношение один ко многим
     */
    @OneToMany(mappedBy = "director", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Movie> movies = new ArrayList<>();
}

