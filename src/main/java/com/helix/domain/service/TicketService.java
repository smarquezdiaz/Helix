package com.helix.domain.service;

import com.helix.domain.dto.TicketDto;
import com.helix.domain.dto.UpdateTicketDto;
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

    public TicketDto getById(Long id) {
        return this.ticketRepository.getById(id);
    }

    public TicketDto add(TicketDto ticketDto) {
        return this.ticketRepository.save(ticketDto);
    }

    public TicketDto update(UpdateTicketDto updateTicketDto, Long id) {
        return this.ticketRepository.update(updateTicketDto, id);
    }

    public void delete(Long id) {
        this.ticketRepository.delete(id);
    }
}
