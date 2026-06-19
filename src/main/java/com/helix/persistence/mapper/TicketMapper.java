package com.helix.persistence.mapper;

import com.helix.domain.dto.TicketDto;
import com.helix.domain.dto.UpdateTicketDto;
import com.helix.persistence.entity.TicketEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {StatusMapper.class, PriorityMapper.class})
public interface TicketMapper {

    @Mapping(source = "title", target = "title")
    @Mapping(source = "message", target = "message")
    @Mapping(source = "status", target = "status", qualifiedByName = "stringToStatus")
    @Mapping(source = "priority", target = "priority", qualifiedByName = "stringToPriority")
    @Mapping(source = "date", target = "date")
    @Mapping(source = "duration", target = "duration")
    TicketDto toDto(TicketEntity ticketEntity);
    List<TicketDto> toDto(List<TicketEntity> entities);

    @InheritInverseConfiguration
    @Mapping(source = "status", target = "status", qualifiedByName = "statusToString")
    @Mapping(source = "priority", target = "priority", qualifiedByName = "priorityToString")
    TicketEntity toEntity(TicketDto dto);

    @Mapping(target = "title", source = "title")
    @Mapping(target = "message", source = "message")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "priority", source = "priority")
    @Mapping(target = "date", source = "date")
    void updateEntityFromDto(UpdateTicketDto updateTicketDto, @MappingTarget TicketEntity ticketEntity);
}
