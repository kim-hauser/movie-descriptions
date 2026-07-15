package com.example.movie_descriptions.controllers;

import com.example.movie_descriptions.models.Movie;
import com.example.movie_descriptions.services.GeminiService;
import com.example.movie_descriptions.services.MovieService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MovieController {

    private final MovieService movieService;
    private final GeminiService geminiService;

    public MovieController(
            MovieService movieService,
            GeminiService geminiService
    ) {
        this.movieService = movieService;
        this.geminiService = geminiService;
    }

    @GetMapping("/")
    public String displayMovies(Model model) {
        model.addAttribute("movies", movieService.getAllMovies());
        return "movies";
    }

    @PostMapping("/movies")
    public String addMovie(
            @RequestParam String title,
            @RequestParam String rating
    ) {
        String description =
                geminiService.generateMovieDescription(title);

        Movie movie = new Movie(
                title,
                rating,
                description
        );

        movieService.addMovie(movie);

        return "redirect:/";
    }
}