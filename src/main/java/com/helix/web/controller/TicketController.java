package com.helix.web.controller;

import com.helix.domain.dto.TicketDto;
import com.helix.domain.dto.UpdateTicketDto;
import com.helix.domain.service.TicketService;
import com.helix.persistence.crud.CrudTicketEntity;
import com.helix.persistence.entity.TicketEntity;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("tickets")
@Tag(name = "Tickets", description = "Allows to get, delete, update and create tickets")
public class TicketController {
    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping
    public ResponseEntity<List<TicketDto>> getAll() {
        return ResponseEntity.ok(this.ticketService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get a ticket by Id",
            description = "Returns a ticket with the same Id that was sent",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Ticket found"),
                    @ApiResponse(responseCode = "404", description = "Ticket not found", content = @Content),
            }
    )
    public ResponseEntity<TicketDto> getById(@Parameter(description = "ticket identifier") @PathVariable Long id) {
        TicketDto ticketDto = this.ticketService.getById(id);

        if (ticketDto == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(ticketDto);
    }

    @PostMapping
    public ResponseEntity<TicketDto> add(@RequestBody TicketDto ticketDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.ticketService.add(ticketDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TicketDto> update(@RequestBody @Valid UpdateTicketDto updateTicketDto, @PathVariable Long id) {
        return ResponseEntity.ok(this.ticketService.update(updateTicketDto, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        this.ticketService.delete(id);
        return ResponseEntity.ok().build();
    }
}
