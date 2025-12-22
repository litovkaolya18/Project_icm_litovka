package com.movies.web_project.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import java.util.ArrayList;
import java.util.List;

/**
 * Сущность жанра фильма.
 * Используется как справочник жанров.
 */
@Entity
@Table(name = "genre")
@Data
public class Genre {

    /** Уникальный идентификатор жанра. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Название жанра. Обязательное поле. */
    @NotBlank(message = "Название жанра обязательно")
    @Size(max = 50, message = "Название слишком длинное")
    @Column(nullable = false, unique = true, length = 50)
    private String name;

    /** * Список фильмов, относящихся к данному жанру.
     * Отношение один-ко-многим.
     */
    @ToString.Exclude
    @OneToMany(mappedBy = "genre", fetch = FetchType.LAZY)
    private List<Movie> movies = new ArrayList<>();
}