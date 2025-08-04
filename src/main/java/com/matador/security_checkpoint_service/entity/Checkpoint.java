package com.matador.security_checkpoint_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Checkpoint {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long checkpointId;
    private String name;
    private String locationId;
}
