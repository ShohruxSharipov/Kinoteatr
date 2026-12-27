package org.example.service;

import org.example.dto.TicketDTO;
import org.example.entity.Ticket;
import org.example.exception.TicketNotFoundException;
import org.example.mapper.TicketMapper;
import org.example.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {
    private final TicketRepository repository;
    private final TicketMapper mapper;

    @Autowired
    public TicketService(TicketRepository repository, TicketMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public boolean saveTicket(TicketDTO dto) {
        var ticket = mapper.toTicket(dto);

        return repository.save(ticket);
    }

    public List<Ticket> getAll() {
        return repository.getAll();
    }

    public Ticket findById(Integer id) {
        if(id == null) throw new TicketNotFoundException("Not found ticket: " + id);

        return repository.findById(id);
    }

    public int numberOfBookedSeats(Integer seanceId) {
        return repository.countSeatsBySeance(seanceId);
    }
}
