package com.helix.domain.repository;

import com.helix.domain.dto.TicketDto;

import java.util.List;

public interface TicketRepository {
    List<TicketDto> getAll();
}
