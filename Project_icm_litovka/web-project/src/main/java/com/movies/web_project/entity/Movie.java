package com.movies.web_project.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "movie")
@Data
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
        return id;
    }

    @NotBlank(message = "Название фильма обязательно")
    @Size(max = 200, message = "Название слишком длинное")
    @Column(nullable = false, length = 200)
    private String title;

    @ManyToOne
    @JoinColumn(name = "director_id")
    @NotNull(message = "Выберите режиссёра")
    private Director director;

    @ManyToOne
    @JoinColumn(name = "genre_id")
    @NotNull(message = "Выберите жанр")
    private Genre genre;

    @Min(value = 1900, message = "Год должен быть не раньше 1900")
    @Max(value = 2100, message = "Год должен быть реальным")
    @Column(name = "release_year")
    private Integer releaseYear;

    @Positive(message = "Длительность должна быть положительной")
    @Column(name = "duration_minutes")
    private Integer durationMinutes;

    @Min(value = 0, message = "Рейтинг не может быть меньше 0")
    @Max(value = 10, message = "Рейтинг не может быть больше 10")
    private Double rating;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}

