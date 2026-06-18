package com.helix.persistence.mapper;

import com.helix.domain.dto.TicketDto;
import com.helix.persistence.entity.TicketEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TicketMapper {

    @Mapping(source = "title", target = "title")
    TicketDto toDto(TicketEntity ticketEntity);
}
