package com.movies.web_project.service;

import com.movies.web_project.entity.Director;
import com.movies.web_project.repository.DirectorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DirectorService {
    private final DirectorRepository directorRepository;

    public List<Director> getAllDirectors() {
        return directorRepository.findAll();
    }

    public Director getDirectorById(Long id) {
        return directorRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Режиссёр с ID " + id + " не найден"));
    }

    @Transactional
    public Director saveDirector(Director director) {
        return directorRepository.save(director);
    }

    @Transactional
    public void deleteDirector(Long id) {
        directorRepository.deleteById(id);
    }
}
