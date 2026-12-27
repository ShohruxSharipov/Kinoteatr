package org.example.service;

import org.example.dto.SeanceDTO;
import org.example.entity.Movie;
import org.example.entity.Seance;
import org.example.repository.SeanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeanceService {
    private final SeanceRepository repository;

    public SeanceService(SeanceRepository repository) {
        this.repository = repository;
    }

    public boolean save(SeanceDTO dto) {
        Seance seance = Seance.builder()
                .movie(Movie.builder().id(dto.getMovieId()).build())
                .startTime(dto.getStartTime())
                .hall(dto.getHall())
                .price(dto.getPrice())
                .totalSeats(dto.getTotalSeats())
                .build();
        return repository.save(seance) == 1;
    }

    public List<Seance> getAll() {
        return repository.getAll();
    }

    public Seance getById(Integer id) {
        return repository.getById(id);
    }

    public List<Seance> getUpcomingSeances(Integer id) {
        return repository.getUpcomingSeances(id);
    }
}
