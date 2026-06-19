package com.helix.persistence;

import com.helix.domain.dto.TicketDto;
import com.helix.domain.dto.UpdateTicketDto;
import com.helix.domain.repository.TicketRepository;
import com.helix.persistence.crud.CrudTicketEntity;
import com.helix.persistence.entity.TicketEntity;
import com.helix.persistence.mapper.TicketMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TicketEntityRepository implements TicketRepository {

    private final CrudTicketEntity crudTicketEntity;
    private final TicketMapper ticketMapper;

    public TicketEntityRepository(CrudTicketEntity crudTicketEntity, TicketMapper ticketMapper) {
        this.crudTicketEntity = crudTicketEntity;
        this.ticketMapper = ticketMapper;
    }

    @Override
    public List<TicketDto> getAll() {
        return this.ticketMapper.toDto(this.crudTicketEntity.findAll());
    }

    @Override
    public TicketDto getById(Long id) {
        TicketEntity ticketEntity = this.crudTicketEntity.findById(id).orElse(null);
        return this.ticketMapper.toDto(ticketEntity);
    }

    @Override
    public TicketDto save(TicketDto ticketDto) {
        TicketEntity ticketEntity = this.ticketMapper.toEntity(ticketDto);
        ticketEntity.setStatus("PENDING");
        return this.ticketMapper.toDto(this.crudTicketEntity.save(ticketEntity));
    }

    @Override
    public TicketDto update(UpdateTicketDto updateTicketDto, Long id) {
        TicketEntity ticketEntity = this.crudTicketEntity.findById(id).orElse(null);

        if (ticketEntity == null) {
            return null;
        }

        this.ticketMapper.updateEntityFromDto(updateTicketDto, ticketEntity);

        return this.ticketMapper.toDto(this.crudTicketEntity.save(ticketEntity));
    }

    @Override
    public void delete(Long id) {
        this.crudTicketEntity.deleteById(id);
    }
}
