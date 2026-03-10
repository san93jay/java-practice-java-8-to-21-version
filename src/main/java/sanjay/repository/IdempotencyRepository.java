package sanjay.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sanjay.model.IdempotencyRecord;

import java.util.Optional;

public interface IdempotencyRepository extends JpaRepository<IdempotencyRecord, Long> {
    Optional<IdempotencyRecord> findByIdempotencyKey(String key);
}
