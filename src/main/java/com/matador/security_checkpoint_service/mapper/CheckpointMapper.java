package com.matador.security_checkpoint_service.mapper;

import com.matador.security_checkpoint_service.dto.CheckpointRequestDto;
import com.matador.security_checkpoint_service.dto.CheckpointResponseDto;
import com.matador.security_checkpoint_service.entity.Checkpoint;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CheckpointMapper {


        public CheckpointResponseDto mapToCheckpointDto(Checkpoint checkpoint) {
                if (checkpoint == null) {
                        return null;
                } else {
                        CheckpointResponseDto checkpointResponseDto = new CheckpointResponseDto();
                        checkpointResponseDto.setCheckpointId(checkpoint.getCheckpointId());
                        checkpointResponseDto.setName(checkpoint.getName());
                        checkpointResponseDto.setLocationId(checkpoint.getLocationId());
                        return checkpointResponseDto;
                }
        }

        public Checkpoint mapToCheckpoint(CheckpointRequestDto checkpointRequestDto) {
                if (checkpointRequestDto == null) {
                        return null;
                } else {
                        Checkpoint checkpoint = new Checkpoint();
                        checkpoint.setName(checkpointRequestDto.getName());
                        checkpoint.setLocationId(checkpointRequestDto.getLocationId());
                        return checkpoint;
                }
        }

}
