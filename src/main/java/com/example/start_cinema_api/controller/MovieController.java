package com.example.start_cinema_api.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private List<String> movies = new ArrayList<>();

    public MovieController() {
        movies.add("Анализируй это");
        movies.add("Казино");
        movies.add("Крестный отец");
    }

    @GetMapping
    public List<String> getAllMovies() {
        return movies;
    }

    @GetMapping("/{id}")
    public String getMovie(@PathVariable int id) {
        if (id >= 0 && id < movies.size()) {
            return movies.get(id);
        }
        return "Фильм не найден";
    }

    @PostMapping
    public String addMovie(@RequestBody String movieName) {
        movies.add(movieName);
        return "Фильм добавлен: " + movieName;
    }

    @DeleteMapping("/{id}")
    public String deleteMovie(@PathVariable int id) {
        if (id >= 0 && id < movies.size()) {
            String removed = movies.remove(id);
            return "Удален фильм: " + removed;
        }
        return "Фильм не найден";
    }
}