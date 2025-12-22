package com.movies.web_project.service;

import com.movies.web_project.entity.Director;
import com.movies.web_project.repository.DirectorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * Сервис для работы с режиссёрами.
 * Реализует операции CRUD и проверку перед удалением.
 */
@Service
@RequiredArgsConstructor
public class DirectorService {
    private final DirectorRepository directorRepository;

    /**
     * Возвращает список всех режиссёров.
     *
     * @return список объектов Director
     */
    public List<Director> getAllDirectors() {
        return directorRepository.findAll();
    }

    /**
     * Возвращает режиссёра по его ID.
     *
     * @param id идентификатор режиссёра
     * @return найденный объект Director
     * @throws RuntimeException если режиссёр не найден
     */
    public Director getDirectorById(Long id) {
        return directorRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Режиссёр с ID " + id + " не найден"));
    }

    /**
     * Сохраняет или обновляет данные режиссёра.
     *
     * @param director объект Director для сохранения
     * @return сохранённый объект Director
     */
    @Transactional
    public Director saveDirector(Director director) {
        return directorRepository.save(director);
    }

    /** * Удаляет режиссёра по ID.
     * Перед удалением проверяет, что у режиссёра нет связанных фильмов.
     * @param id идентификатор режиссёра
     * @throws IllegalStateException если у режиссёра есть фильмы
     */
    @Transactional public void deleteDirector(Long id) {
        Director director = getDirectorById(id);
        if (!director.getMovies().isEmpty()) {
            throw new IllegalStateException( "Нельзя удалить режиссёра, пока у него есть фильмы"
            );
        }
        directorRepository.deleteById(id);
    }
}
