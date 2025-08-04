package com.matador.security_checkpoint_service.controller;

import com.matador.security_checkpoint_service.dto.CheckpointRequestDto;
import com.matador.security_checkpoint_service.dto.CheckpointResponseDto;
import com.matador.security_checkpoint_service.dto.LocationResponseDto;
import com.matador.security_checkpoint_service.entity.Checkpoint;
import com.matador.security_checkpoint_service.feignclient.LocationClient;
import com.matador.security_checkpoint_service.mapper.CheckpointMapper;
import com.matador.security_checkpoint_service.service.CheckpointService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/checkpoints")
public class CheckpointController {

    private final CheckpointService checkpointService;
    private final CheckpointMapper checkpointMapper;
    private final LocationClient locationClient;

    @PostMapping
    public ResponseEntity<CheckpointResponseDto> createCheckpoint(@RequestBody CheckpointRequestDto checkpointRequestDto){
        Checkpoint checkpoint= checkpointMapper.mapToCheckpoint(checkpointRequestDto);
        CheckpointResponseDto checkpointResponseDto = checkpointMapper.mapToCheckpointDto(checkpointService.createCheckpoint(checkpoint));
        return ResponseEntity.ok(checkpointResponseDto);
    }

    @GetMapping("{id}")
    public ResponseEntity<CheckpointResponseDto> getCheckpointById(@PathVariable("id") Long checkpointId){
        Checkpoint checkpoint = checkpointService.getCheckpointById(checkpointId);
        LocationResponseDto locationResponseDto = locationClient.getLocationById(checkpoint.getLocationId());
        CheckpointResponseDto checkpointResponseDto = checkpointMapper.mapToCheckpointDto(checkpoint);
        checkpointResponseDto.setLocationResponseDto(locationResponseDto);
        return  ResponseEntity.ok(checkpointResponseDto);
    }
    @GetMapping
    public ResponseEntity<List<CheckpointResponseDto>> getAllCheckpoint(){
        List<Checkpoint> checkpoints = checkpointService.getAllCheckpoint();

        List<CheckpointResponseDto> checkpointResponseDtoList = checkpoints.stream().map(checkpoint->{
            CheckpointResponseDto checkpointResponseDto = checkpointMapper.mapToCheckpointDto(checkpoint);
            LocationResponseDto locationResponseDto = locationClient.getLocationById(checkpoint.getLocationId());
            checkpointResponseDto.setLocationResponseDto(locationResponseDto);
            return checkpointResponseDto;

        }).toList();
        return ResponseEntity.ok(checkpointResponseDtoList);

    }



}
