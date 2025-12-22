package com.movies.web_project.repository;

import com.movies.web_project.entity.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/** * Репозиторий для работы с сущностью Genre.
 *  Предоставляет CRUD-операции и поиск по названию.
 */
@Repository
public interface GenreRepository extends JpaRepository<Genre, Long> {
    /**
     * Поиск жанра по точному названию.
     *
     * @param name название жанра
     * @return найденный жанр или пустой Optional
     */
    Optional<Genre> findByName(String name);
}
