package com.matador.security_checkpoint_service.service.implementation;

import com.matador.security_checkpoint_service.entity.Checkpoint;
import com.matador.security_checkpoint_service.repository.CheckpointRepository;
import com.matador.security_checkpoint_service.service.CheckpointService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CheckpointServiceImpl implements CheckpointService {

    private final CheckpointRepository checkpointRepository;

    @Override
    public Checkpoint createCheckpoint(Checkpoint checkpoint) {

        return checkpointRepository.save(checkpoint);
    }

    @Override
    public Checkpoint getCheckpointById(long checkpointId) {
        return checkpointRepository.findById(checkpointId)
                .orElseThrow(()-> new IllegalArgumentException("Checkpoint not found"));
    }

    @Override
    public List<Checkpoint> getAllCheckpoint() {

        return checkpointRepository.findAll();
    }

}
