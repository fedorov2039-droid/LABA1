package com.example.start_cinema_api.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/demo")
public class DemoController {

    @GetMapping("/user/{name}")
    public String greetUser(@PathVariable String name) {
        return "Привет, " + name + "!";
    }

    @GetMapping("/search")
    public String search(@RequestParam String query) {
        return "Результаты поиска для: " + query;
    }

    @GetMapping("/filter")
    public String filter(
            @RequestParam String genre,
            @RequestParam(required = false) Integer year) {
        if (year != null) {
            return "Фильмы жанра " + genre + " за " + year + " год";
        }
        return "Фильмы жанра " + genre;
    }
}