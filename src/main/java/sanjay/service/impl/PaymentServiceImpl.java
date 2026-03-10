package sanjay.service.impl;

import com.google.common.hash.Hashing;
import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import sanjay.enums.PaymentStatus;
import sanjay.enums.Status;
import sanjay.model.IdempotencyRecord;
import sanjay.model.Payment;
import sanjay.repository.IdempotencyRepository;
import sanjay.repository.PaymentRepository;
import sanjay.request.PaymentRequest;
import sanjay.service.PaymentService;

import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.UUID;

@Service
public class PaymentServiceImpl implements PaymentService {
    @Autowired
    private PaymentRepository paymentRepo;
    @Autowired private IdempotencyRepository idemRepo;
    Gson gson = new Gson();

    RestTemplate restTemplate;

    @Transactional
    public ResponseEntity<?> processPayment(PaymentRequest req, String idemKey) {
        String reqHash = Hashing.sha256().hashString(req.toString(), StandardCharsets.UTF_8).toString();

        // Step 1: Check existing idempotency record
        Optional<IdempotencyRecord> existing = idemRepo.findByIdempotencyKey(idemKey);
        if (existing.isPresent()) {
            IdempotencyRecord record = existing.get();
            if (!record.getRequestHash().equals(reqHash)) {
                return ResponseEntity.status(HttpStatus.CONFLICT).body("Idempotency key reused with different request");
            }
            return ResponseEntity.ok(record.getResponseJson()); // return cached response
        }

        // Step 2: Create new payment
        Payment payment = new Payment();
        payment.setId(UUID.randomUUID());
        payment.setMerchantId(req.getMerchantId());
        payment.setAmount(req.getAmount());
        payment.setCurrency(req.getCurrency());
        payment.setStatus(PaymentStatus.CAPTURED); // simplified
        paymentRepo.save(payment);

        // Step 3: Save idempotency record
        IdempotencyRecord record = new IdempotencyRecord();
        record.setIdempotencyKey(idemKey);
        record.setRequestHash(reqHash);
        record.setPaymentId(payment.getId());
        record.setResponseJson(gson.toJson(payment));
        record.setStatus(Status.COMPLETED);
        idemRepo.save(record);



        return ResponseEntity.ok(record.getResponseJson());
    }

}
