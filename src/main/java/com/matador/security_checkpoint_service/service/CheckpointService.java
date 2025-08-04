package com.matador.security_checkpoint_service.service;

import com.matador.security_checkpoint_service.entity.Checkpoint;

import java.util.List;

public interface CheckpointService {
    Checkpoint createCheckpoint(Checkpoint checkpoint);
    Checkpoint getCheckpointById(long checkpointId);

    List<Checkpoint> getAllCheckpoint();
}
