package com.helix.domain.service;

import com.helix.domain.dto.TicketDto;
import com.helix.domain.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {
    private final TicketRepository ticketRepository;


    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public List<TicketDto> getAll() {
        return this.ticketRepository.getAll();
    }
}
