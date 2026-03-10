package sanjay.model;

import jakarta.persistence.*;
import sanjay.enums.Status;

import java.util.UUID;

    @Entity
    @Table(name = "idempotency_records", uniqueConstraints = {
            @UniqueConstraint(columnNames = "idempotencyKey")
    })
    public class IdempotencyRecord {
        @Id
        @GeneratedValue
        private Long id;

        private String idempotencyKey;
        private String requestHash;
        private UUID paymentId;

        @Lob
        private String responseJson;

        @Enumerated(EnumType.STRING)
        private Status status; // PENDING, COMPLETED, FAILED

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getIdempotencyKey() {
            return idempotencyKey;
        }

        public void setIdempotencyKey(String idempotencyKey) {
            this.idempotencyKey = idempotencyKey;
        }

        public String getRequestHash() {
            return requestHash;
        }

        public void setRequestHash(String requestHash) {
            this.requestHash = requestHash;
        }

        public UUID getPaymentId() {
            return paymentId;
        }

        public void setPaymentId(UUID paymentId) {
            this.paymentId = paymentId;
        }

        public String getResponseJson() {
            return responseJson;
        }

        public void setResponseJson(String responseJson) {
            this.responseJson = responseJson;
        }

        public Status getStatus() {
            return status;
        }

        public void setStatus(Status status) {
            this.status = status;
        }
    }
