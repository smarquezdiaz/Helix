package com.helix.domain.dto;

import java.time.LocalDate;

public record TicketDto(
        Long id,
        String title,
        String message,
        String status,
        String priority,
        LocalDate date,
        Integer duration
) {
}
