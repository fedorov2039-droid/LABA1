package com.example.start_cinema_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Добро пожаловать в Cinema API!";
    }

    @GetMapping("/about")
    public String about() {
        return "Это API для управления кинотеатром. Версия 1.0";
    }
}