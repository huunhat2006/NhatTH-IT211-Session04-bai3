package com.restaurant.session04bai3.repository;

import com.restaurant.session04bai3.model.Movie;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class MovieRepository {
    private final Map<String, Movie> movies = new LinkedHashMap<>();

    public MovieRepository() {
        movies.put("M001", new Movie("M001", "Interstellar", "Sci-Fi", 2014));
        movies.put("M002", new Movie("M002", "The Matrix", "Sci-Fi", 1999));
        movies.put("M003", new Movie("M003", "The Godfather", "Crime", 1972));
        movies.put("M004", new Movie("M004", "Inception", "Sci-Fi", 2010));
        movies.put("M005", new Movie("M005", "The Dark Knight", "Action", 2008));
    }

    public Optional<Movie> findById(String movieId) {
        return Optional.ofNullable(movies.get(movieId));
    }

    public List<Movie> findByGenre(String genre) {
        if (genre == null) return List.of();
        String normalized = genre.trim();

        return movies.values()
                .stream()
                .filter(m -> m.getGenre() != null && m.getGenre().equalsIgnoreCase(normalized))
                .collect(Collectors.toList());
    }

    public List<Movie> findAll() {
        return new ArrayList<>(movies.values());
    }
}