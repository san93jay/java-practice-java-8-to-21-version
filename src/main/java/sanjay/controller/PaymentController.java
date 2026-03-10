package sanjay.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sanjay.request.PaymentRequest;
import sanjay.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public ResponseEntity<?> createPayment(
            @RequestBody PaymentRequest request,
            @RequestHeader("Idempotency-Key") String idemKey) {
        return paymentService.processPayment(request, idemKey);
    }
}
