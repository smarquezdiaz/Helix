package com.helix.persistence;

import com.helix.domain.dto.TicketDto;
import com.helix.domain.repository.TicketRepository;
import com.helix.persistence.crud.CrudTicketEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TicketEntityRepository implements TicketRepository {

    private final CrudTicketEntity crudTicketEntity;

    public TicketEntityRepository(CrudTicketEntity crudTicketEntity) {
        this.crudTicketEntity = crudTicketEntity;
    }

    @Override
    public List<TicketDto> getAll() {
        this.crudTicketEntity.findAll();
    }
}
