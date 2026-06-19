package com.helix.domain.repository;

import com.helix.domain.dto.TicketDto;
import com.helix.domain.dto.UpdateTicketDto;

import java.util.List;

public interface TicketRepository {
    List<TicketDto> getAll();
    TicketDto getById(Long id);
    TicketDto save(TicketDto ticketDto);
    TicketDto update(UpdateTicketDto updateTicketDto, Long id);
    void delete(Long id);
}
