package com.movies.web_project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Контроллер главной страницы приложения.
 */
@Controller
public class HomeController {
    /**
     * Отображает главную страницу.
     *
     * @return имя HTML-шаблона
     */
    @GetMapping("/")
    public String home() {
        return "home";
    }
}
