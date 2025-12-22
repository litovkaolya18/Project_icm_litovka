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

/**
 * Сущность фильма.
 * Представляет основную информацию о фильме, включая название, год выхода,
 * длительность, рейтинг, описание, а также ссылки на режиссёра и жанр.
 *
 * <p>Сущность содержит валидацию данных и автоматически устанавливает дату создания записи.</p>
 */
@Entity
@Table(name = "movie")
@Data
public class Movie {
    /**
     * Уникальный идентификатор фильма.
     * Генерируется автоматически базой данных.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Название фильма.
     * Обязательное поле, ограничено 200 символами.
     */
    @NotBlank(message = "Название фильма обязательно")
    @Size(max = 200, message = "Название слишком длинное")
    @Column(nullable = false, length = 200)
    private String title;

    /**
     * Режиссёр фильма.
     * Обязательное поле, связь многие-к-одному.
     */
    @ManyToOne
    @JoinColumn(name = "director_id")
    @NotNull(message = "Выберите режиссёра")
    private Director director;

    /**
     * Жанр фильма.
     * Обязательное поле, связь многие-к-одному.
     */
    @ManyToOne
    @JoinColumn(name = "genre_id")
    @NotNull(message = "Выберите жанр")
    private Genre genre;

    /**
     * Год выхода фильма.
     * Допустимые значения: от 1900 до 2100.
     */
    @Min(value = 1900, message = "Год должен быть не раньше 1900")
    @Max(value = 2100, message = "Год должен быть реальным")
    @Column(name = "release_year")
    private Integer releaseYear;

    /**
     *  Длительность фильма в минутах.
     *  Должна быть положительной и не превышать 600 минут (10 часов).
     */
    @Positive(message = "Длительность должна быть положительной")
    @Max(value = 600, message = "Фильм не может длиться больше 10 часов")
    @Column(name = "duration_minutes")
    private Integer durationMinutes;

    /**
     * Рейтинг фильма по шкале от 0 до 10.
     */
    @Min(value = 0, message = "Рейтинг не может быть меньше 0")
    @Max(value = 10, message = "Рейтинг не может быть больше 10")
    private Double rating;

    /**
     * Описание фильма.
     * Хранится в формате TEXT.
     */
    @Column(columnDefinition = "TEXT")
    private String description;

    /**
     * Дата и время создания записи о фильме.
     * Устанавливается автоматически при сохранении.
     */
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    /**
     * Метод, автоматически вызываемый перед сохранением сущности.
     * Устанавливает дату создания записи.
     */
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}

