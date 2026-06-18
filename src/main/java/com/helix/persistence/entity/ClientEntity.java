package com.helix.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "client")
@NoArgsConstructor
public class ClientEntity extends UserEntity{

}
