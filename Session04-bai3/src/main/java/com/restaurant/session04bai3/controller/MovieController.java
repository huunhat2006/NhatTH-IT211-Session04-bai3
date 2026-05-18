package com.restaurant.session04bai3.controller;

import com.restaurant.session04bai3.model.Movie;
import com.restaurant.session04bai3.repository.MovieRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    private final MovieRepository movieRepository;

    public MovieController(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @GetMapping("/{movieId}")
    public ResponseEntity<Movie> getMovieById(@PathVariable String movieId) {
        return movieRepository.findById(movieId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @GetMapping
    public ResponseEntity<List<Movie>> getMoviesByGenre(
            @RequestParam(required = false) String genre
    ) {
        if (genre == null || genre.isBlank()) {
            return ResponseEntity.ok(movieRepository.findAll());
        }
        return ResponseEntity.ok(movieRepository.findByGenre(genre));
    }
}