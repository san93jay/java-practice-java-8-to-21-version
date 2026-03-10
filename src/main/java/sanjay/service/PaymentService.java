package sanjay.service;

import org.springframework.http.ResponseEntity;
import sanjay.request.PaymentRequest;

public interface PaymentService {

    ResponseEntity<?> processPayment(PaymentRequest request, String idemKey);
}
