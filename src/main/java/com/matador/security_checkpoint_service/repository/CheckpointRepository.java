package com.matador.security_checkpoint_service.repository;

import com.matador.security_checkpoint_service.entity.Checkpoint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CheckpointRepository extends JpaRepository<Checkpoint,Long> {
}
