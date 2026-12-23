package org.example.service;

import javassist.NotFoundException;
import org.example.dto.MovieDTO;
import org.example.entity.Movie;
import org.example.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    private final MovieRepository repository;

    public MovieService(MovieRepository repository) {
        this.repository = repository;
    }

    public boolean save(MovieDTO dto) {
        Movie movie = Movie.builder()
                .title(dto.getTitle())
                .genre(dto.getGenre())
                .durationMinutes(dto.getDurationMinutes())
                .ageLimit(dto.getAgeLimit())
                .poster(dto.getPoster())
                .build();

        return repository.save(movie) == 1;
    }

    public List<Movie> getAll() {
        return repository.getAll();
    }

    public List<Movie> findByGenre(String genre) {
        return repository.findByGenre(genre);
    }

    public Movie findById(Integer id) {
        return repository.getById(id);
    }
}
