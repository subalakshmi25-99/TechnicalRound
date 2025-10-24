package com.mock.TechnicalRound.service;

import com.mock.TechnicalRound.entity.Actor;
import com.mock.TechnicalRound.entity.Movie;
import com.mock.TechnicalRound.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;

    public MovieServiceImpl(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @Override
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    @Override
    public Movie getMovieById(Integer id) {
        return movieRepository.findById(Long.valueOf(id))
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
    }

    @Override
    public Movie saveMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    @Override
    public List<Movie> saveAllMovies(List<Movie> movies) {
        return movieRepository.saveAll(movies);
    }

    @Override
    public Movie updateMovie(Integer id, Movie movie) {
        Movie existing = getMovieById(id);
        existing.setTitle(movie.getTitle());
        existing.setIndustry(movie.getIndustry());
        existing.setReleaseYear(movie.getReleaseYear());
        existing.setImdbRating(movie.getImdbRating());
        existing.setStudio(movie.getStudio());
        existing.setLanguage(movie.getLanguage());
        existing.setActors(movie.getActors());
        existing.setFinancial(movie.getFinancial());
        return movieRepository.save(existing);
    }

    @Override
    public void deleteMovie(Integer id) {
        movieRepository.deleteById(Long.valueOf(id));
    }

    // ✅ New method in service implementation
    @Override
    public List<Actor> getActorsByMovieTitle(String title) {
        // If title is null or empty, return all actors or handle accordingly
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        return movieRepository.findActorsByMovieTitle(title);
    }
}

