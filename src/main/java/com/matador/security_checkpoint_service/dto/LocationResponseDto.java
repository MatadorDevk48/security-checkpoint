package com.matador.security_checkpoint_service.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LocationResponseDto {

    private String locationId;
    private String city;
    private String zone;
    private boolean checkpointAvailable;
    private List<ResponsePackageDto> packageDto;
}
