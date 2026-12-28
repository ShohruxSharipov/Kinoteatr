package org.example.repository;

import javassist.NotFoundException;
import org.example.entity.Movie;
import org.example.exception.MovieNotFoundException;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MovieRepository {
    private final JdbcTemplate template;

    RowMapper<Movie> movieRowMapper = (rs, rowNum) -> Movie.builder()
            .id(rs.getInt("id"))
            .title(rs.getString("title"))
            .genre(rs.getString("genre"))
            .durationMinutes(rs.getInt("duration_minutes"))
            .ageLimit(rs.getInt("age_limit"))
            .poster(rs.getString("poster"))
            .build();

    public MovieRepository(JdbcTemplate template) {
        this.template = template;
    }

    public int save(Movie movie) {
        String sql = "insert into movies(title,genre,duration_minutes,age_limit,poster) values(?,?,?,?,?)";

        return template.update(sql,movie.getTitle(),movie.getGenre(),movie.getDurationMinutes(),movie.getAgeLimit(),movie.getPoster());
    }

    public List<Movie> getAll() {
        String sql = "select * from movies";
        return template.query(sql, movieRowMapper);
    }

    public Movie getById(int id) {
        String sql = "select * from movies where id = ?";

        try {
            return template.queryForObject(sql, movieRowMapper, id);
        } catch (Exception e) {
            throw new MovieNotFoundException("Movie not found");
        }
    }

    public List<Movie> findByGenre(String genre) {
        String sql = "select * from movies where genre ilike ?";

        return template.query(sql, movieRowMapper, "%" + genre + "%");
    }
}
