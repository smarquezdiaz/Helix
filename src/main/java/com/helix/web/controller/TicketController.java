package com.helix.web.controller;

import com.helix.domain.dto.TicketDto;
import com.helix.domain.service.TicketService;
import com.helix.persistence.crud.CrudTicketEntity;
import com.helix.persistence.entity.TicketEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TicketController {
    private final TicketService ticketService;


    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping("/tickets")
    public List<TicketDto> getAll() {
        return this.ticketService.getAll();
    }
}
