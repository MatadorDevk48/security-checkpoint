package com.matador.security_checkpoint_service.feignclient;

import com.matador.security_checkpoint_service.dto.LocationResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "location-service",url = "http://localhost:5050")
public interface LocationClient {
    @GetMapping("/locations/{id}")
    LocationResponseDto getLocationById(@PathVariable("id") String getLocationById);
}
