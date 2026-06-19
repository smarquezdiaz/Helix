package com.helix.persistence.crud;

import com.helix.persistence.entity.TicketEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CrudTicketEntity extends JpaRepository<TicketEntity, Long> {

}
