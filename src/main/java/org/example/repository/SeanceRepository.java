package org.example.repository;

import org.example.entity.Movie;
import org.example.entity.Seance;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SeanceRepository {
    private final JdbcTemplate template;

    RowMapper<Seance> seanceRowMapper = (rs, rowNum) -> Seance.builder()
            .id(rs.getInt("id"))
            .movie(Movie.builder().id(rs.getInt("movie_id")).build())
            .startTime(rs.getString("start_time"))
            .hall(rs.getString("hall"))
            .price(rs.getDouble("price"))
            .totalSeats(rs.getInt("total_seats"))
            .build();

    public SeanceRepository(JdbcTemplate template) {
        this.template = template;
    }

    public int save(Seance seance) {
        String sql = "insert into seances(movie_id, start_time, hall, price, total_seats) values (?, ?, ?, ?, ?)";

        return template.update(sql,seance.getMovie().getId(), seance.getStartTime(), seance.getHall(), seance.getPrice(), seance.getTotalSeats());
    }

    public Seance getById(Integer id) {
        String sql = "select * from seances where id = ?";

        return template.queryForObject(sql,seanceRowMapper, id);
    }

    public List<Seance> getAll() {
        String sql = "select * from seances order by start_time";

        return template.query(sql, seanceRowMapper);
    }

    public List<Seance> getUpcomingSeances(Integer movie_id) {
        String sql = "select * from seances where movie_id = ? order by start_time";
        return template.query(sql,seanceRowMapper,movie_id);
    }
}
