package org.example.mapper;

import org.example.dto.TicketDTO;
import org.example.entity.Seance;
import org.example.entity.Ticket;
import org.springframework.stereotype.Component;

@Component
public class TicketMapper {

    public Ticket toTicket(TicketDTO dto) {
        return Ticket.builder()
                .seance(Seance.builder().id(dto.getSeanceId()).build())
                .customerName(dto.getCustomerName())
                .phone(dto.getPhone())
                .quantity(dto.getQuantity())
                .build();
    }

    public TicketDTO toDTO(Ticket ticket) {
        return TicketDTO.builder()
                .seanceId(ticket.getSeance().getId())
                .customerName(ticket.getCustomerName())
                .phone(ticket.getPhone())
                .quantity(ticket.getQuantity())
                .build();
    }
}
