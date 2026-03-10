package sanjay.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sanjay.model.Payment;
import java.util.UUID;

public interface PaymentRepository extends JpaRepository<Payment, UUID> {
}
