package org.example.repository;

import org.example.entity.Seance;
import org.example.entity.Ticket;
import org.example.exception.TicketNotFoundException;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class TicketRepository {
    private final JdbcTemplate template;

    RowMapper<Ticket> ticketRowMapper = (rs, rowNum) -> Ticket.builder()
            .id(rs.getInt("id"))
            .seance(Seance.builder().id(rs.getInt("seance_id")).build())
            .customerName(rs.getString("customer_name"))
            .phone(rs.getString("phone"))
            .quantity(rs.getInt("quantity"))
            .build();

    public TicketRepository(JdbcTemplate template) {
        this.template = template;
    }

    public boolean save(Ticket ticket) {
        String sql = "insert into tickets(seance_id, customer_name, phone, quantity) values (?, ?, ?, ?)";

        return template.update(sql, ticket.getSeance().getId(), ticket.getCustomerName(), ticket.getPhone(), ticket.getQuantity()) == 1;
    }

    public Ticket findById(Integer id) {
        String sql = "select * from tickets where id = ?";
        try {
            return template.queryForObject(sql,ticketRowMapper, id);
        } catch (DataAccessException e) {
            throw new TicketNotFoundException(e.getMessage());
        }
    }

    public List<Ticket> getAll() {
        String sql = "select * from tickets";

        return template.query(sql, ticketRowMapper);
    }

    public int countSeatsBySeance(Integer seanceId) {
        String sql = "select sum(quantity) from tickets where seance_id = ?";

        return template.queryForObject(sql, (rs, rowNum) -> rs.getInt(1), seanceId);
    }
}
