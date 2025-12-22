package com.movies.web_project.repository;

import com.movies.web_project.entity.Director;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Репозиторий для работы с сущностью Director.
 * Предоставляет стандартные CRUD-операции и поиск по имени.
 */
@Repository
public interface DirectorRepository extends JpaRepository<Director, Long> {
    /**
     * Поиск режиссёров по части имени, без учёта регистра.
     *
     * @param name часть имени
     * @return список подходящих режиссёров
     */
    List<Director> findByNameContainingIgnoreCase(String name);
}

