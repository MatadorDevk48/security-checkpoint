package com.matador.security_checkpoint_service.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CheckpointResponseDto {
    private Long checkpointId;
    private String name;
    private String locationId;
    private LocationResponseDto locationResponseDto;
}
